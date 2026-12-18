<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：菜单项（图标 + 标题，Vue 3 render → template）
 */
defineOptions({ name: 'MenuItem' })

const props = defineProps<{
  icon?: string
  title?: string
}>()
</script>

<template>
  <span v-if="icon" :class="icon.includes('el-icon') ? icon + ' sub-el-icon' : ''">
    <svg-icon v-if="!icon.includes('el-icon')" :icon-class="icon" />
  </span>
  <span v-if="title" class="menu-title">{{ title }}</span>
</template>

<style scoped>
.sub-el-icon {
  color: currentColor;
  width: 1em;
  height: 1em;
  margin-right: 12px;
}
</style>
