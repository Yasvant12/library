<template>
  <div class="flex flex-col bg-white space-y-6 h-full bg-gray-100 p-6 rounded-lg shadow-md">
    <a
      v-for="(link, index) in links"
      :key="index"
      @click="handleChangeLink(link.path)"
      class="flex items-center text-red text-lg cursor-pointer no-underline hover:underline"
    >
      <i class="pi pi-window-maximize mr-2 text-red"></i>
      {{ link.label }}
    </a>
  </div>
</template>

<script>
export default {
  name: "FormLinks",
  data() {
    return {
      links: [
        { label: "Import into Phenotypic or/and Genetic Data", path: "/layout/importForm" },
        { label: "Import into Software and Scripts", path: "/layout/importForm" },
        { label: "Import into Other Files", path: "/layout/importForm" },
      ],
    };
  },
  methods: {
    handleChangeLink(path) {
      this.$router.push(path);
    },
  },
};
</script>

<style scoped>
.flex {
  background: #f8fafc;
}
</style>
