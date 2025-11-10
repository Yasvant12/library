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
              {{ approvalData?.requestedUser }}
            </div>
          </div>
        </div>
        <div class="flex items-start">
          <i class="pi pi-calendar mr-5 text-gray-500"></i>
          <div class="flex items-start space-x-2">
            <div class="text-gray-500 text-sm">Created Date :</div>
            <div class="text-black font-semibold break-all text-sm">
              {{ approvalData?.createdDate }}
            </div>
          </div>
        </div>
        <div class="flex items-start">
          <i class="pi pi-envelope mr-5 text-gray-500"></i>
          <div class="flex items-start space-x-2">
            <div class="text-gray-500 text-sm flex-shrink-0">Email ID:</div>
            <div class="text-black font-semibold break-all text-sm">
              {{ approvalData?.email }}
            </div>
          </div>
        </div>
        <div class="flex items-start">
          <i class="pi pi-phone mr-5 text-gray-500"></i>
          <div class="flex items-start space-x-2">
            <div class="text-gray-500 text-sm flex-shrink-0">
              phone Number :
            </div>
            <div class="text-black font-semibold break-all text-sm">
              {{ approvalData.phoneNumber }}
            </div>
          </div>
        </div>
        <div class="flex items-start">
          <i class="pi pi-flag mr-5 text-gray-500"></i>
          <div class="flex items-start space-x-2">
            <div class="text-gray-500 text-sm">Duration :</div>
            <div class="text-black font-semibold break-all text-sm">
              {{ approvalData?.accessDuration?.name }}
            </div>
          </div>
        </div>
        <div class="flex items-start">
          <i class="pi pi-id-card mr-5 text-gray-500"></i>
          <div class="flex items-start space-x-2">
            <div class="text-gray-500 text-sm text-nowrap">Reason :</div>
            <div class="text-black font-semibold break-all text-sm">
              {{ approvalData?.reason }}
            </div>
          </div>
        </div>
      </div>
    </div>
    <div>
      <span class="font-semibold px-2 uppercase text-sm">Applications : </span>
      <div class="container mx-auto p-4">
        <div class="grid grid-cols-1 md:grid-cols-3 gap-4">
          <div
            v-for="(tool, index) in tools"
            :key="index"
            class="flex items-center p-4 bg-white rounded-lg shadow-sm"
          >
            <input
              type="checkbox"
              class="form-checkbox text-[#30334e]  h-5 w-5"
              checked
            />
            <label class="ml-3 text-gray-700 text-sm">{{ tool }}</label>
          </div>
        </div>
      </div>
    </div>
    <div
      class="flex justify-end space-x-2 mt-10"
      v-if="approvalData.status.id == 1002"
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
    :style="{ width: '450px', innerHeight: '50px' }"
    :breakpoints="{ '1199px': '75vw', '575px': '90vw' }"
  >
  <div class="p-4 space-y-1">
    <label class="w-1/3 text-gray-700 font-semibold mb-2">
      Enter the Reject Reason<span class="text-red-500">*</span>
    </label>
    <InputText
      ref="rejectInput"
      v-model="rejectReason"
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
    :style="{ width: '450px' }"
    :header="`Approve`"
  >
    <div class="p-4 text-center">
      <p class="text-lg mb-4">{{ "Are you sure you want to approve?" }}</p>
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
import { CONSTANTS } from "../../constant/AppConstants";
import httpClient from "../../interceptor/axios-interceptor";
export default {
  name: "MyComponent",
  emits: ["getVDITableList"],
  props: {
    approvalData: {
      type: Object,
    },
    tableType: {
      type: String,
    },
  },
  data() {
    return {
      files: [
        {
          name: "Licence Agreement on Waterfall INC.pdf",
          size: "2.3 MB",
          type: "pdf",
          tags: ["A"],
        },
      ],
      tools: [
        "R Studio",
        "Jupyter Notebook",
        "VCF Tools",
        "Plink",
        "GWAS Tools",
        "Python",
        "SPSS",
        "STATA",
        "Airlock",
        "IQVIA Phenotypic Analyzer",
        "Abomics Genome Analyzer",
      ],
      visible: false,
      rejectReason: "",
      showDialog: false,
      loading: false,
    };
  },
  methods: {
    async handleRejectClick() {
      this.loading = true;
      try {
        const response = await httpClient.get(
          `/api/v1/vdirequest/reject?id=${this.approvalData?.id}&reason=${this.rejectReason}`
        );
        if (response?.status == CONSTANTS.httpStatusCode.SUCCESS) {
          this.$toast.add({
            severity: "success",
            summary: "Reject",
            detail: "Request has been Rjected",
            life: 3000,
          });
          this.showDialog = false;
          this.$emit("getVDITableList");
        }
      } catch (error) {
        this.$toast.add({
          severity: "error",
          summary: "Reject Failed",
          detail: "There was an error processing your request",
          life: 3000,
        });
      } finally {
        this.loading = false;
        this.showDialog = false;
      }
    },
    async openFile(data) {
      const filename = "documentdata.pdf";
      console.log("object", data);
      const fileUrl = `http://173.212.201.133/upload/${data?.file.path}`;

      window.open(fileUrl, "_blank");
    },
    async handleApproveClick() {
      this.loading = true;
      try {
        const response = await httpClient.get(
          `/api/v1/vdirequest/approve?id=${this.approvalData?.id}`
        );
        if (response.status == CONSTANTS.httpStatusCode.SUCCESS) {
          this.$emit("handleApiCall");
          this.$toast.add({
            severity: "success",
            summary: "Approved",
            detail: "Request has been approved",
            life: 3000,
          });
          this.loading = false;
          this.showDialog = false;
          this.$emit("getVDITableList");
        }
      } catch (error) {
        console.log(error);
        this.$toast.add({
          severity: "error",
          summary: "Approval Failed",
          detail: "There was an error processing your request",
          life: 3000,
        });
        this.loading = false;
      } finally {
        this.loading = false;
        this.showDialog = false;
      }
    },
  },
};
</script>
