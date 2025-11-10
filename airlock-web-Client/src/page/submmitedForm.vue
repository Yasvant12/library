<template>
    <div class="flex flex-col space-y-6 bg-white h-full bg-gray-100 p-6 rounded-lg shadow-md">
      <DataTable
        :value="submittedData"
        removableSort
        tableStyle="min-width: 50rem"
        class="mt-5 border-b border-gray-300"
      >
        <template #empty>
          <div v-if="loading">
            <Loader />
          </div>
          <div v-if="submittedData?.length === 0 && !loading">
            <NoDateFound :isEmpty="status === 200" />
          </div>
        </template>
        <Column
          field="RequestDate"
          header="Requested Date"
          style="width: 25%; color: #000"
        >
          <template #body="{ data }">
            <div class="font-semibold capitalize text-black text-nowrap">
              {{ formattedDate(data.createdDate) }}
            </div>
          </template>
        </Column>
        <Column
          field="userGroup"
          header="User Group"
          style="width: 25%; color: #111"
        >
          <template #body="{ data }">
            <div class="font-semibold capitalize text-black">
              {{ data.userGroup }}
            </div>
          </template>
        </Column>
        <Column
          field="fileData"
          header="File"
          style="width: 25%; color: #111"
        >
          <template #body="{ data }">
            <div class="flex items-center gap-2">
              <span class="font-semibold capitalize text-black">{{
                truncateDescription(data.file.name, 20) 
              }}</span>
            </div>
          </template>
        </Column>
        <Column
          field="description"
          header="Description"
          style="width: 25%; color: #111"
        >
          <template #body="{ data }">
            <div class="font-semibold capitalize text-gray-500">
              {{ truncateDescription(data.description, 20) }}
            </div>
          </template>
        </Column>
        <Column
          field="justification"
          header="Justification"
          style="width: 25%; color: #111"
        >
          <template #body="{ data }">
            <div :class="`font-semibold capitalize text-gray-500`">
              {{ truncateDescription(data.justifications, 20) }}
            </div>
          </template>
        </Column>
        <Column
          field="Status"
          header="Status"
          style="width: 25%; color: #111"
        >
          <template #body="{ data }">
            <div :class="`font-semibold capitalize text-gray-500 text-nowrap`">
              <Tag
                :value="truncateDescription(data.status.name,8)"
                :severity="getSeverity(data.status.name)"
              />
            </div>
          </template>
        </Column>
      </DataTable>
      <pagination
        @paginationValue="handlePagination"
        :totalRecords="totalEntires"
        :pageItem="pageItemValue"
        :initialPage="currentPageNo"
      />
    </div>

  </template>
  
  <script>
  import httpClient from "../interceptor/axios-interceptor";
  import pagination from "../components/common/pagination/Pagination.vue";
  import Loader from "../components/common/loader.vue";
  import moment from "moment";
  import NoDataFound from "../components/common/NoDataFound.vue";
  import { getSeverity } from "../utils/formatedDate";
  export default {
    data() {
      return {
        visibleRight: false,
        currentPageNo: 1,
        pageItemValue: 10,
        totalEntires:0,
        submittedData: [],
        getSeverity,
        loading: false,
        status:200
      };
    },
    components: { pagination,Loader,NoDataFound },
    methods: {
      handleAction(id) {
        alert(`Action triggered for ID ${id}`);
      },
      handlePagination(itemsPerPage, currentPage) {
      console.log('object',itemsPerPage)
      this.currentPageNo = currentPage;
      this.pageItemValue = itemsPerPage;
      this.getSubmittedForm();
    },
      truncateDescription(description, length) {
        if (description.length > length) {
          return description.substring(0, length) + "...";
        }
        return description;
      },
      async getSubmittedForm() {
        this.loading=true;
        this.submittedData=[];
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
                    value: "1",
                    field: "formType.id",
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
            console.log(response, "response");
            this.submittedData = response.data.data.content;
            this.status=response.status;
            this.Loading = false;
            this.totalEntires=response.data.data.totalElements
          }
        } catch (error) {
          console.error("API call failed:", error);
          this.Loading = false;
          this.status=500;
        }
      },
      formattedDate(date) {
        return moment(new Date(date)).format("YYYY-MM-DD HH:mm:ss A");
      },
    },
    mounted() {
      this.getSubmittedForm();
    },
  };
  </script>
  