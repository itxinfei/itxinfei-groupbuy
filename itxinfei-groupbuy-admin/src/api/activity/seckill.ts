/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：秒杀活动 API
 */
import request from '@/utils/request'

const apiName = '/admin/activity/seckill'

export default {
  getPageList(page: number, limit: number, searchObj: Record<string, any>) {
    return request({ url: `${apiName}/${page}/${limit}`, method: 'get', params: searchObj })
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
  updateStatus(id: number | string, status: number | string) {
    return request({ url: `${apiName}/updateStatus/${id}/${status}`, method: 'post' })
  }
}
