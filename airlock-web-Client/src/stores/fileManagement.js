import { defineStore } from 'pinia';

export const useFileStore = defineStore('fileStore', {
  state: () => ({
    selectedFiles: [],
    editSaveData:[],
    userData:{},
  }),
  actions: {
    setFileData(newData) {
      this.selectedFiles =[newData];
    },
    setUserData(newData){
    this.userData=newData
    },
    setEditSaveData(saveData){
        this.editSaveData=[saveData];
    },
    getUserData(){
      return this.userData;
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
