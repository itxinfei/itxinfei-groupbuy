<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：带 tooltip 的按钮（Element Plus 版，移除 $listeners，$attrs 自动透传）
 */
defineOptions({ name: 'HintButton' })
defineProps<{ title: string }>()
</script>

<template>
  <el-tooltip :content="title" placement="top-start">
    <el-button v-bind="$attrs" />
  </el-tooltip>
</template>
