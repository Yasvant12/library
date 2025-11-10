<template>
  <Toast />
  <div
    class="rounded-sm p-6 border border-stroke bg-white shadow-default dark:border-strokedark dark:bg-boxdark"
  >
    <h2 class="text-xl font-semibold text-gray-800 mb-6">
      Transfer to Production - Software and scripts
    </h2>
    <hr />
    <form @submit.prevent="handleSubmit">
      <div class="mb-4 mt-4 flex items-center">
        <label class="w-1/3 font-semibold text-gray-700">
          User Group<span class="text-red">*</span>
        </label>
        <div class="w-2/3">
          <Dropdown
            v-model="selectedGroup"
            :options="userGroups"
            optionLabel="name"
            placeholder="Select a user group"
            class="w-full md:w-full text-graydark"
          />
        </div>
      </div>

      <div class="mb-4 flex items-center">
        <label class="w-1/3 font-semibold text-gray-700 mb-2">
          Files<span class="text-red">*</span>
        </label>
        <div class="w-2/3">
          <FileUpload
          :fileName="selectedFileName"
            @file-selected="handleFileSelected"
          />
        </div>
      </div>

      <div class="mb-4 flex items-center">
        <label class="w-1/3 font-semibold text-gray-700 mb-2">
          Description of the File Content <span class="text-red">*</span>
        </label>
        <div class="w-2/3">
          <textarea
            class="w-full p-2 border border-gray-300 rounded-md"
            rows="2"
            v-model="description"
            placeholder="Please describe the software in the files(s) proposed for import"
          ></textarea>
        </div>
      </div>

      <div class="mb-4 flex items-center">
        <label class="w-1/3 text-gray-700 font-semibold mb-2">
          Transfer Request Justification<span class="text-red">*</span>
        </label>
        <div class="w-2/3">
          <textarea
            class="w-full p-2 border border-gray-300 rounded-md"
            rows="4"
            v-model="justification"
            placeholder="Please Explain why you need to bring this software into RE, and what you plan to do with it in the RE"
          ></textarea>
        </div>
      </div>

      <div class="mb-4 flex items-center">
        <label class="w-1/3 text-gray-700 font-semibold mb-2">
          Software/Script Language (if multiple select most common)
          <span class="text-red">*</span>
        </label>
        <div class="w-2/3">
          <Dropdown
            v-model="selectedLanguage"
            :options="languages"
            optionLabel="name"
            placeholder="Select a Script Language"
            class="w-full md:14rem text-graydark"
          />
        </div>
      </div>

      <div class="mb-4 flex items-center">
        <label class="w-1/3 text-gray-700 font-semibold mb-2">
          Software License
        </label>
        <div class="w-2/3">
          <input
            type="text"
            v-model="softwareLicense"
            class="w-full p-2 border border-gray-300 rounded-md"
            placeholder="Please Explain any licensing issue relating to this software here"
          />
        </div>
      </div>

      <div class="mb-4 flex items-center">
        <label class="w-1/3 text-gray-700 font-semibold mb-2">
          Software Website
        </label>
        <div class="w-2/3">
          <input
            type="text"
            v-model="softwareWebsite"
            class="w-full p-2 border border-gray-300 rounded-md"
            placeholder="If the software you are proposing for import is publicly available,please Enter the website url here"
          />
        </div>
      </div>

      <div class="mb-4 flex items-center">
        <label class="w-1/3 text-gray-700 font-semibold mb-2">
          Additional Information<span class="text-gray-500">(Optional)</span>
        </label>
        <div class="w-2/3">
          <textarea
            v-model="additionalInformation"
            class="w-full p-2 border border-gray-300 rounded-md"
            rows="4"
          ></textarea>
        </div>
      </div>

      <div class="mb-4">
        <p class="text-gray-700 mb-2 font-semibold">
          By ticking the box below, I agree with the following:
        </p>
        <p class="text-gray-700 mb-2 font-semibold text-justify">
          I agree that everything transferred has consent compatible with this
          request, that i have permission to use it and thatI agree it may not
          be used for purpose of identifying participants
        </p>
      </div>
      <div class="flex items-center">
        <label class="inline-flex items-center text-gray-700 font-medium">
          <input
            type="checkbox"
            v-model="isConfirmed"
            class="form-checkbox h-5 w-5 text-indigo-600"
          />
          <span class="ml-2 font-semibold"
            >Confirm acceptance of the transfer agreement<span
              class="text-red-500"
              >*</span
            ></span
          >
        </label>
      </div>

      <div class="mt-6 flex justify-end items-end space-x-4">
        <Button
          @click="handleBack"
          size="small"
          class="py-2 px-6 w-[7rem]"
          label="Cancel"
          severity="secondary"
          outlined
        />
        <Button
          size="small"
          @click="handleSave"
          class="py-2 px-6 w-[7rem]"
          label="Save"
          severity="success"
          :loading="saveLoader"
        />
        <Button
          label="Submit"
          class="py-2 px-6 w-[7rem]"
          severity="info"
          size="small"
          raised
          :loading="loader"
          type="submit"
        />
      </div>
    </form>
    <Divider />
  </div>
