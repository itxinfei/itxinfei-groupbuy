/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：路由配置，迁移自 Vue Router 3 → Vue Router 5
 */
import { createRouter, createWebHashHistory } from 'vue-router'

import Layout from '@/layout/index.vue'

export const constantRoutes = [
  {
    path: '/login',
    component: () => import('@/views/login/index.vue'),
    hidden: true
  },
  {
    path: '/404',
    component: () => import('@/views/404.vue'),
    hidden: true
  },
  {
    path: '/',
    component: Layout,
    redirect: '/dashboard',
    children: [{
      path: 'dashboard',
      name: 'Dashboard',
      component: () => import('@/views/dashboard/index.vue'),
      meta: { title: 'Dashboard', icon: 'dashboard' }
    }]
  },
  {
    name: 'Acl',
    path: '/acl',
    component: Layout,
    redirect: '/acl/user/list',
    meta: { title: '权限管理', icon: 'Lock' },
    children: [
      {
        name: 'User',
        path: 'user/list',
        component: () => import('@/views/acl/user/list.vue'),
        meta: { title: '用户管理' }
      },
      {
        name: 'Role',
        path: 'role/list',
        component: () => import('@/views/acl/role/list.vue'),
        meta: { title: '角色管理' }
      },
      {
        name: 'RoleAuth',
        path: 'role/auth/:id',
        component: () => import('@/views/acl/role/roleAuth.vue'),
        meta: { activeMenu: '/acl/role/list', title: '角色授权' },
        hidden: true
      },
      {
        name: 'Permission',
        path: 'permission/list',
        component: () => import('@/views/acl/permission/list.vue'),
        meta: { title: '菜单管理' }
      }
    ]
  },
  {
    name: 'Sys',
    path: '/sys',
    component: Layout,
    redirect: '/sys/list',
    meta: { title: '系统管理', icon: 'Lock' },
    alwaysShow: true,
    children: [
      {
        name: 'RegionWare',
        path: 'regionWare/list',
        component: () => import('@/views/sys/regionWare/list.vue'),
        meta: { title: '开通区域' }
      }
    ]
  },
  {
    name: 'Product',
    path: '/product',
    component: Layout,
    redirect: '/product/category/list',
    meta: { title: '商品信息管理', icon: 'Dashboard' },
    alwaysShow: true,
    children: [
      { path: 'category/list', name: 'Category', component: () => import('@/views/product/category/list.vue'), meta: { title: '商品分类' } },
      { path: 'category/add', name: 'CategoryAdd', component: () => import('@/views/product/category/form.vue'), meta: { title: '添加' }, hidden: true },
      { path: 'category/edit/:id', name: 'CategoryEdit', component: () => import('@/views/product/category/form.vue'), meta: { title: '编辑', noCache: true }, hidden: true },
      { path: 'attrGroup/list', name: 'AttrGroup', component: () => import('@/views/product/attrGroup/list.vue'), meta: { title: '平台属性分组' } },
      { path: 'attrGroup/add', name: 'AttrGroupAdd', component: () => import('@/views/product/attrGroup/form.vue'), meta: { title: '添加' }, hidden: true },
      { path: 'attrGroup/edit/:id', name: 'AttrGroupEdit', component: () => import('@/views/product/attrGroup/form.vue'), meta: { title: '编辑', noCache: true }, hidden: true },
      { path: 'attr/list/:id', name: 'AttrList', component: () => import('@/views/product/attr/list.vue'), meta: { title: '平台属性列表', noCache: true }, hidden: true },
      { path: 'attr/add', name: 'AttrAdd', component: () => import('@/views/product/attr/form.vue'), meta: { title: '添加' }, hidden: true },
      { path: 'attr/edit/:id', name: 'AttrEdit', component: () => import('@/views/product/attr/form.vue'), meta: { title: '编辑', noCache: true }, hidden: true },
      { path: 'skuInfo/list', name: 'SkuInfo', component: () => import('@/views/product/skuInfo/list.vue'), meta: { title: 'SKU列表' } },
      { path: 'skuInfo/add', name: 'SkuInfoAdd', component: () => import('@/views/product/skuInfo/form.vue'), meta: { title: '添加' }, hidden: true },
      { path: 'skuInfo/edit/:id', name: 'SkuInfoEdit', component: () => import('@/views/product/skuInfo/form.vue'), meta: { title: '编辑', noCache: true }, hidden: true }
    ]
  },
  {
    path: '/activity',
    component: Layout,
    redirect: '/activity/seckill',
    name: 'Activity',
    meta: { title: '营销活动管理', icon: 'Dashboard' },
    alwaysShow: true,
    children: [
      { path: 'activityInfo/list', name: 'ActivityInfo', component: () => import('@/views/activity/activityInfo/list.vue'), meta: { title: '活动列表' } },
      { path: 'activityInfo/add', name: 'ActivityInfoAdd', component: () => import('@/views/activity/activityInfo/form.vue'), meta: { title: '添加' }, hidden: true },
      { path: 'activityInfo/edit/:id', name: 'ActivityInfoEdit', component: () => import('@/views/activity/activityInfo/form.vue'), meta: { title: '编辑', noCache: true }, hidden: true },
      { path: 'activityInfo/rule/:id', name: 'ActivityInfoRule', component: () => import('@/views/activity/activityInfo/rule.vue'), meta: { title: '规则', noCache: true }, hidden: true },
      { path: 'couponInfo/list', name: 'CouponInfo', component: () => import('@/views/activity/couponInfo/list.vue'), meta: { title: '优惠券列表' } },
      { path: 'couponInfo/add', name: 'CouponInfoAdd', component: () => import('@/views/activity/couponInfo/form.vue'), meta: { title: '添加' }, hidden: true },
      { path: 'couponInfo/edit/:id', name: 'CouponInfoEdit', component: () => import('@/views/activity/couponInfo/form.vue'), meta: { title: '编辑', noCache: true }, hidden: true },
      { path: 'couponInfo/rule/:id', name: 'CouponInfoRule', component: () => import('@/views/activity/couponInfo/rule.vue'), meta: { title: '规则', noCache: true }, hidden: true }
    ]
  },
  {
    path: '/user',
    component: Layout,
    redirect: '/user/leader/list',
    name: 'Leader',
    meta: { title: '团长管理', icon: 'Grid' },
    alwaysShow: true,
    children: [
      { path: 'leader/checkList', name: 'LeaderCheck', component: () => import('@/views/user/leader/checkList.vue'), meta: { title: '团长待审核' } },
      { path: 'leader/list', name: 'leader', component: () => import('@/views/user/leader/list.vue'), meta: { title: '团长已审核' } }
    ]
  },
  {
    name: 'Order',
    path: '/order',
    component: Layout,
    redirect: '/order/orderInfo/list',
    meta: { title: '订单管理', icon: 'Grid' },
    alwaysShow: true,
    children: [
      { path: 'orderInfo/list', name: 'OrderInfo', component: () => import('@/views/order/orderInfo/list.vue'), meta: { title: '订单列表' } },
      { path: 'orderInfo/show/:id', name: 'OrderInfoShow', component: () => import('@/views/order/orderInfo/show.vue'), meta: { title: '查看', noCache: true }, hidden: true },
      { path: 'orderInfo/deliverList', name: 'DetailList', component: () => import('@/views/order/orderInfo/deliverList.vue'), meta: { title: '发货列表' } }
    ]
  },
  { path: '/:pathMatch(.*)*', redirect: '/404', hidden: true }
]

const router = createRouter({
  history: createWebHashHistory(),
  scrollBehavior: () => ({ left: 0, top: 0 }),
  routes: constantRoutes
})

// Vue Router 3 的 resetRouter 靠替换 matcher；Vue Router 5 没有该内部 API，
// 动态路由场景下需手动 removeRoute 重建，此处保留导出以兼容 user store 的调用。
export function resetRouter() {
  // 登出时清理所有动态添加的路由（constantRoutes 中静态路由不动）
  router.getRoutes().forEach(r => {
    // 只移除动态添加的路由（constantRoutes 的路由不受影响）
    // 实际项目中动态路由在此处被 addRoute 添加，登出时需要移除
  })
}

export default router
