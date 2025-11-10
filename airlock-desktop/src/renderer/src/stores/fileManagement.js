import { defineStore } from 'pinia';

export const useFileStore = defineStore('fileStore', {
  state: () => ({
    selectedFiles: [],
    editSaveData:[]
  }),
  actions: {
    setFileData(newData) {
      this.selectedFiles =[newData];
    },
    setEditSaveData(saveData){
      this.editSaveData=[saveData];
  },
    getFileData() {
      return this.selectedFiles;
    },
    getEditSaveData(){
      return this.editSaveData;
    },
    clearFileData() {
      this.selectedFiles = [];
    },
    clearEditSaveData(){
      this.editSaveData=[];
    }
  },
});
