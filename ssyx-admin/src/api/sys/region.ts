/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：区域 API
 */
import request from '@/utils/request'

const apiName = '/admin/sys/region'

export default {
  findRegionByKeyword(keyword: string) {
    return request({ url: `${apiName}/findRegionByKeyword/${keyword}`, method: 'get' })
  },
  findByParentId(parentId: number | string) {
    return request({ url: `${apiName}/findByParentId/${parentId}`, method: 'get' })
  }
}
