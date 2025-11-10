<template>
  <Toast />
  <form @submit.prevent="handleSubmit">
    <div class="space-y-12">
      <div class="px-5">
        <div class="mt-5 grid grid-cols-1 gap-x-6 gap-y-7 sm:grid-cols-6">
          <div class="sm:col-span-12">
            <label
              for="first-name"
              class="block text-md leading-6 text-gray-700 font-semibold mb-1"
              >User</label
            >
            <div class="mt-1">
              <Dropdown
                v-model="selectedUser"
                :options="userList"
                optionLabel="name"
                placeholder="Select User"
                checkmark
                :highlightOnSelect="false"
                class="w-full md:w-full"
              />
            </div>
          </div>

          <div class="sm:col-span-12">
            <FileUpload @file-selected="handleFileSelect" />
          </div>

          <div class="sm:col-span-12">
            <label
              for="email"
              class="block text-md leading-6 text-gray-700 font-semibold mb-1"
              >Description</label
            >
            <div class="">
              <InputText
                placeholder="Enter the Description"
                v-model="description"
                class="p-inputtext-sm w-full"
              />
            </div>
          </div>
        </div>
        <div class="mt-6 flex justify-end items-end space-x-4 pb-4">
          <Button
            size="small"
            class="py-2 px-6 w-[7rem]"
            label="Cancel"
            severity="secondary"
            outlined
            @click="$emit('handleCloseModal')"
          />
          <Button
            label="Submit"
            class="py-2 px-6 w-[7rem]"
            severity="success"
            size="small"
            raised
            type="submit"
            :loading="loading"
          />
        </div>
      </div>
    </div>
  </form>
</template>

<script>
import FileUpload from "../../components/common/FileUpload.vue";
import httpsClient from "../../interceptor/axios-interceptor";
import { CONSTANTS } from "../../constant/AppConstants";
export default {
  data() {
    return {
      selectedUser: null,
      userList: [],
      selectedFile: null,
      description:null,
      loading:false
    };
  },
  props: {},
  emits:["handleCloseModal"],
  components: { FileUpload },
  methods: {
    async getUserList() {
      const response = await httpsClient.get("/api/v1/user/users");
      this.userList = response?.data?.map((item, index) => ({
        id: index + 1,
        name: item.displayName,
        uuid: item.uid,
      }));
    },
    handleFileSelect(file) {
      this.selectedFile = file;
    },
    async handleSubmit() {
      if(this.selectedUser !== null && this.selectedFile !==null && this.description !== null ){
        const formData = new FormData();
        formData.append("file", this.selectedFile);
        formData.append("uploadType", 1);

        try {
            this.loading=true;
            const response = await httpsClient.post(
            "/api/v1/upload/file",
            formData
          );
          this.fileResponse = response?.data;

          if (response) {
            const requestPayload = {
              file: {
                id: this.fileResponse?.data?.id,
              },
              description: this.description,
              accessUser:this.selectedUser?.uuid,
              formType: {
                id: 3,
              },
            };
            try {
                   const res=await httpsClient.post("/api/v1/formrequest/move",requestPayload);
                   if(res.status=CONSTANTS.httpStatusCode.SUCCESS){
                    this.loading=false;
                    console.log("sucessfully created",res)
                    this.$emit("handleCloseModal",res.status)
                   }
            } catch (error) {
                this.loading=false;
                console.log(error);
                this.$toast.add({
              severity: "error",
              summary: "Something went wrong",
              detail: "error message",
              life: 5000,
            });
            };
        }
        } catch (error) {
            console.log(error);
            this.loading=false;
            this.$toast.add({
              severity: "error",
              summary: "Something went wrong",
              detail: "error message",
              life: 5000,
            });
        };
      }
      else{
        this.$toast.add({
              severity: "error",
              summary: "All Fields are required",
              detail: "error message",
              life: 5000,
            });
      }
    },
  },
  mounted() {
    this.getUserList();
  },
};
</script>
