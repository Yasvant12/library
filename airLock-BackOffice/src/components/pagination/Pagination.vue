<template>
    <div class="flex justify-between mt-5 items-center">
        <Dropdown v-model="itemsPerPage" :options="pagePerValue" class="flex items-center rounded-xl bg-white"
            style="width:6rem; height: fit-content;" @change="handleChangePage"/>
        <div>
            <div class="flex items-center justify-center">
                <Button icon="pi pi-angle-left" @click="prevPage" :disabled="currentPage === 1 || totalItems === 0"
                    severity="secondary" text rounded aria-label="Notification"/>
                <template v-if="startPage !== 1 && totalItems !== 0">
                    <button @click="goToPage(1)" class="px-3 py-1 mx-1">1</button>
                    <span class="mx-1">...</span>
                </template>
                <template v-for="pageNumber in visiblePageNumbers" :key="pageNumber" v-if="totalItems !== 0">
                    <button @click="goToPage(pageNumber)"
                        :class="{ 'bg-blue-100 text-blue-500 rounded-md': currentPage === pageNumber }"
                        class="px-3 py-1 mx-1">{{ pageNumber }}</button>
                </template>
                <template v-if="endPage !== totalPages && totalItems !== 0">
                    <span class="mx-1">...</span>
                    <button @click="goToPage(totalPages)" class="px-3 py-1 mx-1">{{ totalPages }}</button>
                </template>
                <Button icon="pi pi-angle-right" @click="nextPage"
                    :disabled="currentPage === totalPages || totalItems === 0" severity="secondary" text rounded
                    aria-label="Notification"/>
            </div>
        </div>
    </div>
</template>
<script>
export default {
    name: "Pagination",
    emits: ["paginationValue"],
    props: {
        totalRecords: {
            type: Number,
        },
        initialPage:{
            type:Number,
        },
        pageItem:{
            type:Number,
        }
    },
    data() {
        return {
            pagePerValue: [5, 10, 15, 20],
            currentPage: this.initialPage,
            itemsPerPage: this.pageItem,
            totalItems: this.totalRecords,
            maxVisiblePages: 5,
        }
    },
    computed: {
        totalPages() {
            return Math.ceil(this.totalItems / this.itemsPerPage);
        },
        visiblePageNumbers() {
            let start = Math.max(1, this.currentPage - Math.floor(this.maxVisiblePages / 2));
            let end = Math.min(this.totalPages, start + this.maxVisiblePages - 1);

            if (end - start + 1 < this.maxVisiblePages) {
                start = Math.max(1, end - this.maxVisiblePages + 1);
            }

            return Array.from({ length: end - start + 1 }, (_, i) => start + i);
        },
        startPage() {
            return this.visiblePageNumbers[0];
        },
        endPage() {
            return this.visiblePageNumbers[this.visiblePageNumbers.length - 1];
        }
    },
    methods: {
        goToPage(pageNumber) {
            this.currentPage = pageNumber;
        },
        nextPage() {
            if (this.currentPage < this.totalPages) {
                this.currentPage++;
            }
        },
        prevPage() {
            if (this.currentPage > 1) {
                this.currentPage--;
            }
        },
        handleChangePage(pagePerValue) {
            if (this.currentPage === 1) {
                this.$emit('paginationValue', pagePerValue.value, 1)
            }
            this.currentPage = 1
        },
    },
    watch: {
        currentPage(newValue, oldValue) {
            this.$emit('paginationValue', this.itemsPerPage, newValue);
        },
        totalRecords: {
            handler(data) {
                this.totalItems = data
            }
        },
    }

}
</script>

