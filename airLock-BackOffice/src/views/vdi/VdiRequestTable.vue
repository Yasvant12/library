<template>
  <DataTable
    :value="tableData"
    removableSort
    tableStyle="min-width: 60rem"
    class="mt-5 border-b border-gray-300"
  >
    <template #empty>
      <div v-if="loading">
        <Loader />
      </div>
      <div v-if="tableData?.length === 0 && !loading">
        <NoDataFound :isEmpty="status === 200" />
      </div>
    </template>
    <Column
      field="RequestDate"
      header="Requested Date"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700">
          {{formattedDate( data?.createdDate) }}
        </div>
      </template>
    </Column>
    <Column
      field="RequestedUser"
      header="Requested User"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700">
          {{ data?.requestedUser }}
        </div>
      </template>
    </Column>
    <Column
      field="email"
      header="Email"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700">
          {{truncateDescription(data.email , 20) }}
        </div>
      </template>
    </Column>
    <Column
      field="PhoneNumber"
      header="Phone Number"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700">
          {{ data?.phoneNumber }}
        </div>
      </template>
    </Column>
    <Column
      field="duration"
      header="Duration"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div :class="`font-bold capitalize text-gray-700`">
          {{data?.accessDuration?.name}}
          <!-- {{ truncateDescription(data.duration, 20) }} -->
        </div>
      </template>
    </Column>
    <Column
      field="status"
      header="Status"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div :class="`font-bold capitalize text-gray-700 text-nowrap`">
          <!-- {{ data }} -->
          <Tag
            :value="truncateDescription(data.status.name, 8)"
            :severity="getSeverity(data.status.name)"
          />
        </div>
      </template>
    </Column>
    <Column
      field="action"
      header="Action"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data, index }">
        <div class="flex space-x-3">
          <div
            class="cursor-pointer border border-gray-400 p-2 rounded-md text-sm flex justify-center items-center gap-2"
            @click="viewDetails(data)"
          >
            <i class="pi pi-eye text-black"></i>
          </div>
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
  <Sidebar
    v-model:visible="visibleRight"
    header="Right Sidebar"
    position="right"
    class="w-[50%]"
    :showCloseIcon="false"
  >
    <template v-slot:header>
      <div class="p-7 contents">
        <div class="flex gap-2 items-center">
          <i
            @click="handleCloseModal"
            class="pi pi-chevron-left cursor-pointer text-gray-500 font-bold text-md"
          />
          <div class="text-gray-500 font-semibold text-xl">VDI Approval</div>
        </div>
      </div>
    </template>
    <VdirequestDetails  :approvalData="viewData" @getVDITableList="getVDITableList"/>
  </Sidebar>
</template>

<script>
import pagination from "../../components/pagination/Pagination.vue";
import importApprovalDetails from "../../views/importApprovalDetails.vue";
import Loader from "../../components/common/loader.vue";
import { formattedDate,truncateDescription,getSeverity } from "../../utils/formatedDate";
import NoDataFound from "../../components/common/NoDataFound.vue";
import httpsClient from "../../interceptor/axios-interceptor";
import VdirequestDetails from "./VdirequestDetails.vue";
import { CONSTANTS } from "../../constant/AppConstants";
export default {
  data() {
    return {
      visibleRight: false,
      currentPageNo: 1,
      pageItemValue: 10,
      formattedDate,
      getSeverity,
      truncateDescription,
      tableData:[],
      loading:false,
      status:200,
      totalEntires:0,
      viewData:null
    };
  },
  emits: ["getApprovalAPI", "pageValue"],
  components: { pagination, importApprovalDetails, Loader, NoDataFound,VdirequestDetails },
  methods: {
    handleApiCall() {
      console.log("called");
      this.$emit("getApprovalAPI");
      this.visibleRight = false;
    },
    viewDetails(data) {
      console.log(data)
      this.viewData = data;
      this.visibleRight = true;
    },
    handlePagination(itemsPerPage, currentPage) {
      this.currentPageNo = currentPage;
      this.pageItemValue = itemsPerPage;
      this.getVDITableList();
    },
    handleCloseModal() {
      this.visibleRight = false;
    },
    async getVDITableList() {
      this.handleCloseModal()
      let requestPayload = {
        sortBy: "createdDate",
        sortDir: "desc",
        pageNo: this.currentPageNo-1,
        pageSize: this.pageItemValue,
        filterCriteria: [],
      };
      this.loading=true;
      try {
        let response = await httpsClient.post(
          "/api/v1/vdirequest/list",
          requestPayload
        );
        if(response.status==CONSTANTS.httpStatusCode.SUCCESS){
          this.status=200;
          this.tableData=response.data.data.content;
          this.totalEntires=response.data.data.totalElements
        }
      } catch (error) {
        this.status=500;
        console.log(error);
      } finally {
        this.loading=false;
      }
    },
  },
  mounted() {
    this.getVDITableList();
  },
};
</script>
