<template>
    <DataTable
      :value="rows"
      :removableSort="removableSort"
      :tableStyle="tableStyle"
      :class="tableClass"
    >
      <template #empty>
        <div v-if="loading">
          <Loader />
        </div>
        <div v-if="!loading && rows.length === 0">
          <NoDataFound />
        </div>
      </template>
  
      <!-- Iterate over the columns passed as props -->
      <Column
        v-for="column in columns"
        :key="column.field"
        :field="column.field"
        :header="column.header"
        :style="column.style"
        :sortable="isSortable"
      >
        <template #body="slotProps">
          <div :class="column.bodyClass">
            <!-- Check if a custom template is provided for the column -->
            <slot :name="column.slotName" v-bind="slotProps">
              <!-- Default rendering if no custom template is provided -->
              {{ column.customFormatter ? column.customFormatter(slotProps.data[column.field]) : slotProps.data[column.field] }}
            </slot>
          </div>
        </template>
      </Column>
    </DataTable>
    <Pagination/>
  </template>
  
  <script>
  import Loader from "../components/common/loader.vue";
  import NoDataFound from "./common/NoDataFound.vue";
  import Pagination from "../../components/pagination/Pagination.vue"
  export default {
    props: {
      rows: {
        type: Array,
        required: true,
      },
      columns: {
        type: Array,
        required: true,
      },
      loading: {
        type: Boolean,
        default: false,
      },
      removableSort: {
        type: Boolean,
        default: true,
      },
      tableStyle: {
        type: String,
        default: "min-width: 50rem",
      },
      tableClass: {
        type: String,
        default: "mt-5 border-b border-gray-300",
      },
      isSortable: {
      type: Boolean,
      default: false,
    },
    },
    components: {
      Loader,
      NoDataFound,
      Pagination
    },
  };
  </script>
  