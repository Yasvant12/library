<template>
    <header class="bg-[#30334e] text-white static p-4 flex justify-between items-center">
      <div class="flex space-x-3">
        <button @click="$emit('toggleSidebar')" class="text-white">
          <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor" class="w-6 h-6">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6h16M4 12h16m-7 6h7" />
          </svg>
        </button>
        <h1 class="text-xl font-bold">BackOffice</h1>
      </div>
      <div class="flex space-x-2 items-center cursor-pointer" @click="handleSignOut">
        <i class="pi pi-sign-out text-white"></i><p class="font-semibold">Sign out</p>
      </div>
    </header>
  </template>
  
  <script>
  export default {
    name: 'header',
    methods: {
      handleSignOut() {
           localStorage.clear();
           this.$router.push("/");
      }
    },
  };
  </script>
