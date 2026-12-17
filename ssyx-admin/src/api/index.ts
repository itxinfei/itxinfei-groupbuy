/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：API 命名空间统一导出
 */
export { default as user } from './acl/user'
export { default as role } from './acl/role'
export { default as permission } from './acl/permission'
export { default as activityInfo } from './activity/activityInfo'
export { default as couponInfo } from './activity/couponInfo'
export { default as seckill } from './activity/seckill'
export { default as seckillSku } from './activity/seckillSku'
export { default as seckillTime } from './activity/seckillTime'
export { default as orderInfo } from './order/orderInfo'
export { default as attr } from './product/attr'
export { default as attrGroup } from './product/attrGroup'
export { default as category } from './product/category'
export { default as skuInfo } from './product/skuInfo'
export { default as region } from './sys/region'
export { default as regionWare } from './sys/regionWare'
export { default as ware } from './sys/ware'
export { default as leader } from './user/leader'
export { default as driver } from './user/driver'

// 聚合导出 API 命名空间，供组件内 this.$API.xxx 使用
import user from './acl/user'
import role from './acl/role'
import permission from './acl/permission'

const API = {
  user,
  role,
  permission
}

export { API }
export default API