</template>
<script>
import FileUpload from "../components/common/FileUpload.vue";
import DefaultLayout from "../layouts/DefaultLayout.vue";
import httpClient from "../interceptor/axios-interceptor";
import { helpers, required } from "@vuelidate/validators";
import useVuelidate from "@vuelidate/core";
import { useFileStore } from "../stores/fileManagement";
export default {
  name: "RNform",
  data() {
    return {
      selectedFile: null,
      selectedFileName: null,
      selectedGroup: null,
      selectedLanguage: null,
      isConfirmed: false,
      saveLoader: false,
      userGroups: [],
      loader: false,
      languages: [
        { id: 1, name: "JavaScript" },
        { id: 2, name: "Python" },
        { id: 3, name: "Java" },
        { id: 4, name: "C#" },
        { id: 5, name: "Ruby" },
        { id: 6, name: "PHP" },
        { id: 7, name: "TypeScript" },
        { id: 8, name: "Go" },
        { id: 9, name: "Rust" },
        { id: 10, name: "Swift" },
      ],
      description: "",
      justification: "",
      softwareLicense: "",
      softwareWebsite: "",
      additionalInformation: "",
      fileResponse: null,
      selectedformField: null,
      editFileId: null,
      editFormRequestId:null,
    };
  },
  components: { FileUpload, DefaultLayout },
  setup() {
    return { v$: useVuelidate() };
  },
  methods: {
    handleBack() {
      const fileStore = useFileStore();
      fileStore.clearEditSaveData();
      this.editFileId=null;
      this.$router.back();
    },
    async handleFileSelected(file) {
      this.selectedFile = file;
      this.editFileId = null;
    },
    async getUserGroup() {
      const response = await httpClient.get("/api/v1/user/groups");
      this.userGroups = response.data.map((group, index) => ({
        id: index + 1,
        name: group.name,
      }));
    },
    async handleSave() {
      if (!this.description || !this.justification || !this.isConfirmed) {
        alert("Please fill in all required fields.");
        return;
      }
      this.saveLoader = true;
      const formData = new FormData();
      formData.append("file", this.selectedFile);
      formData.append("uploadType", 1);
      try {
        const response = await httpClient.post("/api/v1/upload/file", formData);
        this.fileResponse = response?.data;
        console.log("File uploaded successfully:", response);
        if (response) {
          const requestPayload = {
            userGroup: this.selectedGroup?.name,
            file: {
              id: this.fileResponse?.data?.id,
            },
            description: this.description,
            justifications: this.justification,
            additionalInformation: this.additionalInformation,
            properties: {
              scriptLanguage: this.selectedLanguage?.name,
              softwareLicense: this.softwareLicense,
              softwareWebsite: this.softwareWebsite,
            },
            formType: {
              id: 1,
            },
          };
          try {
            let responseData = await httpClient.post(
              "/api/v1/formrequest/save",
              requestPayload
            );
            if (responseData.status == 200) {
              this.saveLoader = false;
              this.$toast.add({
                severity: "success",
                summary: "Form has been saved sucessfully",
                detail: "Success Message",
                life: 3000,
              });
              setTimeout(() => {
                this.$router.push("/layout/savedForm");
              }, 500);
            }
          } catch (error) {
            console.log(error);
            this.$toast.add({
              severity: "error",
              summary: "Something went wrong",
              detail: "error message",
              life: 5000,
            });
            this.saveLoader = false;
          }
        }
      } catch (error) {
        this.$toast.add({
          severity: "error",
          summary: "Something went wrong",
          detail: "error message",
          life: 3000,
        });
        this.loader = false;
      }
    },
    async handleSubmit() {
      if (!this.editFormRequestId) {
        if (!this.description || !this.justification || !this.isConfirmed) {
          alert("Please fill in all required fields.");
          return;
        }
        this.loader = true;
        const formData = new FormData();
        formData.append("file", this.selectedFile);
        formData.append("uploadType", 1);
        try {
          const response = await httpClient.post(
            "/api/v1/upload/file",
            formData
          );
          this.fileResponse = response?.data;
          console.log("File uploaded successfully:", response);
          if (response) {
            const requestPayload = {
              userGroup: this.selectedGroup?.name,
              file: {
                id: this.fileResponse?.data?.id,
              },
              description: this.description,
              justifications: this.justification,
              additionalInformation: this.additionalInformation,
              properties: {
                scriptLanguage: this.selectedLanguage?.name,
                softwareLicense: this.softwareLicense,
                softwareWebsite: this.softwareWebsite,
              },
              formType: {
                id: 1,
              },
            };
            try {
              let responseData = await httpClient.post("/api/v1/formrequest",requestPayload);
              if (responseData.status == 200) {
                this.loader = false;
                this.$toast.add({
                  severity: "success",
                  summary: "Form has been submitted sucessfully",
                  detail: "Success Message",
                  life: 3000,
                });
                setTimeout(() => {
                  this.$router.push("/layout/submittedForm");
                }, 500);
              }
            } catch (error) {
              console.log(error);
              this.$toast.add({
                severity: "error",
                summary: "Something went wrong",
                detail: "error message",
                life: 5000,
              });
              this.loader = false;
            }
          }
        } catch (error) {
          this.$toast.add({
            severity: "error",
            summary: "Something went wrong",
            detail: "error message",
            life: 3000,
          });
          this.loader = false;
        }
      } else {
        this.loader=true;
      //  if file is edit 

      if(this.selectedFile){
        const formData = new FormData();
        formData.append("file", this.selectedFile);
        formData.append("uploadType", 1);
        try {
          const response = await httpClient.post(
            "/api/v1/upload/file",
            formData
          );
          this.fileResponse = response?.data;
          console.log("File uploaded successfully:", response);
        }catch{
          console.log("something wrong")
        }
      }

        const requestPayload = {
          userGroup: this.selectedGroup?.name,
          id:this.editFormRequestId,
          file: {
            id: this.editFileId ? this.editFileId :this.fileResponse?.data?.id,
          },
          description: this.description,
          justifications: this.justification,
          additionalInformation: this.additionalInformation,
          properties: {
            scriptLanguage: this.selectedLanguage?.name,
            softwareLicense: this.softwareLicense,
            softwareWebsite: this.softwareWebsite,
          },
          formType: {
            id: 1,
          },
        };
        try {
          let responseData = await httpClient.post(
            "/api/v1/formrequest",
            requestPayload
          );
          if (responseData.status == 200) {
            this.loader = false;
            this.$toast.add({
              severity: "success",
              summary: "Form has been submitted sucessfully",
              detail: "Success Message",
              life: 3000,
            });
            setTimeout(() => {
              this.$router.push("/layout/submittedForm");
            }, 500);
          }
        } catch (error) {
          console.log(error);
          this.$toast.add({
            severity: "error",
            summary: "Something went wrong",
            detail: "error message",
            life: 5000,
          });
          this.loader = false;
        }
      }
    },
  },
  validations() {
    return {
      formData: {
        username: {
          required: helpers.withMessage("Username is required", required),
        },
        password: {
          required: helpers.withMessage("Password is required", required),
        },
      },
      acceptedTerms: {
        required: helpers.withMessage(
          "You must accept the terms and conditions",
          required
        ),
      },
    };
  },
  setup() {
    return { v$: useVuelidate() };
  },
  mounted() {
    this.getUserGroup();
    const fileStore = useFileStore();
    this.selectedformField = fileStore.getEditSaveData()[0];
    console.log("object=======>", this.selectedformField);
    if (this.selectedformField) {
      (this.description = this.selectedformField.description),
        (this.justification = this.selectedformField.justifications),
        (this.softwareLicense =
          this.selectedformField?.properties?.softwareLicense),
        (this.softwareWebsite =
          this.selectedformField?.properties?.softwareWebsite),
        (this.additionalInformation =
          this.selectedformField?.additionalInformation);
      let language = this.selectedformField?.properties?.scriptLanguage;
      this.selectedLanguage = this.languages.find(
        (item) => item.name == language
      );
      this.editFormRequestId=this.selectedformField?.id;
      (this.selectedFileName = this.selectedformField?.file.name),
        (this.editFileId = this.selectedformField?.file.id);
      let group = this.selectedformField.userGroup;
      if (group === "approver") {
        this.selectedGroup = { id: 1, name: "approver" };
      } else if (group === "user") {
        this.selectedGroup = { id: 2, name: "user" };
      } else {
        this.selectedGroup = null;
      }
    }
  },
};
</script>
