<template>
    <Vue3Lottie :animationData="LOADERJSON" :height="100" :width="100" />
    <div style="padding-top: 1rem;">
      <div
        class="loading-container"
        style="display: flex; align-items: center; justify-content: center;"
      >
        <p class="loading-text">
          <span>L</span>
          <span>o</span>
          <span>a</span>
          <span>d</span>
          <span>i</span>
          <span>n</span>
          <span>g</span>
          <span>.</span>
          <span>.</span>
          <span>.</span>
        </p>
      </div>
    </div>
</template>
<script>
import { Vue3Lottie } from "vue3-lottie";
import LOADERJSON from "../../assets/lotties/tableLoader_copy.json"
export default {
    name: "Loader",
    components: {
        Vue3Lottie
    },
    data() {
        return {
            LOADERJSON
        }
    },
    methods:{
        
    }
}
</script>

<style scoped>
.loading-text {
  display: flex;
  align-items: center;
  justify-content: center;
  color: #5d87ff;
  font-family: "Quattrocento Sans", sans-serif;
}

.loading-text span {
  margin: 0 3px;
  animation: blurTextAnimation 1s linear infinite alternate;
}

.loading-text span:nth-child(1) {
  animation-delay: 0s;
}
.loading-text span:nth-child(2) {
  animation-delay: 0.3s;
}
.loading-text span:nth-child(3) {
  animation-delay: 0.6s;
}
.loading-text span:nth-child(4) {
  animation-delay: 0.9s;
}
.loading-text span:nth-child(5) {
  animation-delay: 1.2s;
}
.loading-text span:nth-child(6) {
  animation-delay: 1.5s;
}
.loading-text span:nth-child(7) {
  animation-delay: 1.8s;
}

@keyframes blurTextAnimation {
  0% {
    filter: blur(0px);
  }
  100% {
    filter: blur(2px);
  }
}
</style>