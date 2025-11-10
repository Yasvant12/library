<template>
  <Toast/>
  <div class="min-h-screen flex items-center justify-center bg-gray-100">
    <div class="w-full max-w-6xl flex shadow-lg rounded-lg bg-white overflow-hidden min-h-[600px]">
      <div class="w-[55%] bg-blue-500 p-5 flex items-center justify-center">
        <Vue3Lottie :animationData="LoginLottie" :height="300" :width="300" />
      </div>
      <div class="w-[45%] p-8">
        <div class="text-center mb-10 mt-5">
          <h3 class="text-xl font-semibold text-center">
            QPHI - FinConnect AirLock Solution
          </h3>
        </div>
        <form @submit.prevent="handleSubmit" class="mt-8">
          <div class="mb-4">
            <label class="block text-gray-700 text-sm font-bold mb-2" for="username">
              Username
            </label>
            <input
              v-model="formData.username"
              class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 leading-tight focus:outline-none focus:shadow-outline"
              id="username"
              type="text"
              placeholder="Username"
            />
            <div v-if="v$.formData.username.$invalid && v$.formData.username.$dirty" class="text-red text-sm">
              {{ v$.formData.username.$errors[0]?.$message }}
            </div>
          </div>
          <div class="mb-6">
            <label class="block text-gray-700 text-sm font-bold mb-2" for="password">
              Password
            </label>
            <input
              v-model="formData.password"
              class="shadow appearance-none border rounded w-full py-2 px-3 text-gray-700 mb-3 leading-tight focus:outline-none focus:shadow-outline"
              id="password"
              type="password"
              placeholder="******************"
            />
            <div v-if="v$.formData.password.$invalid && v$.formData.password.$dirty" class="text-red text-sm">
              {{ v$.formData.password.$errors[0]?.$message }}
            </div>
          </div>
          <div class="flex items-center justify-between mb-4">
            <label class="flex items-center">
              <input v-model="formData.acceptedTerms" type="checkbox" class="form-checkbox" />
              <span class="ml-2 text-gray-700 text-sm">
                I Accept The terms and conditions
              </span>
            </label>
          </div>
          <div v-if="v$.formData.acceptedTerms.$invalid && v$.formData.acceptedTerms.$dirty" class="text-red text-sm mb-4">
            {{ v$.formData.acceptedTerms.$errors[0]?.$message }}
          </div>
          
          <div v-if="!loaderLoading">
            <button
              class="w-full bg-blue-500 hover:bg-blue-700 text-white text-xl py-2 px-6 rounded focus:outline-none focus:shadow-outline"
              type="submit"
            >
              Sign In
            </button>
          </div>
          <div v-else>
            <Vue3Lottie :animationData="LoginLoader" :height="100" :width="100" />
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script>
import { Vue3Lottie } from "vue3-lottie";
import LoginLottie from "../assets/lotties/login.json";
import LoginLoader from "../assets/lotties/loader.json";
import axios from "axios";
import { helpers, required } from "@vuelidate/validators";
import useVuelidate from "@vuelidate/core";
import { useFileStore } from "../stores/fileManagement";
export default {
  name: "App",
  data() {
    return {
      formData: {
        username: "",
        password: "",
        acceptedTerms: false,
      },
     
      loaderLoading: false,
    };
  },
  components: { Vue3Lottie },
  methods: {
    async handleSubmit() {
      this.v$.$touch();
      if (!this.v$.$invalid) {
        this.loaderLoading = true;
        const fileStore=useFileStore();
        try {
          const requestData = {
            email: this.formData.username,
            password: this.formData.password,
          };
          localStorage.setItem("userName",this.formData.username);
          const response = await axios.post("/api/v1/auth/login", requestData);
          localStorage.setItem("token", response?.data?.token);
          console.log("API Response:", response.data);
          this.loaderLoading = false;
          this.$router.push("/layout/FormLinks");
        } catch (error) {
          console.error("Error during API request:", error);
          this.$toast.add({
              severity: "warn",
              summary: "Something went wrong",
              detail: "error message",
              life: 5000,
            });
          this.loaderLoading = false;
        }
      } 
    },
  },
  validations() {
    return {
      form: {
        firstName: {
          required: helpers.withMessage("First name is required", required),
        },
        lastName: {
          required: helpers.withMessage("Last name is required", required),
        },
        beneficiaryName: {
          required: helpers.withMessage("Beneficiary name is required", required),
        },
        beneficiaryNickname: {
          required: helpers.withMessage("Beneficiary nickname is required", required),
        },
        // Address fields are optional, so we don't add any validation for them
        address1: {},
        address2: {},
        accountNumber: {
          required: helpers.withMessage("Account number is required", required),
        },
        currency: {
          required: helpers.withMessage("Currency is required", required),
        },
        // Custom validation to check that Beneficiary Name and Nickname are not the same
        beneficiaryNameAndNickname: {
          $async: helpers.withMessage(
            "Beneficiary Name and Nickname cannot be the same",
            (value) => value !== this.form.beneficiaryNickname
          ),
        },
      },
    };
  },
  setup() {
    return { v$: useVuelidate() };
  },
  computed: {
    LoginLottie() {
      return LoginLottie;
    },
    LoginLoader() {
      return LoginLoader;
    },
  },
};
</script>
