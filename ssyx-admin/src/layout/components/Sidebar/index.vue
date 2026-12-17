<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：侧边栏菜单（Vue 3 + Pinia）
 */
import { useAppStore, useSettingsStore } from '@/stores'
import { useRouter, useRoute } from 'vue-router'
import { computed } from 'vue'
import Logo from './Logo.vue'
import SidebarItem from './SidebarItem.vue'
import variables from '@/styles/variables'

const appStore = useAppStore()
const settingsStore = useSettingsStore()
const router = useRouter()
const route = useRoute()

const routes = computed(() => router.options.routes)
const activeMenu = computed(() => {
  const { meta, path } = route
  if (meta.activeMenu) return meta.activeMenu as string
  return path
})
const showLogo = computed(() => settingsStore.sidebarLogo)
const vars = computed(() => variables)
const isCollapse = computed(() => !appStore.sidebar.opened)
</script>

<template>
  <div :class="{ 'has-logo': showLogo }">
    <logo v-if="showLogo" :collapse="isCollapse" />
    <el-scrollbar wrap-class="scrollbar-wrapper">
      <el-menu
        :default-active="activeMenu"
        :collapse="isCollapse"
        :background-color="vars.menuBg"
        :text-color="vars.menuText"
        :unique-opened="false"
        :active-text-color="vars.menuActiveText"
        :collapse-transition="false"
        mode="vertical"
      >
        <sidebar-item v-for="r in routes" :key="r.path" :item="r" :base-path="r.path" />
      </el-menu>
    </el-scrollbar>
  </div>
</template>
