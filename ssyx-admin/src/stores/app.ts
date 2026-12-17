/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：Pinia store - app 侧边栏 / 设备类型
 */
import { defineStore } from 'pinia'
import { ref } from 'vue'
import Cookies from 'js-cookie'

export const useAppStore = defineStore('app', () => {
  const sidebarOpened = ref(Cookies.get('sidebarStatus') ? !!+Cookies.get('sidebarStatus')! : true)
  const sidebarWithoutAnimation = ref(false)
  const device = ref<'desktop' | 'mobile'>('desktop')

  function toggleSideBar() {
    sidebarOpened.value = !sidebarOpened.value
    sidebarWithoutAnimation.value = false
    Cookies.set('sidebarStatus', sidebarOpened.value ? '1' : '0')
  }

  function closeSideBar({ withoutAnimation }: { withoutAnimation: boolean }) {
    Cookies.set('sidebarStatus', '0')
    sidebarOpened.value = false
    sidebarWithoutAnimation.value = withoutAnimation
  }

  function toggleDevice(d: 'desktop' | 'mobile') {
    device.value = d
  }

  const sidebar = {
    get opened() { return sidebarOpened.value },
    get withoutAnimation() { return sidebarWithoutAnimation.value }
  }

  return { sidebar, device, toggleSideBar, closeSideBar, toggleDevice }
})
