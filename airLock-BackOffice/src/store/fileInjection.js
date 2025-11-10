import httpClient from "../interceptor/axios-interceptor";

const state = {
  injectionList: [],
  tableLoader: false,
};

const mutations = {
  SET_Table_LIST(state, items) {
    state.injectionList = items;
  },
  SET_LOADING(state, status) {
    state.tableLoader = status;
  },
};

const getters = {
  injectionList: (state) => state.injectionList,
  tableLoader: (state) => state.tableLoader,
};

const actions = {
  async getTableList({ commit }, request) {
    commit("SET_LOADING", true);
    commit("SET_Table_LIST", []);

    try {
      const response = await httpClient.post(
        "/api/v1/formrequest/approval",
        request.filter
      );
      commit("SET_Table_LIST", response);
    } catch (error) {
      commit("SET_Table_LIST", []);
      console.error("Error fetching table list:", error);
    } finally {
      commit("SET_LOADING", false);
    }
  },
};

export default {
  namespaced: true,
  state,
  mutations,
  actions,
  getters,
};
