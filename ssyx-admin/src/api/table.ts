/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：table 示例 API
 */
import request from '@/utils/request'

export function getList(params: Record<string, any>) {
  return request({ url: '/vue-admin-template/table/list', method: 'get', params })
}
