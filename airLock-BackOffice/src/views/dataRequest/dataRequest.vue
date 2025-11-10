<template>
  <DataTable
    :value="tableData"
    removableSort
    tableStyle="min-width: 60rem"
    class="mt-5 border-b border-gray-300"
  >
    <template #empty>
        <div v-if="Loading">
          <Loader />
        </div>
        <div v-if="tableData?.length === 0 && !Loading">
          <NoDataFound :isEmpty="status === CONSTANTS.httpStatusCode.SUCCESS" />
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
          {{ data?.createdBy }}
        </div>
      </template>
    </Column>
    <Column
      field="userGroup"
      header="user Group"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700">
         {{data?.userGroup}}
        </div>
      </template>
    </Column>
    <Column
      field="file"
      header="File"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700">
          {{truncateDescription( data?.file?.name,10) }}
        </div>
      </template>
    </Column>
    <Column
      field="description"
      header="Description"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div :class="`font-bold capitalize text-gray-700`">
          {{truncateDescription(data?.description,10)}}
        </div>
      </template>
    </Column>
    <Column
      field="justification"
      header="Justification"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div :class="`font-bold capitalize text-gray-700`">
          {{truncateDescription(data?.justifications,10)}}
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
      class="w-[45%]"
      :showCloseIcon="false"
    >
      <template v-slot:header>
        <div class="p-7 contents">
          <div class="flex gap-2 items-center">
            <i
              @click="handleCloseModal"
              class="pi pi-chevron-left cursor-pointer text-gray-500 font-bold text-md"
            />
            <div class="text-gray-500 font-semibold text-xl">Data Request</div>
          </div>
        </div>
      
      </template>
      <DataRequestView :viewData="viewData" @getRequestData="getRequestData"/>
    </Sidebar>
</template>

<script>
import pagination from "../../components/pagination/Pagination.vue";
import Loader from "../../components/common/loader.vue";
import {
  formattedDate,
  truncateDescription,
  getSeverity,
} from "../../utils/formatedDate";
import NoDataFound from "../../components/common/NoDataFound.vue";
import { mapActions, mapGetters } from "vuex";
import DataRequestView from "./DataRequestView.vue"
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
      tableData: [],
      Loading: false,
      status: 200,
      totalEntires: 0,
      viewData: null,
      CONSTANTS
    };
  },
  emits: ["getApprovalAPI", "pageValue"],
  components: { pagination, Loader, NoDataFound,DataRequestView },
  methods: {
    ...mapActions("tableData", ["getTableList"]),
    handleApiCall() {
      console.log("called");
      this.$emit("getApprovalAPI");
      this.visibleRight = false;
    },
    viewDetails(data) {
      this.viewData = data;
      this.visibleRight = true;
    },
    handlePagination(itemsPerPage, currentPage) {
      this.currentPageNo = currentPage;
      this.pageItemValue = itemsPerPage;
      this.getRequestData();
    },
    handleCloseModal() {
      this.visibleRight = false;
    },
    getRequestData() {
      this.handleCloseModal();
      this.getTableList({
        filter: {
          sortBy: "createdDate",
          sortDir: "desc",
          pageNo: this.currentPageNo - 1,
          pageSize: this.pageItemValue,
          filterCriteria: [
            {
              operator: "and",
              constraints: [
                {
                  value: "4",
                  field: "formType.id",
                  matchMode: "equals",
                },
              ],
            },
          ],
        },
      });
    },
  },
  mounted() {
    this.getRequestData();
  },
  watch: {
    importExportList: {
      deep:true,
      handler(newValue){
        console.log(newValue?.data?.data)
        if (newValue.status === CONSTANTS.httpStatusCode.SUCCESS) {
          this.tableData = newValue?.data?.data?.content ?? [];
          this.totalEntires = newValue?.data?.data?.totalElements
        } else {
          (this.tableData = []), (this.totalEntires = 0);
        }
        this.status = newValue?.status ?? 500;
      }
    },
    tableLoader: {
      deep: true,
      handler(newValue) {
        console.log(newValue,"newValue")
        this.Loading = newValue;
      },
    },
  },
  computed: {
    ...mapGetters("tableData", ["importExportList", "tableLoader"]),
  },
};
</script>
