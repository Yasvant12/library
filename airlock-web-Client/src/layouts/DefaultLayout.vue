<template>
  <!-- ===== Page Wrapper Start ===== -->
  <div class="flex h-screen overflow-hidden">
    <!-- ===== Sidebar Start ===== -->
    <SidebarArea :userDetails="userDetails" />
    <!-- ===== Sidebar End ===== -->

    <!-- ===== Content Area Start ===== -->
    <div
      class="relative flex flex-1 flex-col overflow-y-auto overflow-x-hidden"
    >
      <!-- ===== Header Start ===== -->
      <HeaderArea :userDetails="userDetails" />
      <!-- ===== Header End ===== -->

      <!-- ===== Main Content Start ===== -->
      <main>
        <div class="mx-auto max-w-screen-2xl p-4 md:p-6 2xl:p-10">
          <router-view></router-view>
        </div>
      </main>
      <!-- ===== Main Content End ===== -->
    </div>
  </div>
  <!-- ===== Page Wrapper End ===== -->
</template>

<script>
import HeaderArea from "../components/Header/HeaderArea.vue";
import SidebarArea from "../components/Sidebar/SidebarArea.vue";
import httpClient from "../interceptor/axios-interceptor";
export default {
  components: {
    HeaderArea,
    SidebarArea,
  },
  data() {
    return {
      userDetails:[]
    }
  },
  methods: {
    async getUserDetails() {
      try {
        const response = await httpClient.get("/api/v1/user/user");
        this.userDetails=response;
        console.log("object======>",response)
      } catch (error) {
        console.log(error);
      }
    },
  },
mounted () {
  this.getUserDetails();
},
};
</script>
