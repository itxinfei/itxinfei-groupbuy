/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：Pinia store - settings 固定头部 / 侧边栏 Logo
 */
import { defineStore } from 'pinia'
import { ref } from 'vue'
import defaultSettings from '@/settings'

export const useSettingsStore = defineStore('settings', () => {
  const fixedHeader = ref(defaultSettings.fixedHeader)
  const sidebarLogo = ref(defaultSettings.sidebarLogo)

  function changeSetting({ key, value }: { key: string; value: any }) {
    if (key === 'fixedHeader') fixedHeader.value = value
    else if (key === 'sidebarLogo') sidebarLogo.value = value
  }

  return { fixedHeader, sidebarLogo, changeSetting }
})
