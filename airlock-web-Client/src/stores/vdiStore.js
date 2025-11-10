import { defineStore } from 'pinia';
import httpClient from '../interceptor/axios-interceptor';

export const useVdiStore = defineStore('vdiStore', {
  state: () => ({
    vdiListData: [],
    loading: false,
    error: null,
  }),
  actions: {
    async fetchVdiListData(payload) {
      this.loading = true;
      this.error = null;
      try {
        const res = await httpClient.post('/api/v1/vdirequest/list', payload);
        this.vdiListData = res.data.data.content;
      } catch (error) {
        this.error = error;
      } finally {
        this.loading = false;
      }
    },
  },
});
