// stores/fileStore.js
import { defineStore } from 'pinia'
import httpClient from '../interceptor/axios-interceptor'

export const useSharedFileStore = defineStore('sharedFileStore', {
  state: () => ({
    importApproveData: [],
    totalEntries: 0,
    status: 200,
    loading: false
  }),
  actions: {
    async fetchImportApprovalData(payload) {
      this.loading = true
      try {
        const response = await httpClient.post('/api/v1/formrequest/submitted', payload)
        if (response) {
          this.importApproveData = response.data.data.content
          this.totalEntries = response.data.data.totalElements
          this.status = response.status
        }
      } catch (error) {
        console.error('API call failed:', error)
        this.status = 500
      } finally {
        this.loading = false
      }
    }
  }
})
