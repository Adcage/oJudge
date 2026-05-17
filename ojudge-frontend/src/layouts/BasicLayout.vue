<template>
  <!--  -->
  <div id="basicLayout">
    <a-layout style="min-height: 100vh">
      <a-layout-header class="header">
        <GlobalHeader />
      </a-layout-header>
      <a-layout-content class="content">
        <router-view />
      </a-layout-content>
      <a-layout-footer class="footer">
        <a href="" target="_blank">OJudge by Adcage</a>
      </a-layout-footer>
    </a-layout>
  </div>
</template>

<style scoped>
#basicLayout {
  min-height: 100vh;
}

#basicLayout .header {
  box-shadow: #eee 2px 1px 5px;
}

#basicLayout .content {
  //background: linear-gradient(to right, #aaa, #fff);
  background: #fefefe;
  margin-bottom: 16px;
  padding: 20px;
}

#basicLayout .footer {
  background: #d0d0d0 url("@/assets/background3.png");
  background-blend-mode: color;
  background-size: cover;
  padding: 16px;
  position: sticky;
  z-index: 10000; /* 置顶,避免content区域中的内容覆盖该页脚部分 */
  bottom: 0;
  left: 0;
  right: 0;
  text-align: center;
}
</style>
<script setup lang="ts">
import GlobalHeader from "@/components/GlobalHeader.vue";
</script>
