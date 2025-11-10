<template>
    <div class="bg-white shadow-sm p-4 flex flex-col rounded-md">
      <div class="flex items-center justify-center flex-col">
        <p class="text-xl font-semibold text-green-600">
          Your request has been submitted successfully!
        </p>
        <p class="mt-4 text-gray-700">
          Click the button below to see the status of your request.
        </p>
        <button
          @click="showStatus"
          class="mt-6 px-4 py-2 bg-blue-500 text-white font-semibold rounded hover:bg-blue-600"
        >
          Show Status
        </button>
      </div>
    </div>
  </template>
  
  <script>
  export default {
    methods: {
      showStatus() {
        this.$router.push("/layout/vdiList");
      },
    },
  };
  </script>