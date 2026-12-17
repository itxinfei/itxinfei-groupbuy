<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：优惠券列表页
 */
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '@/api/activity/couponInfo'

defineOptions({ name: 'CouponInfoList' })
const router = useRouter()

const list = ref<any[]>([])
const listLoading = ref(true)
const total = ref(0)
const page = ref(1)
const limit = ref(10)

function changeSize(size: number) { limit.value = size; fetchData(1) }
function add() { router.push({ path: '/activity/couponInfo/add' }) }

async function fetchData(p = 1) {
  page.value = p
  listLoading.value = true
  try {
    const response = await api.getPageList(page.value, limit.value)
    list.value = response.data.records
    total.value = response.data.total
  } finally { listLoading.value = false }
}

async function removeDataById(id: number | string) {
  try {
    await ElMessageBox.confirm('此操作将永久删除该记录, 是否继续?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await api.removeById(id)
    fetchData(page.value)
    ElMessage({ type: 'success', message: '删除成功!' })
  } catch { ElMessage({ type: 'info', message: '已取消删除' }) }
}

onMounted(() => fetchData())
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" @click="add()">添加</el-button>
    </el-card>
    <el-table v-loading="listLoading" :data="list" border fit highlight-current-row>
      <el-table-column label="序号" width="70" align="center">
        <template #default="scope">{{ (page - 1) * limit + scope.$index + 1 }}</template>
      </el-table-column>
      <el-table-column prop="couponName" label="购物券名称" />
      <el-table-column prop="couponTypeString" label="购物券类型" />
      <el-table-column label="规则">
        <template #default="scope">{{ scope.row.couponType === 'CASH' ? '减金额 ' + scope.row.amount + '元' : '满' + scope.row.conditionAmount + '元减' + scope.row.amount + '元' }}</template>
      </el-table-column>
      <el-table-column prop="rangeTypeString" label="范围类型" />
      <el-table-column prop="publishCount" label="发行数量" />
      <el-table-column prop="expireTime" label="过期时间" />
      <el-table-column prop="createTime" label="创建时间" />
      <el-table-column label="操作" width="150" align="center">
        <template #default="scope">
          <router-link :to="'/activity/couponInfo/edit/' + scope.row.id">
            <el-button type="primary" link size="small">修改</el-button>
          </router-link>
          <router-link :to="'/activity/couponInfo/rule/' + scope.row.id">
            <el-button type="primary" link size="small">规则</el-button>
          </router-link>
          <el-button type="danger" link size="small" @click="removeDataById(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination :current-page="page" :total="total" :page-size="limit" :page-sizes="[5, 10, 20, 30, 40, 50, 100]" style="padding: 30px 0; text-align: center" layout="sizes, prev, pager, next, jumper, total" @current-change="fetchData" @size-change="changeSize" />
  </div>
</template>
