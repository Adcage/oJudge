import { createStore } from "vuex";
import user from "./user";

export default createStore({
  state: () => ({
    all: [],
  }), //保存的全局状态
  getters: {},
  mutations: {},
  actions: {},
  modules: {
    user,
  },
});
