<template>
  <div>
    <filterHeader @onChangeSearch="updateFilters"  @onRefresh="refreshPage"/>
    <importApprovalTable
      :tableData="dummyData"
      :loading="Loading"
      @getApprovalAPI="getImportApprovalData"
      :status="status"
      @pageValue="handlePagination"
      :totalEntires="this.totalEntires"
    />
  </div>
</template>

<script>
import importApprovalTable from "../components/ImportApprovalTable.vue";
import { CONSTANTS } from "../constant/AppConstants";
import filterHeader from "./filterHeader.vue";
import { mapActions, mapGetters } from "vuex";
export default {
  components: {
    importApprovalTable,
    filterHeader,
  },
  data() {
    return {
      Loading: false,
      dummyData: [],
      filterCriteria: [],
      totalEntires: 0,
      status: 200,
      paginationInfo: {
        pageNo: 1,
        pageSize: 10,
      },
    };
  },
  methods: {
    ...mapActions("tableData", ["getTableList"]),
    refreshPage(){
      this.paginationInfo.pageNo=1;
      this.filterCriteria=[];
      this.getImportApprovalData();
    },
    getImportApprovalData() {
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
                        value: "1",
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
      this.getImportApprovalData();
    },
    updateFilters(data, value) {
      this.paginationInfo.pageNo=1;
      console.log("asfgddf",data,value)
      this.filterCriteria = [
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
      this.getImportApprovalData();
    },
  },
  mounted() {
    this.getImportApprovalData();
  },
  watch: {
    importExportList: {
      deep: true,
      handler(newValue) {
        console.log(newValue?.data?.data?.totalElements);
        if (newValue.status === CONSTANTS.httpStatusCode.SUCCESS) {
          this.dummyData = newValue?.data?.data?.content ?? [];
          this.totalEntires = newValue?.data?.data?.totalElements;
        } else {
          (this.dummyData = []), (this.totalEntires = 0);
        }
        this.status = newValue?.status ?? 500;
      },
    },
    tableLoader: {
      deep: true,
      handler(newValue) {
        console.log(newValue, "newValue");
        this.Loading = newValue;
      },
    },
  },
  computed: {
    ...mapGetters("tableData", ["importExportList", "tableLoader"]),
  },
};
</script>
