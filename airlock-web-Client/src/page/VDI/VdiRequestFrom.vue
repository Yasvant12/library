<template>
  <Toast />
  <form @submit.prevent="handleSubmit">
    <div class="space-y-12 bg-white shadow-sm p-4 flex flex-col rounded-md">
      <div class="px-5">
        <h2 class="text-xl font-semibold text-gray-800 mb-6">
          VDI-Request details
        </h2>
        <Divider />
        <div class="mt-10 grid grid-cols-1 gap-x-6 gap-y-8 sm:grid-cols-6">
          <div class="sm:col-span-3">
            <label
              for="requester-name"
              class="block text-md leading-6 text-gray-700 font-semibold mb-2"
              >Requester Name</label
            >
            <div class="mt-2">
              <InputText
                v-model="formData.requesterName"
                placeholder="Requester Name"
                class="p-inputtext-sm w-full"
              />
              <span v-if="v$.formData.requesterName.$invalid && v$.formData.requesterName.$dirty" class="text-red text-sm">{{ v$.formData.requesterName.$errors[0]?.$message }}</span>
            </div>
          </div>
          <div class="sm:col-span-3">
            <label
              for="email"
              class="block text-md leading-6 text-gray-700 font-semibold mb-2"
              >Email</label
            >
            <div class="mt-2">
              <InputText
                v-model="formData.email"
                placeholder="Email"
                class="p-inputtext-sm w-full"
              />
              <span v-if="v$.formData.email.$invalid && v$.formData.email.$dirty" class="text-red text-sm">{{ v$.formData.email.$errors[0]?.$message }}</span>
            </div>
          </div>

          <div class="sm:col-span-3">
            <label
              for="phone-number"
              class="block text-md leading-6 text-gray-700 font-semibold mb-2"
              >Phone number</label
            >
            <div class="mt-2">
              <InputText
                v-model="formData.phoneNumber"
                placeholder="Phone Number"
                class="p-inputtext-sm w-full"
              />
              <span v-if="v$.formData.phoneNumber.$invalid && v$.formData.phoneNumber.$dirty" class="text-red text-sm">{{ v$.formData.phoneNumber.$errors[0]?.$message }}</span>
            </div>
          </div>

          <div class="sm:col-span-3">
            <label
              for="reason-for-request"
              class="block text-md leading-6 text-gray-700 font-semibold mb-2"
              >Reason for Request</label
            >
            <div class="mt-2">
              <InputText
                v-model="formData.reasonForRequest"
                placeholder="Reason for Request"
                class="p-inputtext-sm w-full"
              />
              <span v-if="v$.formData.reasonForRequest.$invalid && v$.formData.reasonForRequest.$dirty" class="text-red text-sm">{{ v$.formData.reasonForRequest.$errors[0]?.$message }}</span>
            </div>
          </div>

          <div class="sm:col-span-3">
            <label
              for="access-duration"
              class="block text-md leading-6 text-gray-700 font-semibold mb-2"
              >Access Duration</label
            >
            <div class="mt-2">
              <Dropdown
                v-model="formData.selectedDuration"
                :options="DurationData"
                optionLabel="name"
                placeholder="Access Duration"
                checkmark
                :highlightOnSelect="false"
                class="w-full md:w-full"
              />
              <span v-if="v$.formData.selectedDuration.$invalid && v$.formData.selectedDuration.$dirty" class="text-red text-sm">{{ v$.formData.selectedDuration.$errors[0]?.$message }}</span>
            </div>
          </div>

          <div class="sm:col-span-3">
            <label
              for="project-details"
              class="block text-md leading-6 text-gray-700 font-semibold mb-2"
              >Project Details</label
            >
            <div class="mt-2">
              <InputText
                v-model="formData.projectDetails"
                placeholder="Project Details"
                class="p-inputtext-sm w-full"
              />
              <span v-if="v$.formData.projectDetails.$invalid && v$.formData.projectDetails.$dirty" class="text-red text-sm">{{ v$.formData.projectDetails.$errors[0]?.$message }}</span>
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
            @click="handleCancel"
          />
          <Button
            label="Submit"
            class="py-2 px-6 w-[7rem]"
            severity="info"
            size="small"
            raised
            :loading="loading"
            type="submit"
          />
        </div>
      </div>
    </div>
  </form>
  <Divider />
</template>

<script>
import { required, email } from "@vuelidate/validators";
import useVuelidate from "@vuelidate/core";
import { helpers } from "@vuelidate/validators";
import httpsClient from "../../interceptor/axios-interceptor"
import httpClient from "../../interceptor/axios-interceptor";
export default {
  data() {
    return {
      loading: false,
      DurationData: [],
      formData: {
        requesterName: "",
        email: "",
        phoneNumber: "",
        reasonForRequest: "",
        projectDetails: "",
        selectedDuration: null,
      },
    };
  },
  setup() {
    return { v$: useVuelidate() };
  },
  validations() {
    return {
      formData: {
        requesterName: {
          required: helpers.withMessage("Requester name is required", required),
        },
        email: {
          required: helpers.withMessage("Email is required", required),
          email: helpers.withMessage("Please enter a valid email address", email),
        },
        phoneNumber: {
          required: helpers.withMessage("Phone number is required", required),
          numeric: helpers.withMessage(
            "Phone number must be numeric",
            (value) => !value || /^\d+$/.test(value)
          ),
          length: helpers.withMessage(
            "Phone number must be 10 digits",
            (value) => !value || value.length === 10
          ),
        },
        reasonForRequest: {
          required: helpers.withMessage("Reason for request is required", required),
        },
        projectDetails: {
          required: helpers.withMessage("Project details are required", required),
        },
        selectedDuration: {
          required: helpers.withMessage("Access duration is required", required),
        },
      },
    };
  },
  methods: {
    async getDurationData() {
      try {
        const response = await httpsClient.get("/api/v1/vdirequest/accessduration");
        if (response.status == 200) {
          this.DurationData = response?.data?.data?.map((item) => ({
            id: item.id,
            name: item.name,
          }));
        }
      } catch (error) {
        console.error(error);
      }
    },
    async handleSubmit() {
      this.v$.$touch(); 
      if (this.v$.$invalid) {
        return;
      }

      let requestPayload = {
        requestedUser: this.formData.requesterName,
        email: this.formData.email,
        phoneNumber: this.formData.phoneNumber,
        reason: this.formData.reasonForRequest,
        projectDetail: this.formData.projectDetails,
        accessDuration: {
          id: this.formData.selectedDuration.id,
        },
      };

      try {
        this.loading = true;
        const response = await httpClient.post("/api/v1/vdirequest", requestPayload);
        if (response.status ==200) {
          this.$toast.add({
            severity: "success",
            summary: "The VDI Request has been created successfully",
            detail: "Success Message",
            life: 3000,
          });

          setTimeout(() => {
            this.$router.push("/layout/confirmation");
          }, 500);
        }
      } catch (error) {
        console.error(error);
      } finally {
        this.loading = false;
      }
    },
    handleCancel() {
      this.formData = {
        requesterName: "",
        email: "",
        phoneNumber: "",
        reasonForRequest: "",
        projectDetails: "",
        selectedDuration: null,
      };
      this.v$.$reset();
    },
  },
  mounted() {
    this.getDurationData();
  },
};
</script>
