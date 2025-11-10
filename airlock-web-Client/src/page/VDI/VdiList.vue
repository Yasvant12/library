<template>
  <div>
    <div
      v-for="vdi in vdiListData"
      :key="vdi.id"
      v-if="vdi?.status?.id !== 102"
      class="rounded overflow-hidden mb-4 p-6 border border-stroke bg-white shadow-sm hover:shadow-md transition-shadow"
    >
      <div class="mb-5">
        <div class="flex items-center justify-between">
          <div class="flex items-center space-x-4">
            <Avatar
              icon="pi pi-user"
              class="w-12 h-12 rounded object-cover"
              size="xlarge"
              style="background-color: #ece9fc; color: #2a1261"
              shape="circle"
            />
            <div class="space-y-2">
              <span class="font-semibold text-lg text-gray-800">
                {{ vdi.ipAddress || "VDI-38.99.82.116" }}
              </span>
              <p class="text-xs text-gray-500">
                Created on: {{ formattedDate(vdi?.createdDate) }}
              </p>
            </div>
          </div>
          <div class="flex items-center space-x-3">
            <span
              :class="{
                'bg-green-500 text-white': vdi.status.name === 'Approved',
                'bg-red text-white': vdi.status.name === 'Rejected',
                'bg-yellow-500 text-white': vdi.status.id ===1002,
              }"
              class="inline-flex text-nowrap items-center justify-center px-3 py-2  rounded-full text-white text-xs font-bold"
            >
              {{ vdi?.status?.name }}
            </span>
            <div class="space-x-5" v-if="vdi.status.id !== 1002">
              <span
                v-if="vdi.status.id !== 1004"
                @click="downloadFile"
                class="inline-flex cursor-pointer text-nowrap items-center justify-center px-4 py-2 rounded-full bg-blue-500 text-white text-xs font-bold"
              >
                Access
              </span>
              <span
                @click="openDialoge(vdi)"
                class="px-3 py-2 cursor-pointer rounded-lg bg-[#ECE9FC]"
              >
                <i class="pi pi-trash"></i>
              </span>
            </div>
          </div>
        </div>

        <div class="mt-4">
          <span
            class="inline-block bg-blue-100 text-blue-500 text-xs font-semibold mr-2 px-2.5 py-1 rounded"
          >
            How to access VDI
          </span>
          <span
            class="inline-block bg-blue-100 text-blue-500 text-xs font-semibold mr-2 px-2.5 py-1 rounded"
          >
            How to transfer files
          </span>
          <span
            class="inline-block bg-blue-100 text-blue-500 text-xs font-semibold px-2.5 py-1 rounded"
          >
            What to Do and What to Avoid.
          </span>
        </div>

        <div class="card flex justify-content-center mt-4"></div>
      </div>
    </div>
  </div>
  <Dialog
    v-model:visible="showDialog"
    :modal="true"
    :closable="false"
    :style="{ width: '450px' }"
    :header="`Approve`"
  >
    <div class="p-4 text-center">
      <p class="text-lg mb-4">
        {{ "Are you sure you want to delete this vdi?" }}
      </p>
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
            @click="deleteVDI"
            raised
          />
        </div>
      </div>
    </div>
  </Dialog>
</template>

<script>
import httpClient from "../../interceptor/axios-interceptor";
import { formattedDate, getSeverity } from "../../utils/formatedDate";
import { useVdiStore } from "../../stores/vdiStore";
import { useFileStore } from "../../stores/fileManagement";
export default {
  name: "VdiList",
  data() {
    return {
      vdiList: [],
      visible: false,
      showDialog: false,
      vdiDeleteId: null,
      loading: false,
      vdiStore: useVdiStore(),
    };
  },
  methods: {
    formattedDate(date) {
      return new Date(date).toLocaleDateString("en-US", {
        year: "numeric",
        month: "short",
        day: "numeric",
      });
    },
    openDialoge(data) {
      this.vdiDeleteId = data?.id;
      this.showDialog = true;
    },
    downloadFile() {
      const fileUrl = "http://173.212.201.133/import/vdi/qphi_tre_vdi_1.rdp";
      const link = document.createElement("a");
      link.href = fileUrl;
      link.download = "file.rdp";
      link.click();
    },
    async deleteVDI(id) {
      this.loading = true;
      try {
        const res = await httpClient.get(
          `/api/v1/vdirequest/remove?id=${this.vdiDeleteId}`
        );
        if (res.status == 200) {
          this.fetchVdiData();
          this.$router.push("/layout/VdiRequest");
        }
        this.showDialog = false;
      } catch (error) {
        console.log(error);
      } finally {
        this.loading = false;
      }
    },
    fetchVdiData() {
      const userName = localStorage.getItem("userName");
      const requestPayload = {
        sortBy: "createdDate",
        sortDir: "desc",
        pageNo: 0,
        pageSize: 100,
        filterCriteria: [
          {
            operator: "and",
            constraints: [
              {
                value: userName,
                field: "createdBy",
                matchMode: "equals",
              },
            ],
          },
        ],
      };
      this.vdiStore.fetchVdiListData(requestPayload);
    },
  },
  mounted() {
    this.fetchVdiData();
  },
  computed: {
    vdiListData() {
      return this.vdiStore.vdiListData;
    },
  },
};
</script>

<style scoped>
.card {
  max-width: 500px;
  margin: 0 auto;
}
</style>
