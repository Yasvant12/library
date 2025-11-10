<!-- eslint-disable prettier/prettier -->
<template>
  <Toast />
  <div class="max-w-full p-6 bg-white shadow-lg rounded-md">
    <h2 class="text-xl font-semibold text-gray-800 mb-6">
      Export From Research Environment - Findings
    </h2>
    <hr />
    <form @submit.prevent="handleSubmit">
      <!-- User Group -->
      <div class="mb-4 mt-4 flex items-center">
        <label class="w-1/3 font-semibold text-gray-700">
          User Group<span class="text-red-500">*</span>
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

      <!-- Files -->
      <div class="mb-4 flex items-center">
        <label class="w-1/3 font-semibold text-gray-700 mb-2">
          Files<span class="text-red-500">*</span>
        </label>
        <div class="w-2/3">
          <FileUpload :fileName="selectedFileName" @file-selected="handleFileSelected" />
        </div>
      </div>
      <!-- File Content Description -->
      <div class="mb-4 flex items-center">
        <label class="w-1/3 font-semibold text-gray-700 mb-2">
          Description of the File Content <span class="text-red-500">*</span>
        </label>
        <div class="w-2/3">
          <textarea
            class="w-full p-2 border border-gray-300 rounded-md"
            rows="2"
            v-model="description"
            placeholder="Describe the data in the file(s) prposed for transfer. Be sure to fully explain any ambiguous or unclear columns or data."
          ></textarea>
        </div>
      </div>

      <!-- Research Registry ID -->
      <div class="mb-4 flex items-center">
        <label class="w-1/3 text-gray-700 font-semibold mb-2">
          Research Registry ID<span class="text-red-500">*</span>
        </label>
        <div class="w-2/3">
          <input
            type="text"
            v-model="registryId"
            class="w-full p-2 border border-gray-300 rounded-md"
            placeholder="Eg. RR150"
          />
        </div>
      </div>

      <!-- Transfer Request Justification -->
      <div class="mb-4 flex items-center">
        <label class="w-1/3 text-gray-700 font-semibold mb-2">
          Transfer Request Justification<span class="text-red-500">*</span>
        </label>
        <div class="w-2/3">
          <textarea
            class="w-full p-2 border border-gray-300 rounded-md"
            rows="4"
            v-model="justification"
          ></textarea>
        </div>
      </div>
      <!-- Additional Information -->
      <div class="mb-4 flex items-center">
        <label class="w-1/3 text-gray-700 font-semibold mb-2">
          Additional Information<span class="text-gray-500">(Optional)</span>
        </label>
        <div class="w-2/3">
          <textarea
            class="w-full p-2 border border-gray-300 rounded-md"
            rows="4"
            v-model="additionalInformation"
          ></textarea>
        </div>
      </div>

      <!-- Transfer Agreement -->
      <div class="mb-4">
        <p class="text-gray-700 mb-2 font-semibold">
          By ticking the box below, I agree with the following:
        </p>
        <p class="text-gray-700 mb-2 font-semibold text-justify">
          I have ensured that the files contain no participant or sample IDs, that all ages or years
          shown are in ranges rather than specific values, that I have masked all phenotype counts
          lower than 5, and that the files contain only the minimum data needed to accomplish my
          goals, with no extraneous information included.
        </p>
        <p class="text-gray-700 font-semibold">
          I understand and agree that the files may not be used for the purpose of identifying
          participants.
        </p>
      </div>
      <div class="flex items-center">
        <label class="inline-flex items-center text-gray-700 font-medium">
          <input
            type="checkbox"
            class="form-checkbox h-5 w-5 text-indigo-600"
            v-model="isConfirmed"
          />
          <span class="ml-2 font-semibold"
            >Confirm acceptance of the transfer agreement<span class="text-red-500">*</span></span
          >
        </label>
      </div>

      <!-- Submit Button -->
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
import FileUpload from '../components/common/FileUpload.vue'
import DefaultLayout from '../layouts/DefaultLayout.vue'
import httpClient from '../interceptor/axios-interceptor'
import { useFileStore } from '../stores/fileManagement'
export default {
  name: 'exportForm',
  data() {
    return {
      selectedFile: null,
      saveLoader: false,
      selectedGroup: null,
      selectedLanguage: null,
      isConfirmed: false,
      userGroups: [],
      description: '',
      justification: '',
      additionalInformation: '',
      fileResponse: null,
      registryId: null,
      loader: false,
      editFormRequestId: null,
      editFileId: null,
      selectedFileName: null
    }
  },
  components: { FileUpload, DefaultLayout },
  mounted() {
    this.getUserGroup()
    const fileStore = useFileStore()
    this.selectedformField = fileStore.getEditSaveData()[0]
    console.log(this.selectedformField, 'filedata')
    if (this.selectedformField) {
      ;(this.description = this.selectedformField.description),
        (this.justification = this.selectedformField.justifications),
        (this.additionalInformation = this.selectedformField?.additionalInformation)
      ;(this.registryId = this.selectedformField?.properties?.registryId),
        (this.selectedFileName = this.selectedformField?.file.name),
        (this.editFileId = this.selectedformField.file.id),
        (this.editFormRequestId = this.selectedformField.id)
      let group = this.selectedformField.userGroup
      console.log('selected language', this.selectedformField?.file.name)
      if (group === 'approver') {
        this.selectedGroup = { id: 1, name: 'approver' }
      } else if (group === 'user') {
        this.selectedGroup = { id: 2, name: 'user' }
      } else {
        this.selectedGroup = null
      }
    }
  },
  methods: {
    handleBack() {
      const fileStore = useFileStore()
      fileStore.clearEditSaveData()
      this.$router.back()
    },
    async handleFileSelected(file) {
      this.selectedFile = file
    },
    async getUserGroup() {
      const response = await httpClient.get('/api/v1/user/groups')
      this.userGroups = response.data.map((group, index) => ({
        id: index + 1,
        name: group.name
      }))
    },
    async handleSave() {
      if (!this.description || !this.justification || !this.isConfirmed) {
        alert('Please fill in all required fields.')
        return
      }
      this.saveLoader = true
      const formData = new FormData()
      formData.append('file', this.selectedFile)
      formData.append('uploadType', 1)
      try {
        const response = await httpClient.post('/api/v1/upload/file', formData)
        this.fileResponse = response?.data
        console.log('File uploaded successfully:', response)
        if (response) {
          const requestPayload = {
            userGroup: this.selectedGroup?.name,
            file: {
              id: this.fileResponse?.data?.id
            },
            description: this.description,
            justifications: this.justification,
            additionalInformation: this.additionalInformation,
            properties: {
              registryId: this.registryId
            },
            formType: {
              id: 2
            }
          }
          try {
            let responseData = await httpClient.post('/api/v1/formrequest/save', requestPayload)
            if (responseData.status == 200) {
              this.$toast.add({
                severity: 'success',
                summary: 'Form has been saved sucessfully',
                detail: 'Success Message',
                life: 3000
              })
              setTimeout(() => {
                this.$router.push('/layout/savedForm')
              }, 500)
            }
          } catch (error) {
            console.log(error)
            this.$toast.add({
              severity: 'error',
              summary: 'Something went wrong',
              detail: 'error message',
              life: 5000
            })
          } finally {
            this.saveLoader = false
          }
        }
      } catch (error) {
        this.$toast.add({
          severity: 'error',
          summary: 'Something went wrong',
          detail: 'error message',
          life: 3000
        })
        this.loader = false
      }
    },
    async handleSubmit() {
      if (!this.editFormRequestId) {
        if (!this.description || !this.justification || !this.isConfirmed) {
          alert('Please fill in all required fields.')
          return
        }
        this.loader = true
        const formData = new FormData()
        formData.append('file', this.selectedFile)
        formData.append('uploadType', 1)
        try {
          const response = await httpClient.post('/api/v1/upload/file', formData)
          this.fileResponse = response?.data
          console.log('File uploaded successfully:', response)
          if (response) {
            const requestPayload = {
              userGroup: this.selectedGroup?.name,
              file: {
                id: this.fileResponse?.data?.id
              },
              description: this.description,
              justifications: this.justification,
              additionalInformation: this.additionalInformation,
              properties: {
                registryId: this.registryId
              },
              formType: {
                id: 2
              }
            }
            try {
              let responseData = await httpClient.post('/api/v1/formrequest', requestPayload)
              if (responseData.status == 200) {
                this.loader = false
                this.$toast.add({
                  severity: 'success',
                  summary: 'Form has been submitted sucessfully',
                  detail: 'Success Message',
                  life: 3000
                })
                setTimeout(() => {
                  this.$router.push('/layout/submmitedForm')
                }, 500)
              }
            } catch (error) {
              console.log(error)
            }
          }
        } catch (error) {
          console.error('Error uploading file:', error)
        }
      } else {
        this.loader = true
        //  if file is edit

        if (this.selectedFile) {
          const formData = new FormData()
          formData.append('file', this.selectedFile)
          formData.append('uploadType', 1)
          try {
            const response = await httpClient.post('/api/v1/upload/file', formData)
            this.fileResponse = response?.data
            console.log('File uploaded successfully:', response)
          } catch {
            console.log('something wrong')
          }
        }

        const requestPayload = {
          userGroup: this.selectedGroup?.name,
          id: this.editFormRequestId,
          file: {
            id: this.editFileId ? this.editFileId : this.fileResponse?.data?.id
          },
          description: this.description,
          justifications: this.justification,
          additionalInformation: this.additionalInformation,
          properties: {
            registryId: this.registryId
          },
          formType: {
            id: 2
          }
        }
        try {
          let responseData = await httpClient.post('/api/v1/formrequest', requestPayload)
          if (responseData.status == 200) {
            this.loader = false
            this.$toast.add({
              severity: 'success',
              summary: 'Form has been submitted sucessfully',
              detail: 'Success Message',
              life: 3000
            })
            setTimeout(() => {
              this.$router.push('/layout/submmitedForm')
            }, 500)
          }
        } catch (error) {
          console.log(error)
          this.$toast.add({
            severity: 'error',
            summary: 'Something went wrong',
            detail: 'error message',
            life: 5000
          })
          this.loader = false
        }
      }
    }
  }
}
</script>
