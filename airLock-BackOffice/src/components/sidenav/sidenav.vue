<template>
  <aside
    class="bg-[#30334e] shadow-md text-white w-64 h-screen p-4 hidden lg:block"
  >
    <div class="flex items-start justify-center">
      <p class="text-[#d7d8ee] font-bold text-xl m-4">QPHI - FinConnect</p>
    </div>
    <nav>
      <ul class="space-y-3">
        <li v-for="item in menuItems" :key="item.id">
          <router-link
            :to="item.route"
            @click="setActiveTab(item.id)"
            :class="[
              'group cursor-pointer relative flex items-center gap-3 py-3 px-4 font-semibold rounded-md duration-300 ease-in-out shadow-md',
              activeTab === item.id
                ? 'bg-gray-700 text-white'
                : 'bg-[#282a42] text-gray-300 hover:bg-gray-700 hover:text-white',
            ]"
          >
            <svg
             v-if="item.iconType=='svg'"
              xmlns="http://www.w3.org/2000/svg"
              viewBox="0 0 24 24"
              fill="currentColor"
              class="h-6 w-6 group-hover:fill-current group-hover:text-white transition-all duration-300 ease-in-out"
            >
              <path :d="item.icon" />
            </svg>
            <i  v-else :class="item.icon"></i>
            {{ item.name }}
          </router-link>
        </li>
      </ul>
    </nav>
  </aside>
</template>

<script>
export default {
  name: "sidenav",
  data() {
    return {
      activeTab:1,
      menuItems: [
        {
          id:1,
          name: "Import approval",
          icon: `M21 3H3C2.44772 3 2 3.44772 2 4V20C2 20.5523 2.44772 21 3 21H21C21.5523 21 22 20.5523 22 20V4C22 3.44772 21.5523 3 21 3ZM12 16C10.3431 16 9 14.6569 9 13H4V5H20V13H15C15 14.6569 13.6569 16 12 16ZM16 11H13V14H11V11H8L12 6.5L16 11Z`,
          route: "/layout/import-approval",
          iconType:'svg'
        },
        {
          id: 2,
          name: "Export approval",
          icon: `M22 4C22 3.44772 21.5523 3 21 3H3C2.44772 3 2 3.44772 2 4V20C2 20.5523 2.44772 21 3 21H21C21.5523 21 22 20.5523 22 20V4ZM4 15H7.41604C8.1876 16.7659 9.94968 18 12 18C14.0503 18 15.8124 16.7659 16.584 15H20V19H4V15ZM4 5H20V13H15C15 14.6569 13.6569 16 12 16C10.3431 16 9 14.6569 9 13H4V5ZM16 9H13V6H11V9H8L12 13.5L16 9Z`,
          route: "/layout/export-approval",
          iconType:'svg'
        },
        {
          id: 3,
          name: "VDI Request",
          icon: "pi pi-box",
          route: "/layout/vdi-request",
          iconType:"prime"
        },
        {
          id: 4,
          name: "File Injection",
          icon: "pi pi-file-check",
          route: "/layout/File-Injection",
          iconType:"prime"
        },{
          id:5,
          name:'Data Request',
          icon:"pi pi-clone",
          route:"/layout/Data-Request",
          iconType:"prime"
        }
      ],
    };
  },
  methods: {
    setActiveTab(tabId) {
      this.activeTab = tabId;
    },
  },
};
</script>
