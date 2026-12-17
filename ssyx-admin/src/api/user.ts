/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：登录 / 用户信息 / 登出 API
 */
import request from '@/utils/request'

export function login(data: { username: string; password: string }) {
  return request({ url: '/admin/acl/index/login', method: 'post', data })
}

export function getInfo(token: string) {
  return request({ url: '/admin/acl/index/info', method: 'get', params: { token } })
}

export function logout() {
  return request({ url: '/admin/acl/index/logout', method: 'post' })
}
