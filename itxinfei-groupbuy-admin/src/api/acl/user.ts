/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：ACL 用户管理 API
 */
import request from '@/utils/request'

const apiName = '/admin/acl/user'

export default {
  login({ username, password }: { username: string; password: string }) {
    return request({ url: '/admin/acl/index/login', method: 'post', data: { username, password } })
  },
  getInfo() {
    return request({ url: '/admin/acl/index/info', method: 'get' })
  },
  logout() {
    return request({ url: '/admin/acl/index/logout', method: 'post' })
  },
  getMenu() {
    return request('/admin/acl/index/menu')
  },
  getPageList(page: number, limit: number, searchObj: Record<string, any>) {
    return request({ url: `${apiName}/${page}/${limit}`, method: 'get', params: searchObj })
  },
  getById(id: number | string) {
    return request({ url: `${apiName}/get/${id}`, method: 'get' })
  },
  add(user: Record<string, any>) {
    return request({ url: `${apiName}/save`, method: 'post', data: user })
  },
  update(user: Record<string, any>) {
    return request({ url: `${apiName}/update`, method: 'put', data: user })
  },
  getRoles(adminId: number | string) {
    return request({ url: `${apiName}/toAssign/${adminId}`, method: 'get' })
  },
  assignRoles(adminId: number | string, roleId: string) {
    return request({ url: `${apiName}/doAssign`, method: 'post', params: { adminId, roleId } })
  },
  removeById(id: number | string) {
    return request({ url: `${apiName}/remove/${id}`, method: 'delete' })
  },
  removeUsers(ids: Array<number | string>) {
    return request({ url: `${apiName}/batchRemove`, method: 'delete', data: ids })
  }
}
