<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：外链 / 路由链接包装
 */
import { isExternal } from '@/utils/validate'

const props = defineProps<{ to: string }>()
const isExt = computed(() => isExternal(props.to))
const type = computed(() => (isExt.value ? 'a' : 'router-link'))
const linkProps = computed(() => {
  if (isExt.value) return { href: props.to, target: '_blank', rel: 'noopener' }
  return { to: props.to }
})
</script>

<template>
  <component :is="type" v-bind="linkProps">
    <slot />
  </component>
</template>
