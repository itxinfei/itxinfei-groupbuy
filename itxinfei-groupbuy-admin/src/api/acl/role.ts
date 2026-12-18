/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：ACL 角色管理 API
 */
import request from '@/utils/request'

const apiName = '/admin/acl/role'

export default {
  getPageList(page: number, limit: number, searchObj: Record<string, any>) {
    return request({ url: `${apiName}/${page}/${limit}`, method: 'get', params: searchObj })
  },
  save(role: Record<string, any>) {
    return request({ url: `${apiName}/save`, method: 'post', data: role })
  },
  getById(id: number | string) {
    return request({ url: `${apiName}/get/${id}`, method: 'get' })
  },
  updateById(role: Record<string, any>) {
    return request({ url: `${apiName}/update`, method: 'put', data: role })
  },
  getAssign(roleId: number | string) {
    return request({ url: `${apiName}/toAssign/${roleId}`, method: 'get' })
  },
  removeById(id: number | string) {
    return request({ url: `${apiName}/remove/${id}`, method: 'delete' })
  },
  removeRoles(ids: Array<number | string>) {
    return request({ url: `${apiName}/batchRemove`, method: 'delete', data: ids })
  }
}
