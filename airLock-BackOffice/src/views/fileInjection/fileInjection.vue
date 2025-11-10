<template>
  <Toast />
  <div class="card flex item-center justify-end">
    <Button
      label="Move File"
      severity="success"
      @click="visible = true"
      outlined
    />
  </div>
  <DataTable
    :value="injectionTableData"
    removableSort
    tableStyle="min-width: 50rem"
    class="mt-5 border-b border-gray-300"
  >
  <template #empty>
    <div v-if="loading">
      <Loader />
    </div>
    <div v-if="injectionTableData?.length === 0 && !loading">
      <NoDataFound :isEmpty="status === CONSTANTS.httpStatusCode.SUCCESS" />
    </div>
  </template>
    <Column
      field="injectionDate"
      header="File Injection Date"
      style="width: 26%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700 text-nowrap">
          {{ formattedDate(data.createdDate) }}
            <!-- {{data}} -->
        </div>
      </template>
    </Column>
    <Column
      field="User"
      header="User"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700 text-nowrap">
          {{ data.createdBy }}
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
          <span class="font-bold capitalize text-gray-700">
            {{ truncateDescription(data.file.name, 20) }}
          </span>
        </div>
      </template>
    </Column>
    <Column
      field="description"
      header="Description"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div
          class="font-bold capitalize text-gray-700 text-nowrap"
          :title="data.description.length > 25 ? data.description : ''"
        >
          {{ truncateDescription(data.description, 20) }}
            <!-- {{data}} -->
        </div>
      </template>
    </Column>
    <Column
      field="status"
      header="Status"
      style="width: 25%; color: #100c08; font-weight: 800; font-size: 15px"
    >
      <template #body="{ data }">
        <div class="font-bold capitalize text-gray-700 text-nowrap">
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
  <!-- <Sidebar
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
          <div class="text-gray-500 font-semibold text-xl">Export Approval</div>
        </div>
      </div>
    </template>
    <importApprovalDetails
      :importApprovalView="viewData"
      @handleApiCall="handleApiCall"
      :tableType="tableType"
    />
  </Sidebar> -->
  <Dialog
    v-model:visible="visible"
    header="Move File"
    :style="{ width: '35rem' }"
    :position="'right'"
    :modal="true"
    :draggable="false"
  >
    <MoveFIle @handleCloseModal="handleCloseModal" @getInjectionFileData="getInjectionFileData" />
  </Dialog>
</template>

<script>
import pagination from "../../components/pagination/Pagination.vue";
import importApprovalDetails from "../../views/importApprovalDetails.vue";
import Loader from "../../components/common/loader.vue";
import { formattedDate,truncateDescription,getSeverity } from "../../utils/formatedDate";
  import NoDataFound from "../../components/common/NoDataFound.vue"
import FileUpload from "../../components/common/FileUpload.vue";
import MoveFIle from "./MoveFIle.vue";
import { mapActions, mapGetters } from "vuex";
import { CONSTANTS } from "../../constant/AppConstants";
export default {
  data() {
    return {
      visibleRight: false,
      currentPageNo: 1,
      pageItemValue: 10,
      injectionTableData: [],
      status: 200,
      formattedDate,
      getSeverity,
      truncateDescription,
      tableType: "export",
      viewData: null,
      visible: false,
      selectedUser: null,
      filterCriteria: [],
      totalEntires: 0,
      status: 200,
      paginationInfo: {
        pageNo: 1,
        pageSize: 10,
      },
      loading:false,
      CONSTANTS
    };
  },
  components: {
    pagination,
    importApprovalDetails,
    Loader,
    FileUpload,
    NoDataFound,
    MoveFIle,
  },
  mounted () {
    this.getInjectionFileData();
  },
  methods: {
    ...mapActions("tableData", ["getTableList"]),
    getInjectionFileData() {
      this.getTableList({
        filter: {
          sortBy: "createdDate",
          sortDir: "desc",
          pageNo: this.paginationInfo.pageNo - 1,
          pageSize: this.paginationInfo.pageSize,
          filterCriteria:
            this.filterCriteria.length > 0
              ? this.filterCriteria
              : [
                  {
                    operator: "and",
                    constraints: [
                      {
                        value: "3",
                        field: "formType.id",
                        matchMode: "equals",
                      },
                    ],
                  },
                ],
        },
      });
    },
    toggle(event) {
      this.$refs.menu.toggle(event);
    },

    handleApiCall() {
      console.log("called");
      this.$emit("getApprovalAPI");
      this.visibleRight = false;
    },
    handleFileSelect(data) {
      console.log(data, "data------>");
    },
    handleAction(id) {
      alert(`Action triggered for ID ${id}`);
    },
    viewDetails(data) {
      this.viewData = data;
      this.visibleRight = true;
    },
    handlePagination(itemsPerPage, currentPage) {
      this.paginationInfo.pageNo=currentPage;
      this.paginationInfo.pageSize=itemsPerPage;
      // this.currentPageNo = currentPage;
      // this.pageItemValue = itemsPerPage;
      this.getInjectionFileData();
    },
    handleCloseModal(res) {
      this.visible = false;
      this.getInjectionFileData();
      if (res == 200) {
        this.$toast.add({
          severity: "success",
          summary: "File has been moved sucessfully",
          detail: "Success Message",
          life: 3000,
        });
      }
    },
    truncateDescription(description, length) {
      if (description.length > length) {
        return description.substring(0, length) + "...";
      }
      return description;
    },
  },
  watch: {
    importExportList: {
      deep: true,
      handler(newValue) {
        console.log(newValue,"newValue")
        console.log(newValue?.data?.data?.totalElements);
        if (newValue.status === CONSTANTS.httpStatusCode.SUCCESS) {
          this.injectionTableData = newValue?.data?.data?.content ?? [];
          this.totalEntires = newValue?.data?.data?.totalElements;
        } else {
          (this.injectionTableData = []), (this.totalEntires = 0);
        }
        this.status = newValue?.status ?? 500;
      },
    },
    tableLoader: {
      deep: true,
      handler(newValue) {
        console.log(newValue, "newValue");
        this.loading = newValue;
      },
    },
  },
  computed: {
    ...mapGetters("tableData", ["importExportList", "tableLoader"]),
  },
};
</script>
