/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：Pinia store - user token / 用户信息 / 登录登出
 */
import { defineStore } from 'pinia'
import { login, logout, getInfo } from '@/api/user'
import { getToken, setToken, removeToken } from '@/utils/auth'
import { resetRouter } from '@/router'

export const useUserStore = defineStore('user', () => {
  const token = ref(getToken() || '')
  const name = ref('')
  const avatar = ref('')

  async function loginAction(userInfo: { username: string; password: string }) {
    const { username, password } = userInfo
    const response = await login({ username: username.trim(), password })
    const { data } = response
    token.value = data.token
    setToken(data.token)
  }

  async function getInfoAction() {
    const response = await getInfo(token.value)
    const { data } = response
    if (!data) {
      throw new Error('Verification failed, please Login again.')
    }
    name.value = data.name
    avatar.value = data.avatar
    return data
  }

  async function logoutAction() {
    await logout()
    removeToken()
    resetRouter()
    token.value = ''
    name.value = ''
    avatar.value = ''
  }

  function resetTokenAction() {
    removeToken()
    token.value = ''
    name.value = ''
    avatar.value = ''
  }

  return { token, name, avatar, loginAction, getInfoAction, logoutAction, resetTokenAction }
})
