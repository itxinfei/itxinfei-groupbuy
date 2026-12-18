/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：路由守卫 - 登录态校验、获取用户信息、白名单
 */
import type { Router } from 'vue-router'
import NProgress from 'nprogress'
import 'nprogress/nprogress.css'
import { getToken } from '@/utils/auth'
import getPageTitle from '@/utils/get-page-title'
import { useUserStore } from '@/stores/user'

NProgress.configure({ showSpinner: false })

const whiteList = ['/login']

export function setupPermission(router: Router) {
  router.beforeEach(async (to, _from, next) => {
    NProgress.start()
    document.title = getPageTitle(to.meta.title as string)

    const hasToken = getToken()
    if (hasToken) {
      if (to.path === '/login') {
        next({ path: '/' })
        NProgress.done()
      } else {
        const userStore = useUserStore()
        if (userStore.name) {
          next()
        } else {
          try {
            await userStore.getInfoAction()
            next()
          } catch (error) {
            await userStore.resetTokenAction()
            next(`/login?redirect=${to.path}`)
            NProgress.done()
          }
        }
      }
    } else {
      if (whiteList.indexOf(to.path) !== -1) {
        next()
      } else {
        next(`/login?redirect=${to.path}`)
        NProgress.done()
      }
    }
  })

  router.afterEach(() => {
    NProgress.done()
  })
}
