<template>
  <Toast />
  <div
    class="rounded-sm p-6 border border-stroke bg-white shadow-default dark:border-strokedark dark:bg-boxdark"
  >
    <h2 class="text-xl font-semibold text-gray-800 mb-6">Data-Request</h2>
    <hr />
    <form @submit.prevent="handleSubmit">
      <div class="mb-4 mt-4 flex items-center">
        <label class="w-1/3 font-semibold text-gray-700">
          User Group<span class="text-red">*</span>
        </label>
        <div class="w-2/3">
          <Dropdown
            v-model="formData.selectedGroup"
            :options="userGroups"
            optionLabel="name"
            placeholder="Select a user group"
            class="w-full md:w-full text-graydark"
          />
          <span
            v-if="v$.formData.selectedGroup.$invalid && v$.formData.selectedGroup.$dirty"
            class="text-red text-sm"
            >{{ v$.formData.selectedGroup.$errors[0]?.$message }}</span
          >
        </div>
      </div>

      <div class="mb-4 flex items-center">
        <label class="w-1/3 font-semibold text-gray-700 mb-2">
          Meta Data<span class="text-red">*</span>
        </label>
        <div class="w-2/3">
          <FileUpload :fileName="selectedFileName" @file-selected="handleFileSelected" />
        </div>
      </div>

      <div class="mb-4 flex items-center">
        <label class="w-1/3 font-semibold text-gray-700 mb-2">
          Description of the Meta Content <span class="text-red">*</span>
        </label>
        <div class="w-2/3">
          <textarea
            class="w-full p-2 border border-gray-300 rounded-md"
            rows="2"
            v-model="formData.description"
            placeholder="Please describe the software in the files(s) proposed for import"
          ></textarea>
          <span
            v-if="v$.formData.description.$invalid && v$.formData.description.$dirty"
            class="text-red text-sm"
            >{{ v$.formData.description.$errors[0]?.$message }}</span
          >
        </div>
      </div>

      <div class="mb-4 flex items-center">
        <label class="w-1/3 text-gray-700 font-semibold mb-2">
          Data Request Justification<span class="text-red">*</span>
        </label>
        <div class="w-2/3">
          <textarea
            class="w-full p-2 border border-gray-300 rounded-md"
            rows="4"
            v-model="formData.justification"
            placeholder="Please Explain why you need to bring this software into RE, and what you plan to do with it in the RE"
          ></textarea>
          <span
            v-if="v$.formData.justification.$invalid && v$.formData.justification.$dirty"
            class="text-red text-sm"
            >{{ v$.formData.justification.$errors[0]?.$message }}</span
          >
        </div>
      </div>

      <div class="mb-4 flex items-center">
        <label class="w-1/3 text-gray-700 font-semibold mb-2">
          Additional Information<span class="text-gray-500">(Optional)</span>
        </label>
        <div class="w-2/3">
          <textarea
            v-model="formData.additionalInformation"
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
          I agree that everything transferred has consent compatible with this request, that I have
          permission to use it, and that I agree it may not be used for purposes of identifying
          participants.
        </p>
      </div>
      <div class="flex items-center">
        <label class="inline-flex items-center text-gray-700 font-medium">
          <input
            type="checkbox"
            v-model="formData.isConfirmed"
            class="form-checkbox h-5 w-5 text-indigo-600"
          />
          <span class="ml-2 font-semibold"
            >Confirm acceptance of the transfer agreement<span class="text-red-500">*</span></span
          >
        </label>
      </div>
      <span
        v-if="v$.formData.isConfirmed.$invalid && v$.formData.isConfirmed.$dirty"
        class="text-red text-sm"
        >{{ v$.formData.isConfirmed.$errors[0]?.$message }}</span
      >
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
import { required } from '@vuelidate/validators'
import useVuelidate from '@vuelidate/core'
import { helpers } from '@vuelidate/validators'
import FileUpload from '../../components/common/FileUpload.vue'
import httpClient from '../../interceptor/axios-interceptor'
import { useFileStore } from '../../stores/fileManagement'
export default {
  name: 'dataRequest',
  data() {
    return {
      loader: false,
      saveLoader: false,
      formData: {
        selectedGroup: null,
        description: '',
        additionalInformation: '',
        justification: '',
        isConfirmed: false
      },
      userGroups: [],
      selectedFile: null,
      editFormRequestId: null,
      editFileId: null
    }
  },
  components: { FileUpload },
  mounted() {
    this.getUserGroup()
    const fileStore = useFileStore()
    const selectedFormField = fileStore.getEditSaveData()[0]

    if (selectedFormField) {
      this.formData.description = selectedFormField.description || ''
      this.formData.justification = selectedFormField.justifications || ''
      this.formData.additionalInformation = selectedFormField.additionalInformation || ''

      this.selectedFileName = selectedFormField.file?.name || ''
      this.editFileId = selectedFormField.file?.id
      this.editFormRequestId = selectedFormField.id

      const group = selectedFormField.userGroup
      if (group === 'approver') {
        this.formData.selectedGroup = { id: 1, name: 'approver' }
      } else if (group === 'user') {
        this.formData.selectedGroup = { id: 2, name: 'user' }
      } else {
        this.selectedGroup = null
      }
    }
  },
  methods: {
    async getUserGroup() {
      const response = await httpClient.get('/api/v1/user/groups')
      this.userGroups = response.data.map((group, index) => ({
        id: index + 1,
        name: group.name
      }))
    },
    async handleSubmit() {
      if (!this.editFormRequestId) {
        this.loader = true
        this.v$.formData.$touch()

        if (this.v$.formData.$invalid) {
          this.loader = false
          return
        }

        try {
          const formData = new FormData()
          formData.append('file', this.selectedFile)
          formData.append('uploadType', 1)
          const response = await httpClient.post('/api/v1/upload/file', formData)
          this.fileResponse = response?.data
          if (response) {
            const requestPayload = {
              userGroup: this.formData?.selectedGroup?.name,
              file: {
                id: this.fileResponse?.data?.id
              },
              description: this.formData?.description,
              justifications: this.formData?.justification,
              additionalInformation: this.formData?.additionalInformation,
              formType: {
                id: 4
              }
            }
            try {
              let responseData = await httpClient.post('/api/v1/formrequest', requestPayload)
              if (responseData.status == 200) {
                this.$toast.add({
                  severity: 'success',
                  summary: 'Request has been saved sucessfully',
                  detail: 'Success Message',
                  life: 3000
                })
                setTimeout(() => {
                  this.$router.push('/layout/submmitedForm')
                }, 500)
              }
            } catch (error) {
              console.log(error)
            } finally {
              this.loader = true
            }
          }
        } catch (error) {
          console.log(error)
        } finally {
          this.loader = true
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
          userGroup: this.formData?.selectedGroup?.name,
          id: this.editFormRequestId,
          file: {
            id: this.editFileId ? this.editFileId : this.fileResponse?.data?.id
          },
          description: this.formData?.description,
          justifications: this.formData?.justification,
          additionalInformation: this.formData?.additionalInformation,
          formType: {
            id: 4
          }
        }
        try {
          let responseData = await httpClient.post('/api/v1/formrequest', requestPayload)
          if (responseData.status == 200) {
            this.loader = false
            this.editFormRequestId = null
            const fileStore = useFileStore()
            fileStore.clearEditSaveData()
            this.$toast.add({
              severity: 'success',
              summary: 'Submitted sucessfully',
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
    },
    async handleSave() {
      this.saveLoader = true
      this.v$.formData.$touch()

      if (this.v$.formData.$invalid) {
        this.saveLoader = false
        return
      }

      try {
        const formData = new FormData()
        formData.append('file', this.selectedFile)
        formData.append('uploadType', 1)
        const response = await httpClient.post('/api/v1/upload/file', formData)
        this.fileResponse = response?.data
        if (response) {
          const requestPayload = {
            userGroup: this.formData?.selectedGroup?.name,
            file: {
              id: this.fileResponse?.data?.id
            },
            description: this.formData?.description,
            justifications: this.formData?.justification,
            additionalInformation: this.formData?.additionalInformation,
            formType: {
              id: 4
            }
          }
          try {
            let responseData = await httpClient.post('/api/v1/formrequest/save', requestPayload)
            if (responseData.status == 200) {
              const fileStore = useFileStore()
              fileStore.clearEditSaveData()
              this.$toast.add({
                severity: 'success',
                summary: 'Request has been saved sucessfully',
                detail: 'Success Message',
                life: 3000
              })
              setTimeout(() => {
                this.$router.push('/layout/savedForm')
              }, 500)
            }
          } catch (error) {
            console.log(error)
          } finally {
            this.saveLoader = true
          }
        }
      } catch (error) {
        console.log(error)
      } finally {
        this.saveLoader = true
      }
    },
    handleBack() {
      const fileStore = useFileStore()
      fileStore.clearEditSaveData()
      this.$router.go(-1)
    },
    handleFileSelected(file) {
      this.selectedFile = file
    }
  },
  setup() {
    const v$ = useVuelidate()
    return { v$ }
  },
  validations() {
    return {
      formData: {
        selectedGroup: {
          required: helpers.withMessage('User group is required', required)
        },
        description: {
          required: helpers.withMessage('Description is required', required)
        },
        justification: {
          required: helpers.withMessage('Justification is required', required)
        },
        isConfirmed: {
          checked: helpers.withMessage(
            'Please accept terms and conditions',
            (value) => value === true
          )
        }
      }
    }
  }
}
</script>
