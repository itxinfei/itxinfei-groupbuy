/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：ACL 权限管理 API
 */
import request from '@/utils/request'

const apiName = '/admin/acl/permission'

export default {
  getPermissionList() {
    return request({ url: apiName, method: 'get' })
  },
  removePermission(id: number | string) {
    return request({ url: `${apiName}/remove/${id}`, method: 'delete' })
  },
  addPermission(permission: Record<string, any>) {
    return request({ url: `${apiName}/save`, method: 'post', data: permission })
  },
  updatePermission(permission: Record<string, any>) {
    return request({ url: `${apiName}/update`, method: 'put', data: permission })
  },
  toAssign(roleId: number | string) {
    return request({ url: `${apiName}/toAssign/${roleId}`, method: 'get' })
  },
  doAssign(roleId: number | string, permissionId: string) {
    return request({ url: `${apiName}/doAssign`, method: 'post', params: { roleId, permissionId } })
  }
}
