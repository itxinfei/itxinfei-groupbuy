/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：通用 CRUD 组合式函数 - 分页列表 / 删除确认 / 批量删除
 */
import { ref, type Ref } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import type { AxiosPromise } from 'axios'

export function useCrud(listRef: Ref<any[]>, options: {
  fetchData: (page?: number) => Promise<any>
  removeById: (id: number | string) => Promise<any>
  removeRows?: (ids: Array<number | string>) => Promise<any>
  onPageChange?: (page: number) => void
  onSizeChange?: (size: number) => void
}) {
  const listLoading = ref(true)
  const page = ref(1)
  const limit = ref(10)
  const total = ref(0)
  const multipleSelection = ref<any[]>([])

  async function fetchData(p = page.value) {
    page.value = p
    listLoading.value = true
    try {
      const res = await options.fetchData(p)
      if (res.data) {
        listRef.value = res.data.records || res.data || []
        total.value = res.data.total || 0
      }
    } finally {
      listLoading.value = false
    }
  }

  function handleSelectionChange(selection: any[]) {
    multipleSelection.value = selection
  }

  async function removeDataById(id: number | string) {
    try {
      await ElMessageBox.confirm('此操作将永久删除该记录, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
      await options.removeById(id)
      ElMessage({ type: 'success', message: '删除成功!' })
      fetchData(page.value)
    } catch {
      ElMessage({ type: 'info', message: '已取消删除' })
    }
  }

  async function removeRows() {
    if (multipleSelection.value.length === 0) {
      ElMessage({ type: 'warning', message: '请选择要删除的记录!' })
      return
    }
    try {
      await ElMessageBox.confirm('此操作将永久删除该记录, 是否继续?', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      })
      const idList = multipleSelection.value.map((item: any) => item.id)
      await options.removeRows!(idList)
      ElMessage({ type: 'success', message: '删除成功!' })
      fetchData(page.value)
    } catch {
      ElMessage({ type: 'info', message: '已取消删除' })
    }
  }

  function changeSize(size: number) {
    limit.value = size
    options.onSizeChange?.(size)
    fetchData(1)
  }

  return { listLoading, page, limit, total, multipleSelection, fetchData, handleSelectionChange, removeDataById, removeRows, changeSize }
}
