/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：订单 API
 */
import request from '@/utils/request'

const apiName = '/admin/order/orderInfo'

export default {
  getPageList(page: number, limit: number, searchObj: Record<string, any>) {
    return request({ url: `${apiName}/${page}/${limit}`, method: 'get', params: searchObj })
  },
  show(orderId: number | string) {
    return request({ url: `${apiName}/get/${orderId}`, method: 'get' })
  },
  deliver(orderDeliverVo: Record<string, any>) {
    return request({ url: `${apiName}/deliver`, method: 'post', data: orderDeliverVo })
  },
  findReceiveList(wareId: number | string, date: string) {
    return request({ url: `${apiName}/findReceiveList/${wareId}/${date}`, method: 'get' })
  },
  findLeaderReceiveList(leaderId: number | string, date: string) {
    return request({ url: `${apiName}/findLeaderReceiveList/${leaderId}/${date}`, method: 'get' })
  }
}
