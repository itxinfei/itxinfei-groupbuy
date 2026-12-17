/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：按钮权限判断：检查当前用户是否拥有指定按钮权限字符串
 */
import { useUserStore } from '@/stores/user'

export function hasBtnPermission(permission: string): boolean {
  const userStore = useUserStore()
  const buttons: string[] = (userStore as any).buttons || []
  return buttons.indexOf(permission) !== -1
}
