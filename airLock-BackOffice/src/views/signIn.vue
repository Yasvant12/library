<template>
  <Toast/>
  <div class="h-screen w-screen flex">
    <div class="w-2/3 flex items-center justify-center bg-blue-50">
      <img
        src="https://modernize-vuejs.adminmart.com/assets/login-bg-XDR-nqA4.svg"
        alt="Illustration"
        class="max-w-full h-auto"
      />
    </div>
    <div class="w-1/3 flex shadow-sm items-center justify-center bg-white">
      <div class="max-w-md w-full p-8">
        <div class="text-center mb-6">
          <h2 class="text-xl font-bold text-gray-800">
            QPHI - FinConnect AirLock Solution
          </h2>
          <p class="text-sm text-gray-500">Your Admin Dashboard</p>
        </div>
        <form @submit.prevent="handleSubmit">
          <div class="mb-4">
            <label
              for="username"
              class="block text-sm font-medium text-gray-700"
              >Username</label
            >
            <input
              v-model="formData.username"
              type="text"
              id="username"
              placeholder="info@wrappixel.com"
              class="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-lg shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm"
            />
            <div
              v-if="
                v$.formData.username.$invalid && v$.formData.username.$dirty
              "
              class="text-red-500 text-sm"
            >
              {{ v$.formData.username.$errors[0]?.$message }}
            </div>
          </div>

          <div class="mb-4">
            <label
              for="password"
              class="block text-sm font-medium text-gray-700"
              >Password</label
            >
            <input
              v-model="formData.password"
              type="password"
              id="password"
              placeholder="********"
              class="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-lg shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm"
            />
            <div
              v-if="
                v$.formData.password.$invalid && v$.formData.password.$dirty
              "
              class="text-red-500 text-sm"
            >
              {{ v$.formData.password.$errors[0]?.$message }}
            </div>
          </div>

           <div class="mb-6 py-4">
            <div class="flex items-center">
              <input
                id="remember-me"
                v-model="formData.acceptedTerms"
                type="checkbox"
                class="h-4 w-4 text-indigo-600 border-gray-300 rounded"
                @blur="v$.formData.acceptedTerms.$touch()"
              />
              <label for="remember-me" class="ml-2 block text-sm text-gray-900">
                I Accept The Terms and Conditions
              </label>
            </div>
            <div v-if="v$.formData.acceptedTerms.$invalid && v$.formData.acceptedTerms.$dirty" class="text-red-500 text-sm mt-2">
              {{ v$.formData.acceptedTerms.$errors[0]?.$message }}
            </div>
          </div>
          <div>
            <button
              v-if="!loaderLoading"
              type="submit"
              class="w-full bg-[#5d87ff] text-white py-2 px-4 rounded-lg hover:bg-[#5d87ff] focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:ring-offset-2"
            >
              Sign In
            </button>
            <Vue3Lottie
              v-else
              :animationData="LoginLoader"
              :height="150"
              :width="300"
            />
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script>
import axios from "axios";
import { Vue3Lottie } from "vue3-lottie";
import LoginLoader from "../assets/looties/loading.json";
import { helpers, required } from "@vuelidate/validators";
import useVuelidate from "@vuelidate/core";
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
        try {
          const requestData = {
            email: this.formData.username,
            password: this.formData.password,
          };
          const response = await axios.post("/api/v1/auth/login", requestData);
          localStorage.setItem("token", response?.data?.token);
          console.log("API Response:", response.data);
          this.loaderLoading = false;
          this.$router.push("/layout/import-approval");
        } catch (error) {
          this.$toast.add({
            severity: "warn",
            summary: "Error",
            detail: "Login Failed, try again",
            life: 3000,
          });
          console.error("Error during API request:", error);
          this.loaderLoading = false;
        }
      }
    },
  },

  computed: {
    LoginLoader() {
      return LoginLoader;
    },
  },
  setup() {
    return { v$: useVuelidate() };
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
        acceptedTerms: {
          checked: helpers.withMessage(
            "Please accept terms and conditions",
            (value) => value === true
          ),
        },
      },
    };
  },
};
</script>
