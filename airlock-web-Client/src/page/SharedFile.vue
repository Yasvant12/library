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
          @click="onClickReferesh"
        />
        <Button
          label="Share"
          icon="pi pi-share-alt"
          iconPos="right"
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
          @click="handleNaviagate"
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
        v-model:selection="selectedCustomers"
        :value="importApproveData"
        :rows="10"
        dataKey="id"
        :globalFilterFields="[
          'name',
          'country.name',
          'representative.name',
          'balance',
          'status',
        ]"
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
            <div class="folder-icon relative flex items-center space-x-4">
              <svg
                xmlns="http://www.w3.org/2000/svg"
                xmlns:xlink="http://www.w3.org/1999/xlink"
                version="1.1"
                width="40"
                height="40"
                viewBox="0 0 256 256"
                xml:space="preserve"
              >
                <defs></defs>
                <g
                  style="
                    stroke: none;
                    stroke-width: 0;
                    stroke-dasharray: none;
                    stroke-linecap: butt;
                    stroke-linejoin: miter;
                    stroke-miterlimit: 10;
                    fill: none;
                    fill-rule: nonzero;
                    opacity: 1;
                  "
                  transform="translate(1.4065934065934016 1.4065934065934016) scale(2.81 2.81)"
                >
                  <path
                    d="M 73.538 35.162 l -52.548 1.952 c -1.739 0 -2.753 0.651 -3.232 2.323 L 6.85 76.754 c -0.451 1.586 -2.613 2.328 -4.117 2.328 h 0 C 1.23 79.082 0 77.852 0 76.349 l 0 -10.458 V 23.046 v -2.047 v -6.273 c 0 -2.103 1.705 -3.808 3.808 -3.808 h 27.056 c 1.01 0 1.978 0.401 2.692 1.115 l 7.85 7.85 c 0.714 0.714 1.683 1.115 2.692 1.115 H 69.73 c 2.103 0 3.808 1.705 3.808 3.808 v 1.301 C 73.538 26.106 73.538 35.162 73.538 35.162 z"
                    style="
                      stroke: none;
                      stroke-width: 1;
                      stroke-dasharray: none;
                      stroke-linecap: butt;
                      stroke-linejoin: miter;
                      stroke-miterlimit: 10;
                      fill: rgb(224, 173, 49);
                      fill-rule: nonzero;
                      opacity: 1;
                    "
                    transform="matrix(1 0 0 1 0 0)"
                    stroke-linecap="round"
                  />
                  <path
                    d="M 2.733 79.082 L 2.733 79.082 c 1.503 0 2.282 -1.147 2.733 -2.733 l 10.996 -38.362 c 0.479 -1.672 2.008 -2.824 3.748 -2.824 h 67.379 c 1.609 0 2.765 1.546 2.311 3.09 L 79.004 75.279 c -0.492 1.751 -1.571 3.818 -3.803 3.803 C 75.201 79.082 2.733 79.082 2.733 79.082 z"
                    style="
                      stroke: none;
                      stroke-width: 1;
                      stroke-dasharray: none;
                      stroke-linecap: butt;
                      stroke-linejoin: miter;
                      stroke-miterlimit: 10;
                      fill: rgb(255, 200, 67);
                      fill-rule: nonzero;
                      opacity: 1;
                    "
                    transform="matrix(1 0 0 1 0 0)"
                    stroke-linecap="round"
                  />
                </g>
              </svg>
              <a
                class="hover:text-purple-600 hover:underline cursor-pointer"
                @click="handleFileDownload(data)"
                >{{ data.file.fileReferenceNumber }}</a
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
          header="size"
          style="min-width: 10rem; color: #111"
        >
          <template #body="{ data }">
            <div class="">
              <Tag
                :value="convertToMB(data.file.size)"
                :severity="getSeverity('new')"
              />
            </div>
          </template>
        </Column>
      </DataTable>
      <Pagination
      @paginationValue="handlePagination"
      :totalRecords="totalEntires"
      :pageItem="pageItemValue"
      :initialPage="currentPageNo"
    />
    </div>
  </div>
</template>

<script>
import httpClient from "../interceptor/axios-interceptor";
import { useFileStore } from "../stores/fileManagement";
import Loader from "../components/common/loader.vue";
import NoDataFound from "../components/common/NoDataFound.vue";
import Pagination from "../components/common/pagination/Pagination.vue";
export default {
  data() {
    return {
      customers: [],
      selectedCustomers: null,
      filters: null,
      importApproveData: [],
      loading:false,
      currentPageNo: 1,
        pageItemValue: 10,
        totalEntires: 20,
    };
  },
  components: { Loader, NoDataFound,Pagination },
  methods: {
    formatDate(value) {
      return value.toLocaleDateString("en-US", {
        day: "2-digit",
        month: "2-digit",
        year: "numeric",
      });
    },
    handleFileDownload(data) {
      console.log("object", data);
      const fileStore = useFileStore();
      fileStore.setFileData(data);
      this.$router.push("/layout/DownloadFile");
    },
    handleNaviagate(){
       this.$router.go(-1);
    },
    async getImportApprovalData() {
       this.loading=true;
       this.importApproveData=[];
      try {
        let filter = {
          sortBy: "createdDate",
          sortDir: "desc",
          pageNo: this.currentPageNo-1,
          pageSize: this.pageItemValue,
          filterCriteria: [
            {
              operator: "and",
              constraints: [
                {
                  value: "2",
                  field: "formType.id",
                  matchMode: "equals",
                },
                {
                  value: "1003",
                  field: "status.id",
                  matchMode: "equals",
                },
              ],
            },
          ],
        };
        let response = await httpClient.post(
          "/api/v1/formrequest/submitted",
          filter
        );
        if (response) {
          this.importApproveData = response.data.data.content;
          this.totalEntires=response.data.data.totalElements
        }
      } catch (error) {
        console.error("API call failed:", error);
      }finally{
        this.loading=false;
      }
    },
    handlePagination(itemsPerPage, currentPage) {
      console.log('object',itemsPerPage)
      this.currentPageNo = currentPage;
      this.pageItemValue = itemsPerPage;
      this.getImportApprovalData();
    },
    onClickReferesh() {
      this.getImportApprovalData();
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
          return null;
      }
    },
    convertToMB(sizeInBytes) {
      const sizeInKB = sizeInBytes / 1024;
      const sizeInMB = sizeInKB / 1024;
      return sizeInMB >= 1
        ? `${sizeInMB.toFixed(2)} MB`
        : `${sizeInKB.toFixed(2)} KB`;
    },
  },
  mounted() {
    this.getImportApprovalData();
  },
};
</script>
