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
          <div class="flex items-center justify-between mb-6">
            <label class="flex items-center">
              <input v-model="acceptedTerms" type="checkbox" class="form-checkbox" />
              <span class="ml-2 text-gray-700 text-sm">
                I Accept The terms and conditions
              </span>
            </label>
          </div>
          <div v-if="v$.acceptedTerms.$invalid && v$.acceptedTerms.$dirty" class="text-red-500 text-sm mb-3">
            Please accept the terms and conditions.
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
import { helpers, required } from "@vuelidate/validators";
import useVuelidate from "@vuelidate/core";
import { endpoints } from "../constants/endpoints";
import httpClient from "../interceptor/axios-interceptor";
export default {
  name: "App",
  data() {
    return {
      formData: {
        username: "",
        password: "",
      },
      acceptedTerms: false,
      loaderLoading: false,
    };
  },
  components: { Vue3Lottie },
  methods: {
    async handleSubmit() {
      this.v$.$touch();
      if (!this.v$.$invalid) {
        this.loaderLoading = true;
        try {
          const requestData = {
            email: this.formData.username,
            password: this.formData.password,
          };
          const response = await httpClient.post(`${endpoints.user.loginUrl}`, requestData);
          localStorage.setItem("token", response?.data?.token);
          console.log("API Response:", response.data);
          this.$router.push("/layout/FormLinks");
        } catch (error) {
          console.error("Error during API request:", error);
          this.$toast.add({
              severity: "warn",
              summary: "Something went wrong",
              detail: "error message",
              life: 5000,
            });
        }finally{
          this.loaderLoading=false;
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
        required: helpers.withMessage("You must accept the terms and conditions", required),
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
