/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：SVG 图标全局注册（Vite: import.meta.glob 替代 require.context）
 */
import { createIcon } from '@element-plus/icons-vue'
import type { App } from 'vue'

// Vite 方式加载 SVG 图标
const modules = import.meta.glob('./svg/*.svg', { eager: true, query: '?raw', import: 'default' }) as Record<string, string>

// 注册 svg-icon 组件
import SvgIcon from '@/components/SvgIcon/index.vue'

export function setupIcons(app: App) {
  app.component('svg-icon', SvgIcon)
}

export { modules }
