import { defineConfig } from "vite";
import vue from "@vitejs/plugin-vue";

export default defineConfig({
  plugins: [vue()],
  base: "/import/",
  server: {
    proxy: {
      "/api": {
        target: "http://173.212.201.133/",
        changeOrigin: true,
        secure: false,
      },
      "/upload": {
        target: "http://173.212.201.133/",
        changeOrigin: true,
        secure: false,
      },
    },
  },
});
