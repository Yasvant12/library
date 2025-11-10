<template>
    <div
    @dragover.prevent
    @drop.prevent="handleDrop"
    @click="triggerFileInput"
    class="border-dashed border-2 border-sky-300 p-5 text-center cursor-pointer bg-slate-50"
  >
    <input
      ref="fileInput"
      type="file"
      accept=".csv, .xlsx"
      @change="handleFileChange"
      class="hidden"
    />
    <div v-if="!selectedFile">
      <p class="text-gray-800 text-lg mt-2">
        Drop files here, <span class="text-sky-500">or browse to attach files</span>
      </p>
    </div>
    <div v-else class="text-sky-500 text-lg mt-2">{{this.selectedFile.name}}</div>
  </div>
  </template>
  
  <script>
  export default {
    name:'fileUpload',
    data() {
      return {
        selectedFile: null
      };
    },
    emits:["file-selected"],
    props:{
      fileName:{
        type:String
      }
    },
    created () {
      this.selectedFile=this.fileName
    },
    methods: {
      handleDrop(event) {
        event.preventDefault();
        const file = event.dataTransfer.files[0];
        if (file) {
          this.selectedFile = file;
          this.$emit('file-selected', file);
          console.log(file);
        }
      },
      handleFileChange(event) {
        const file = event.target.files[0];
        if (file) {
          this.selectedFile = file;
          this.$emit('file-selected', file);
          console.log(file);
        }
      },
      triggerFileInput() {
        this.$refs.fileInput.click();
      }
    }
  };
  </script>
  
  <style scoped>
  /* Scoped styles if needed */
  </style>
  