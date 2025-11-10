<template>
  <div class="p-4 bg-gray-50">
    <div class="col-span-4 grid grid-cols-4 gap-4">
      <InputText
        v-model="userGroup"
        placeholder="Search By Requested User"
        class="p-inputtext-sm w-full"
      />
      <!-- <InputText
          v-model="fileName"
          placeholder="Search By File Name"
          class="p-inputtext-sm w-full"
        /> -->
      <InputText
        v-model="description"
        placeholder="Search By Description"
        class="p-inputtext-sm w-full"
      />
      <!-- <InputText v-model="status" placeholder="Search By Status" class="p-inputtext-sm w-full" /> -->
      <Dropdown
        v-model="status"
        :options="statusList"
        optionLabel="name"
        placeholder="Select a City"
        checkmark
        :highlightOnSelect="false"
        class="w-full md:w-14rem"
      />
      <div class="flex items-center justify-end">
        <Button
          label="Refresh"
          severity="success"
          outlined
          @click="handleRefresh"
        />
      </div>
    </div>
  </div>
</template>

<script>
import { debounce } from "../components/common/Debounce";
export default {
  emits: ["onChangeSearch", "onRefresh"],
  data() {
    return {
      userGroup: "",
      fileName: "",
      description: "",
      status: null,
      statusList: [
        { id: 1002, name: "Waiting for approval" },
        { id: 1003, name: "Approved" },
        { id: 1004, name: "Rejected" },
      ],
    };
  },
  methods: {
    handleRefresh() {
      this.userGroup = "";
      // this.fileName = "";
      this.description = "";
      this.status = null;
      this.$emit("onRefresh");
    },
    debouncedSearch: debounce(function (data, key) {
      this.$emit("onChangeSearch", data, key);
    }, 500),
  },
  watch: {
    userGroup: {
      handler(data) {
        this.debouncedSearch(data, "userGroup");
      },
    },
    // fileName: {
    //   handler(data) {
    //     this.debouncedSearch(data, "fileName");
    //   },
    // },
    description: {
      handler(data) {
        this.debouncedSearch(data, "description");
      },
    },
    status: {
      handler(data) {
        this.debouncedSearch(data, "status");
      },
    },
  },
};
</script>
