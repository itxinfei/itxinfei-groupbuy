<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：主内容区（Vue 3 router-view 过渡动画）
 */
import { useRoute } from 'vue-router'
import { computed } from 'vue'

const route = useRoute()
const key = computed(() => route.path)
</script>

<template>
  <section class="app-main">
    <transition name="fade-transform" mode="out-in">
      <router-view :key="key" />
    </transition>
  </section>
</template>

<style scoped>
.app-main {
  min-height: calc(100vh - 50px);
  width: 100%;
  position: relative;
  overflow: hidden;
}
.fixed-header+.app-main {
  padding-top: 50px;
}
</style>
<style lang="scss">
.el-popup-parent--hidden .fixed-header {
  padding-right: 15px;
}
</style>
