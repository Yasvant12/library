<template>
  <div>
    <filterHeader  @onChangeSearch="updateFilters"  @onRefresh="refreshPage"/>
    <exportApprovalTable
      :tableData="dummyData"
      :loading="Loading"
      @getApprovalAPI="getExportApprovalData"
      :status="status"
        @pageValue="handlePagination"
      :totalEntires="this.totalEntires"
    />
  </div>
</template>

<script>
import exportApprovalTable from "../components/exportApprovalTable.vue";
import filterHeader from "./filterHeader.vue";
import httpClient from "../interceptor/axios-interceptor";
import { mapActions, mapGetters } from "vuex";
import { CONSTANTS } from "../constant/AppConstants";
export default {
  components: {
    exportApprovalTable,
    filterHeader,
  },
  data() {
    return {
      Loading: false,
      export: "export",
      dummyData: [],
      filterCriteria: [],
      status: 200,
      paginationInfo: {
        pageNo: 1,
        pageSize: 10,
      },
      totalEntires: 0,
    };
  },
  methods: {
    ...mapActions("tableData", ["getTableList"]),
    refreshPage(){
      this.paginationInfo.pageNo=1;
      this.filterCriteria=[];
      this.getExportApprovalData();
    },
    getExportApprovalData() {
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
                        value: "2",
                        field: "formType.id",
                        matchMode: "equals",
                      },
                    ],
                  },
                ],
        },
      });
    },
    handlePagination(itemsPerPage, currentPage) {
      this.paginationInfo.pageNo = currentPage;
      this.paginationInfo.pageSize = itemsPerPage;
      this.getExportApprovalData();
    },
    updateFilters(data, value) {
      this.paginationInfo.pageNo=1;
      this.filterCriteria = [
        {
          operator: "and",
          constraints: [
            {
              value: "2",
              field: "formType.id",
              matchMode: "equals",
            },
          ],
        },
      ];
      const addOrUpdateConstraint = (field,fieldValue,matchMode = "contains") => {
        const constraintIndex = this.filterCriteria[0].constraints.findIndex(
          (item) => item.field === field
        );

        if (constraintIndex !== -1) {
          this.filterCriteria[0].constraints[constraintIndex].value =
            fieldValue;
        } else {
          this.filterCriteria[0].constraints.push({
            value: fieldValue,
            field: field,
            matchMode: matchMode,
          });
        }
      };
      if (value === "userGroup") {
        addOrUpdateConstraint("userGroup", data);
      }
      if (value =="fileName") {
        addOrUpdateConstraint("fileName", data);
      }
      if (value == "description") {
        addOrUpdateConstraint("description", data);
      }
      if (value == "status") {
        let matchMode="equals";
        addOrUpdateConstraint("status.id", data.id,matchMode);
      }
      this.getExportApprovalData();
    },
  },
  mounted() {
    this.getExportApprovalData();
  },
  watch: {
    importExportList: {
      deep: true,
      handler(newValue) {
        if (newValue.status === CONSTANTS.httpStatusCode.SUCCESS) {
          this.dummyData = newValue?.data?.data?.content ?? [];
          this.totalEntires = newValue?.data?.data?.totalElements ?? [];
        } else {
          (this.dummyData = []), (this.totalEntires = 0);
        }
        this.status = newValue?.status ?? 500;
      },
    },
    tableLoader: {
      deep: true,
      handler(newValue) {
        this.Loading = newValue;
      },
    },
  },
  computed: {
    ...mapGetters("tableData", ["importExportList", "tableLoader"]),
  },
};
</script>
