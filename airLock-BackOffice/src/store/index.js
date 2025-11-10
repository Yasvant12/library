import { createStore } from "vuex";
import tableData from "./tableData"

const store = createStore({
  modules: {
    tableData
  },
  state: {
    userData: {},
    loading: false,
    pageLoader: false,
    token: null,
    uid: null,
  },
  getters: {},
  mutations: {},
  actions: {},
});

export default store;
