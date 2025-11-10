<template>
  <Toast />
  <div class="flex flex-col min-h-screen mx-auto">
    <div class="card pl-5 p-4 mb-8">
      <div
        class="grid grid-cols-1 sm:grid-cols-2 md:grid-cols-2 lg:grid-cols-2 gap-5"
      >
        <div class="flex items-start">
          <i class="pi pi-user mr-5 text-gray-500"></i>
          <div class="flex items-start space-x-2">
            <div class="text-gray-500 text-sm">Requester User :</div>
            <div class="text-black font-semibold break-all text-sm">
              {{ viewData?.createdBy }}
            </div>
            
          </div>
        </div>
        <div class="flex items-start">
          <i class="pi pi-calendar mr-5 text-gray-500"></i>
          <div class="flex items-start space-x-2">
            <div class="text-gray-500 text-sm">Requested Date :</div>
            <div class="text-black font-semibold break-all text-sm">
              {{ formattedDate(viewData?.createdDate) }}
            </div>
          </div>
        </div>
        <div class="flex items-start">
          <i class="pi pi-users mr-5 text-gray-500"></i>
          <div class="flex items-start space-x-2">
            <div class="text-gray-500 text-sm flex-shrink-0">User Group:</div>
            <div class="text-black font-semibold break-all text-sm">
              {{ viewData?.userGroup }}
            </div>
          </div>
        </div>
        <div class="flex items-start">
          <i class="pi pi-circle mr-5 text-gray-500"></i>
          <div class="flex items-start space-x-2">
            <div class="text-gray-500 text-sm flex-shrink-0">
              justification :
            </div>
            <div class="text-black font-semibold break-all text-sm">
              {{ viewData?.justifications }}
            </div>
          </div>
        </div>
        <div class="flex items-start">
          <i class="pi pi-circle mr-5 text-gray-500"></i>
          <div class="flex items-start space-x-2">
            <div class="text-gray-500 text-sm">Description :</div>
            <div class="text-black font-semibold text-nowrap text-sm">
              {{ viewData?.description }}
            </div>
          </div>
        </div>
      </div>
    </div>
    <div
      class="flex justify-end space-x-2 mt-10"
      v-if="viewData?.status.id == 1002 || viewData?.status.id ==1001"
    >
      <button
        @click="visible = true"
        class="right-0 top-0 text-red-500 border border-red-500 font-semibold py-[8px] px-6 mr-2 rounded-md outline"
      >
        Reject
      </button>
      <button
        @click="showDialog = true"
        class="right-0 top-0 text-green-500 bg-primary-primary-500 py-[8px] px-6 mr-2 font-semibold rounded-md outline"
      >
        Approve
      </button>
    </div>
  </div>

  <Dialog
    v-model:visible="visible"
    modal
    header="Reject"
    :style="{ width: '450px', innerHeight: '10px' }"
    :breakpoints="{ '1199px': '75vw', '575px': '90vw' }"
  >
    <div class="p-4">
      <p class="font-semibold">Enter the Reason For Reject</p>
      <InputText
        ref="rejectInput"
        v-model="reasonForReject"
        placeholder="Reason for Reject"
        class="p-inputtext-sm w-full"
      />
      <div class="flex justify-end gap-4 mt-4">
        <div class="mt-6 flex justify-end items-end space-x-4 pb-4">
          <Button
            size="small"
            class="py-2 px-6 w-[7rem]"
            label="No"
            severity="secondary"
            @click="visible = false"
            outlined
          />
          <Button
            label="Yes"
            class="py-2 px-6 w-[7rem]"
            severity="success"
            size="small"
            :loading="loading"
            @click="handleRejectClick"
            raised
          />
        </div>
      </div>
    </div>
  </Dialog>
  <Dialog
    v-model:visible="showDialog"
    :modal="true"
    :closable="false"
    :style="{ width: '500px' }"
    :header="`Approve`"
  >
    <div class="p-4 text-center">
      <div>
        <FileUpload @file-selected="handleSelectFile" />
      </div>
      <div class="flex justify-center gap-4 mt-4">
        <div class="mt-6 flex justify-end items-end space-x-4 pb-4">
          <Button
            size="small"
            class="py-2 px-6 w-[7rem]"
            label="No"
            severity="secondary"
            @click="showDialog = false"
            outlined
          />
          <Button
            label="Yes"
            class="py-2 px-6 w-[7rem]"
            severity="success"
            size="small"
            :loading="loading"
            @click="handleApproveClick"
            raised
          />
        </div>
      </div>
    </div>
  </Dialog>
</template>

<script>
import FileUpload from "../../components/common/FileUpload.vue";
import { CONSTANTS } from "../../constant/AppConstants";
import httpClient from "../../interceptor/axios-interceptor";
import { formattedDate } from "../../utils/formatedDate";
export default {
  data() {
    return {
      showDialog: false,
      visible: false,
      loading: false,
      selectedApproveFile: null,
      formattedDate,
      reasonForReject: null,
    };
  },
  emits: ["getRequestData"],
  props: {
    viewData: {
      type: Object,
      default: {},
    },
  },
  components: { FileUpload },
  methods: {
    async handleRejectClick() {
      this.loading = true;
      try {
        const response = await httpClient.get(
          `/api/v1/formrequest/reject?id=${this.viewData.id}&reason=${this.reasonForReject}`
        );
        if (response.status === CONSTANTS.httpStatusCode.SUCCESS) {
          this.$toast.add({
            severity: "success",
            summary: "Rejected successfully",
            detail: "Success Message",
            life: 3000,
          });
          setTimeout(() => {
            this.$emit("getRequestData");
          }, 500);
          this.visible = false;
        }
      } catch (error) {
        this.$toast.add({
          severity: "warn",
          summary: "Something went wrong",
          detail: error.message || "Error message",
          life: 5000,
        });
      } finally {
        this.loading = false;
      }
    },
    async handleApproveClick() {
      if (this.selectedApproveFile) {
        const formData = new FormData();
        formData.append("file", this.selectedApproveFile);
        formData.append("uploadType", 1);
        this.loading = true;
        try {
          const response = await httpClient.post(
            "/api/v1/upload/file",
            formData
          );
          const resdata = response?.data;
          console.log(resdata);
          if (resdata) {
            const data = await httpClient.get(
              `/api/v1/formrequest/approve?id=${this.viewData.id}&fileId=${resdata.data.id}`
            );
            if (data.status == 200) {
              this.loading = false;

              this.$toast.add({
                severity: "success",
                summary: "Approved sucessfully",
                detail: "Success Message",
                life: 3000,
              });
              setTimeout(() => {
                this.$emit("getRequestData");
              }, 500);
            }
          }
        } catch (error) {
          this.$toast.add({
            severity: "warn",
            summary: "Something went wrong",
            detail: "error message",
            life: 5000,
          });
        } finally {
          this.loading = false;
        }
      }
    },
    handleSelectFile(file) {
      this.selectedApproveFile = file;
    },
  },
};
</script>
