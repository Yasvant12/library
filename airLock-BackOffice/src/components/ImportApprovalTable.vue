<template>
  <DataTable
    :value="tableData"
    removableSort
    tableStyle="min-width: 50rem"
    class="mt-5 border-b border-gray-300"
  >
    <template #empty>
      <div v-if="loading">
        <Loader />
      </div>
      <div v-if="tableData?.length === 0 && !loading">
        <NoDataFound :isEmpty="status === CONSTANTS.httpStatusCode.SUCCESS" />
      </div>
    </template>
    <Column
      field="RequestDate"
      header="Requested Date"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700 text-nowrap">
          {{ formattedDate(data.createdDate) }}
        </div>
      </template>
    </Column>
    <Column
      field="createdby"
      header="Requested User"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700 text-nowrap">
          {{ data?.createdBy }}
        </div>
      </template>
    </Column>
    <Column
      field="userGroup"
      header="User Group"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700 text-nowrap">
          {{ data.userGroup }}
        </div>
      </template>
    </Column>
    <Column
      field="fileData"
      header="File"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="flex items-center gap-2">
          <span class="font-bold capitalize text-gray-700 text-nowrap">{{
            truncateDescription(data.file.name, 20)
          }}</span>
        </div>
      </template>
    </Column>
    <Column
      field="description"
      header="Description"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700 text-nowrap">
          {{ truncateDescription(data.description, 20) }}
        </div>
      </template>
    </Column>
    <Column
      field="justification"
      header="Justification"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div :class="`font-bold capitalize text-gray-700 text-nowrap`">
          {{ truncateDescription(data.justifications, 20) }}
          <!-- {{ data.justifications }} -->
        </div>
      </template>
    </Column>
    <Column
      field="Status"
      header="Status"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div :class="`font-bold capitalize text-gray-700 text-nowrap`">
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
            class="cursor-pointer  border border-gray-400 p-2 rounded-md text-sm flex justify-center items-center gap-2"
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
            class="pi pi-chevron-left cursor-pointer text-primary-300 text-sm"
          />
          <div class="text-primary-300 font-bold uppercase">
            Import Approval
          </div>
        </div>
      </div>
    </template>
    <importApprovalDetails
      :importApprovalView="viewData"
      @handleApiCall="handleApiCall"
      :tableType="tableType"
    />
  </Sidebar>
</template>

<script>
import pagination from "../components/pagination/Pagination.vue";
import importApprovalDetails from "../views/importApprovalDetails.vue";
import Loader from "../components/common/loader.vue";
import NoDataFound from "./common/NoDataFound.vue";
import { formattedDate,truncateDescription,getSeverity } from "../utils/formatedDate";
import { CONSTANTS } from "../constant/AppConstants";
export default {
  data() {
    return {
      visibleRight: false,
      currentPageNo: 1,
      pageItemValue: 10,
      dummyData: [],
      viewData: "",
      getSeverity,
      formattedDate,
      truncateDescription,
      tableType: "import",
      CONSTANTS
    };
  },
  emits: ["getApprovalAPI", "pageValue"],
  props: {
    tableData: {
      type: Array,
    },
    loading: {
      type: Boolean,
    },
    status: {
      type: Number,
    },
    totalEntires: {
      type: Number,
    },
  },
  components: { pagination, importApprovalDetails, Loader, NoDataFound },
  methods: {
    viewDetails(data) {
      this.viewData = data;
      this.visibleRight = true;
    },
    handlePagination(itemsPerPage, currentPage) {
      this.currentPageNo = currentPage;
      this.pageItemValue = itemsPerPage;
      this.$emit("pageValue", itemsPerPage, currentPage);
    },
    handleApiCall() {
      this.$emit("getApprovalAPI");
      this.visibleRight = false;
      console.log("called");
    },
  },
};
</script>
