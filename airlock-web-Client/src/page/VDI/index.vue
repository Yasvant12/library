<template>
  <div>
    <div v-if="vdiListData.length > 0">
      <VdiList @fetchVdiData="fetchVdiData"/>
    </div>
    <div v-else>
      <VdiRequestFrom />
    </div>
  </div>
</template>
<script>
import VdiList from "./VdiList.vue";
import VdiRequestFrom from "./VdiRequestFrom.vue";
import httpClient from "../../interceptor/axios-interceptor";
import { useVdiStore } from "../../stores/vdiStore";
import { useFileStore } from "../../stores/fileManagement";
export default {
  name: "VDIComponent",
  components: {
    VdiRequestFrom,
    VdiList,
  },
  data() {
    return {
      vdiListData: [],
      vdiStore: useVdiStore(),
    };
  },
  methods: {
    fetchVdiData() {
      // const fileStore=useFileStore();
      // const userName=fileStore.userData.email;
     const userName=localStorage.getItem("userName")
   console.log(userName,"username")
      const requestPayload = {
        sortBy: "createdDate",
        sortDir: "desc",
        pageNo: 0,
        pageSize: 100,
        filterCriteria: [
          {
            operator: "and",
            constraints: [
              {
                value: userName,
                field: "createdBy",
                matchMode: "equals",
              },
            ],
          },
        ],
      };
      this.vdiStore.fetchVdiListData(requestPayload);
    },
  },
  mounted() {
    this.fetchVdiData();
  },
  computed: {
    vdiListData() {
      return this.vdiStore.vdiListData;
    },
  },
};
</script>
