import { defineStore } from "pinia";
import httpClient from "../interceptor/axios-interceptor";

export const useSubmittedDataStore = defineStore("submittedData", {
  state: () => ({
    submittedData: [],
    loading: false,
    status: 200,
  }),
  actions: {
    async fetchSubmittedData(filterREquest) {
      this.loading = true;
      try {
        let response = await httpClient.post(
          "/api/v1/formrequest/submitted",
          filterREquest.filter
        );
        if (response) {
          this.submittedData = response
        }
      } catch (error) {
        console.error("API call failed:", error);
        this.status = 500;
      } finally {
        this.loading = false;
      }
    },
  },
});
