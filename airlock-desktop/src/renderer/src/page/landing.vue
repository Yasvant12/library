<template>
  <div class="grid grid-cols-12 min-h-screen">
    <div class="col-span-2">
      <Sidenav />
    </div>
    <div class="col-span-10 bg-[#efeef0]">
      <div class="sticky top-0 bottom-0 left-0 right-0 w-full">
        <Header />
      </div>
      <div class="mt-5 m-4">
        <router-view></router-view>
      </div>
    </div>
  </div>
</template>

<script>
import Sidenav from '../components/common/Sidenav.vue';
import Header from '../components/common/Header.vue';

export default {
  name: 'Landing',
  components: {
    Sidenav,
    Header,
  },
};
</script>
