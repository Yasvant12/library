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
  name: 'FormLinks',
  data() {
    return {
      links: [
        { label: 'Export from analysis script and Software', path: '/layout/exportForm' },
        { label: ' Export from contract research organization', path: '/layout/exportForm' },
        { label: 'Export from invoices', path: '/layout/exportForm' },
        { label: 'Export from gene matcher request', path: '/layout/exportForm' },
        { label: 'Data Request Form', path: '/layout/dataRequest' }
      ]
    }
  },
  methods: {
    handleChangeLink(path) {
      this.$router.push(path)
    }
  }
}
</script>
