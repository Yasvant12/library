<template>
  <div class="min-h-full">
    <div
      class="flex justify-between items-center bg-white px-4 py-3 rounded-md mb-4"
    >
      <div class="flex space-x-4">
        <Button
          type="referesh"
          label="Referesh"
          iconPos="right"
          icon="pi  pi-refresh"
          severity="info"
          size="small"
          outlined
        />
        <Button
          label="Navigate"
          icon="pi pi-arrow-circle-right"
          severity="info"
          iconPos="right"
          size="small"
          outlined
          @click="goBack"
        />
      </div>
      <div class="flex items-center border border-gray-300 rounded p-2">
        <i class="pi pi-search text-gray-500"></i>
        <input
          type="text"
          v-model="value1"
          placeholder="Search"
          class="ml-2 outline-none flex-1"
        />
      </div>
    </div>
    <div
      class="flex flex-col space-y-6 bg-white h-full bg-gray-100 p-6 rounded-lg shadow-md"
    >
      <DataTable
        v-model:filters="filters"
        :value="selectedFileData"
        :rows="10"
        dataKey="id"
      >
        <template #empty>
          <div v-if="loading">
            <Loader />
          </div>
          <div v-if="submittedData?.length === 0 && !loading">
            <NoDateFound :isEmpty="status === 200" />
          </div>
        </template>
        <Column selectionMode="multiple" headerStyle="width: 3rem"></Column>

        <Column
          field="name"
          header="Name"
          style="min-width: 14rem; color: #111"
        >
          <template #body="{ data }">
            <!-- {{ data }} -->
            <div class="folder-icon relative flex items-center space-x-4">
              <img src="../assets//text.png" class="h-10 w-10" alt="" />
              <a
                @click.prevent="downloadDummyFile(data)"
                href="#"
                class="hover:text-purple-600 hover:underline"
                >{{ data.file.name }}</a
              >
            </div>
          </template>
        </Column>

        <Column
          field="date"
          header="Date Modified"
          style="min-width: 14rem; color: #111"
        >
          <template #body="{ data }">
            {{ formatDate(new Date()) }}
          </template>
        </Column>

        <Column
          field="status"
          header="Status"
          style="min-width: 10rem; color: #111"
        >
          <template #body="{ data }">
            <Tag
              :value="data.status.name"
              :severity="getSeverity(data.status)"
            />
          </template>
        </Column>
        <Column
          field="size"
          header="Size"
          style="min-width: 10rem; color: #111"
        >
          <template #body="{ data }">
            <Tag
              :value="convertToMB(data.file.size)"
              :severity="getSeverity('new')"
            />
          </template>
        </Column>
      </DataTable>
    </div>
  </div>
</template>

<script>
import { convertToMB } from "../utils/index";
import { useFileStore } from "../stores/fileManagement";
import httpClient from "../interceptor/axios-interceptor";
import Loader from "../components/common/loader.vue";
import NoDataFound from "../components/common/NoDataFound.vue";
export default {
  name: "DownloadFile",
  data() {
    return {
      selectedFileData: [],
      selectedCustomers: null,
      filters: null,
    };
  },
  components:{Loader,NoDataFound},
  methods: {
    formatDate(value) {
      return value.toLocaleDateString("en-US", {
        day: "2-digit",
        month: "2-digit",
        year: "numeric",
      });
    },
    getSeverity(status) {
      switch (status) {
        case "unqualified":
          return "danger";
        case "qualified":
          return "success";
        case "new":
          return "info";
        case "negotiation":
          return "warning";
        case "renewal":
          return "warning";
        case "proposal":
          return "info";
        default:
          return "info";
      }
    },
    goBack() {
      this.$router.go(-1); 
    },
    convertToMB(sizeInBytes) {
      const sizeInKB = sizeInBytes / 1024;
      const sizeInMB = sizeInKB / 1024;
      return sizeInMB >= 1
        ? `${sizeInMB.toFixed(2)} MB`
        : `${sizeInKB.toFixed(2)} KB`;
    },
    forceFileDownload(response, title) {
      console.log(title);
      const url = window.URL.createObjectURL(new Blob([response.data]));
      const link = document.createElement("a");
      link.href = url;
      link.setAttribute("download", title);
      document.body.appendChild(link);
      link.click();
    },
    async downloadDummyFile(fileName) {
      try {
        const response = await httpClient.get(`/upload${fileName.file.path}`);
        console.log("Response", response);
        this.forceFileDownload(response, fileName.file.name);
      } catch (error) {
        console.error("Download failed:", error);
      }
    },
  },
  mounted() {
    const fileStore = useFileStore();
    this.selectedFileData = fileStore.getFileData();
    console.log(this.selectedFileData, "filedata");
  },
};
</script>
