<template>
    <div class="flex w-full justify-center mt-5">
        <div class="flex flex-col">
            <div v-if="isEmpty">
                <Vue3Lottie :animationData="errorJson" :height="250" :width="250" />
            </div>
            <div v-else>
                <Vue3Lottie :animationData="noDataFound" :height="250" :width="250" />
            </div>
            <div class="font-bold text-center">{{ isEmpty ? "No data found" : "Something went wrong, try again !!!" }}</div>
        </div>
    </div>
</template>
<script>
import { Vue3Lottie } from "vue3-lottie";
import errorJson from "../../assets/lotties/error.json"
import noDataFound from "../../assets/lotties/noData.json"
export default {
    name: "NoDateFound",
    props: {
        isEmpty: {
            type: Boolean
        }
    },
    components:{Vue3Lottie},
    computed: {
        errorJson() {
            return errorJson; 
        },
        noDataFound(){
            return noDataFound;
        }
    },
}
</script>