<template>
  <Toast />
  <div class="flex flex-col min-h-screen mx-auto">
    <div class="grid grid-cols-1 gap-4 py-6 text-gray-800">
      <div
        class="rounded-md border border-stroke p-4 bg-white shadow-default dark:border-strokedark dark:bg-boxdark"
      >
        <div class="flex items-center space-x-2 flex-wrap">
          <i class="pi pi-info-circle text-gray-500 font-bold text-md" />
          <span class="font-semibold uppercase text-sm">User Group : </span>
          <span class="font-semibold text-gray-400 text-sm leading-6">{{
            importApprovalView.userGroup
          }}</span>
        </div>
      </div>
      <div
        class="rounded-md border border-stroke p-4 bg-white shadow-default dark:border-strokedark dark:bg-boxdark"
      >
        <div class="flex items-center space-x-2 flex-wrap">
          <i class="pi pi-info-circle text-gray-500 font-bold text-md" />
          <span class="font-semibold uppercase text-sm">Requested User : </span>
          <span class="font-semibold text-gray-400 text-sm leading-6">{{
            importApprovalView.userGroup
          }}</span>
        </div>
      </div>
      <div
        class="rounded-md border border-stroke p-4 bg-white shadow-default dark:border-strokedark dark:bg-boxdark"
      >
        <div class="flex items-center space-x-2 flex-wrap">
          <i class="pi pi-info-circle text-gray-500 font-bold text-md" />
          <span class="font-semibold uppercase text-sm">Created Date : </span>
          <span class="font-semibold text-gray-400 text-sm leading-6">{{
            importApprovalView.createdDate
          }}</span>
        </div>
      </div>
      <div
        class="rounded-md border border-stroke p-4 bg-white shadow-default dark:border-strokedark dark:bg-boxdark"
      >
        <div class="flex items-center space-x-2 flex-wrap">
          <i class="pi pi-info-circle text-gray-500 font-bold text-md" />
          <span class="font-semibold uppercase text-sm"
            >Software/Script Language :
          </span>
          <span class="font-semibold text-gray-400 text-sm leading-6">{{
            importApprovalView.properties?.scriptLanguage
          }}</span>
        </div>
      </div>

      <div
        class="rounded-md border border-stroke p-4 bg-white shadow-default dark:border-strokedark dark:bg-boxdark"
      >
        <div class="flex items-center space-x-2 flex-wrap">
          <i class="pi pi-info-circle text-gray-500 font-bold text-md" />
          <span class="font-semibold uppercase text-sm"
            >File Content Description :
          </span>
          <span class="font-semibold text-gray-400 text-sm leading-6">
            {{ importApprovalView?.description }}
          </span>
        </div>
      </div>
      <div
        class="rounded-md border border-stroke p-4 bg-white shadow-default dark:border-strokedark dark:bg-boxdark"
      >
        <div class="flex items-center space-x-2 flex-wrap">
          <i class="pi pi-info-circle text-gray-500 font-bold text-md" />
          <span class="font-semibold uppercase text-sm"
            >Request Justification :
          </span>
          <span class="font-semibold text-gray-400 text-sm leading-6">{{
            importApprovalView?.justifications
          }}</span>
        </div>
      </div>
      <div
        v-if="tableType != 'export'"
        class="rounded-md border border-stroke p-4 bg-white shadow-default dark:border-strokedark dark:bg-boxdark"
      >
        <div class="flex items-center space-x-2 flex-wrap">
          <i class="pi pi-info-circle text-gray-500 font-bold text-md" />
          <span class="font-semibold uppercase text-sm"
            >Software License :
          </span>
          <span class="font-semibold text-gray-400 text-sm leading-6">{{
            importApprovalView?.properties?.softwareLicense
          }}</span>
        </div>
      </div>
      <div
        v-if="tableType != 'export'"
        class="rounded-md border border-stroke p-4 bg-white shadow-default dark:border-strokedark dark:bg-boxdark"
      >
        <div class="flex items-center space-x-2 flex-wrap">
          <i class="pi pi-info-circle text-gray-500 font-bold text-md" />
          <span class="font-semibold uppercase text-sm"
            >Software Website :
          </span>
          <span class="font-semibold text-gray-400 text-sm leading-6">
            {{ importApprovalView?.properties?.softwareWebsite }}
          </span>
        </div>
      </div>
    </div>
    <div class="grid grid-cols-1 sm:grid-cols-1 lg:grid-cols-2 gap-4">
      <div
        v-for="file in files"
        :key="file.name"
        class="bg-white shadow rounded-lg p-4 flex flex-col justify-between"
      >
        <div>
          <div class="flex border-stroke justify-between items-center mb-4">
            <i class="pi pi-star text-gray-500 font-bold text-md" />
            <i class="pi pi-ellipsis-v text-gray-500 font-bold text-md" />
          </div>
          <div class="flex flex-col justify-center items-center px-10">
            <svg
              xmlns="http://www.w3.org/2000/svg"
              viewBox="0 0 24 24"
              fill="#FFC107"
              width="100"
              height="100"
              class="h-14 w-14"
            >
              <path
                d="M10 4H4a2 2 0 0 0-2 2v12a2 2 0 0 0 2 2h16a2 2 0 0 0 2-2V8a2 2 0 0 0-2-2h-8l-2-2z"
              />
            </svg>
            <h3 class="text-md font-semibold mb-2 text-center">
              {{ importApprovalView.file.name }}
            </h3>
          </div>
        </div>

        <Divider />

        <div class="flex space-x-2 justify-between items-end">
          <span class="mb-4">
            <p class="text-sm text-gray-700 font-semibold">Filesize:</p>
            <p>{{ file.size }}</p>
          </span>

          <i class="pi pi-eye mb-4" @click="openFile(importApprovalView)" />
        </div>
      </div>
    </div>

    <div
      v-if="importApprovalView.status.id == 1002"
      class="flex justify-end space-x-2 mt-10"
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
  <ConfirmDialog></ConfirmDialog>

  <Dialog
    v-model:visible="visible"
    modal
    header="Reject"
    :style="{ width: '450px', innerHeight: '10px' }"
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
      <p class="text-lg mb-4">{{ "Are you sure you want to proceed?" }}</p>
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
import httpClient from "../interceptor/axios-interceptor";
import { CONSTANTS } from "../constant/AppConstants";
export default {
  name: "MyComponent",
  emits: ["handleApiCall"],
  props: {
    importApprovalView: {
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
          `/api/v1/formrequest/reject?id=${this.importApprovalView.id}&reason=${this.rejectReason}`
        );
        if (response?.status == CONSTANTS.httpStatusCode.SUCCESS) {
          console.log(CONSTANTS.httpStatusCode.SUCCESS,"===========>")
          this.$toast.add({
            severity: "success",
            summary: "Rejected",
            detail: "Request has been Rejected",
            life: 3000,
          });
         setTimeout(()=>{
          this.$emit("handleApiCall");
         },1000)
        }
      } catch (error) {
        this.$toast.add({
          severity: "warn",
          summary: "Approval Failed",
          detail: "There was an error processing your request",
          life: 3000,
        });
      } finally {
        this.loading = false;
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
      console.log(this.importApprovalView, "============>");
      try {
        const response = await httpClient.get(
          `/api/v1/formrequest/approve?id=${this.importApprovalView.id}`
        );
       
        if (response.status == CONSTANTS.httpStatusCode.SUCCESS) {
          this.$toast.add({
            severity: "success",
            summary: "Approved",
            detail: "Request has been approved",
            life: 3000,
          });
          this.loading = false;
          this.showDialog = false;
          setTimeout(()=>{
            this.$emit("handleApiCall");
          },1000)
        }
      } catch (error) {
        console.log(error);
        this.$toast.add({
          severity: "warn",
          summary: "Approval Failed",
          detail: "There was an error processing your request",
          life: 3000,
        });
        this.loading = false;
      } finally {
        this.showDialog = false;
      }
    },
  },
};
</script>
