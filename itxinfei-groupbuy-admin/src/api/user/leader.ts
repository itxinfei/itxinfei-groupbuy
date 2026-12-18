/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：团长 API
 */
import request from '@/utils/request'

const apiName = '/admin/user/leader'

export default {
  getPageCheckList(page: number, limit: number) {
    return request({ url: `${apiName}/checkList/${page}/${limit}`, method: 'get' })
  },
  getPageList(page: number, limit: number) {
    return request({ url: `${apiName}/list/${page}/${limit}`, method: 'get' })
  },
  getById(id: number | string) {
    return request({ url: `${apiName}/get/${id}`, method: 'get' })
  },
  save(data: Record<string, any>) {
    return request({ url: `${apiName}/save`, method: 'post', data })
  },
  updateById(data: Record<string, any>) {
    return request({ url: `${apiName}/update`, method: 'put', data })
  },
  removeById(id: number | string) {
    return request({ url: `${apiName}/remove/${id}`, method: 'delete' })
  },
  removeRows(idList: Array<number | string>) {
    return request({ url: `${apiName}/batchRemove`, method: 'delete', data: idList })
  },
  check(id: number | string, status: number | string) {
    return request({ url: `${apiName}/check/${id}/${status}`, method: 'post' })
  }
}
