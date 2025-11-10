<template>
  <!-- ===== Page Wrapper Start ===== -->
  <div class="flex h-screen overflow-hidden">
    <!-- ===== Sidebar Start ===== -->
    <SidebarArea :isCollapsed="isSidebarCollapsed" />
    <!-- ===== Sidebar End ===== -->

    <!-- ===== Content Area Start ===== -->
    <div
      class="relative flex flex-1 flex-col overflow-y-auto overflow-x-hidden"
    >
      <!-- ===== Header Start ===== -->
      <Header @toggleSidebar="toggleSidebar"  />
      <!-- ===== Header End ===== -->

      <!-- ===== Main Content Start ===== -->
      <main>
        <div class="mx-auto max-w-screen-2xl p-2 md:p-4 2xl:p-10">
          <!-- <router-view></router-view> -->
           <router-view></router-view>
          <Table/>
        </div>
      </main>
      <!-- ===== Main Content End ===== -->
    </div>
  </div>
  <!-- ===== Page Wrapper End ===== -->
</template>

<script>
import Header from "../components/header/header.vue";
import SidebarArea from "../components/sidenav/sidenav.vue";
import filterHeader from "../views/filterHeader.vue"
export default {
  components: {
    Header,
    SidebarArea,
    filterHeader
  },
  data() {
    return {
      isSidebarCollapsed: false,
    };
  },
  methods: {
    toggleSidebar() {
      this.isSidebarCollapsed = !this.isSidebarCollapsed;
    },
  },
};
</script>
