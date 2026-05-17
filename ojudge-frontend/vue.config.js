const { defineConfig } = require("@vue/cli-service");
const MonacoWebpackPlugin = require("monaco-editor-webpack-plugin");
module.exports = defineConfig({
  transpileDependencies: true,
  chainWebpack(config) {
    config.plugin("monaco").use(new MonacoWebpackPlugin());
  },
  devServer: {
    allowedHosts: "all",
    client: {
      overlay: false, // 关闭因页面渲染导致的错误提示,不影响运行
    },
  },
});
