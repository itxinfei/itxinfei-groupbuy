<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：仪表盘首页
 */
import { useUserStore } from '@/stores'
const userStore = useUserStore()
const name = computed(() => userStore.name)
</script>

<template>
  <div class="dashboard-container">
    <div class="dashboard-text">name: {{ name }}</div>
  </div>
</template>

<style lang="scss" scoped>
.dashboard {
  &-container { margin: 30px; }
  &-text { font-size: 30px; line-height: 46px; }
}
</style>
