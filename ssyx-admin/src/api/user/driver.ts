/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：司机 API
 */
import request from '@/utils/request'

const apiName = '/admin/user/driver'

export default {
  findDriver(wareId: number | string) {
    return request({ url: `${apiName}/findDriver/${wareId}`, method: 'get' })
  }
}
