<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：团长已审核列表页
 */
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import api from '@/api/user/leader'

defineOptions({ name: 'leader' })

const list = ref<any[]>([])
const listLoading = ref(true)
const total = ref(0)
const page = ref(1)
const limit = ref(10)
const searchObj = reactive<Record<string, any>>({})

function changeSize(size: number) { limit.value = size; fetchData(1) }

async function fetchData(p = 1) {
  page.value = p
  listLoading.value = true
  try {
    const response = await api.getPageList(page.value, limit.value)
    list.value = response.data.records
    total.value = response.data.total
  } finally { listLoading.value = false }
}

async function check(id: number | string, status: number | string) {
  await api.check(id, status)
  ElMessage({ type: 'success', message: '操作成功!' })
  fetchData()
}

function resetData() { Object.keys(searchObj).forEach(k => delete searchObj[k]); fetchData() }

onMounted(() => fetchData())
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <el-form :inline="true">
        <el-form-item label="输入搜索："><el-input v-model="searchObj.keyword" placeholder="关键字" style="width: 203px" /></el-form-item>
        <el-button type="primary" @click="fetchData()">查询</el-button>
        <el-button @click="resetData()">清空</el-button>
      </el-form>
    </el-card>
    <el-table v-loading="listLoading" :data="list" stripe border style="width: 100%; margin-top: 10px">
      <el-table-column label="序号" width="70" align="center"><template #default="scope">{{ (page - 1) * limit + scope.$index + 1 }}</template></el-table-column>
      <el-table-column prop="name" label="姓名" width="100px" />
      <el-table-column prop="phone" label="手机号码" width="120px" />
      <el-table-column prop="takeName" label="提货点名称" />
      <el-table-column prop="param.regionName" label="所属区域" width="80px" />
      <el-table-column label="状态" width="100">
        <template #default="scope"><p>{{ scope.row.checkStatus === 0 ? '待审核' : scope.row.checkStatus === 1 ? '通过' : '未通过' }}</p></template>
      </el-table-column>
      <el-table-column prop="checkTime" label="审核时间" width="150px" />
      <el-table-column prop="createTime" label="申请时间" width="150px" />
      <el-table-column label="操作" width="200" align="center">
        <template #default="scope">
          <el-button type="danger" link size="small" @click="check(scope.row.id, 0)">审核不通过</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination :current-page="page" :total="total" :page-size="limit" :page-sizes="[5, 10, 20, 30, 40, 50, 100]" style="padding: 30px 0; text-align: center" layout="sizes, prev, pager, next, jumper, total" @current-change="fetchData" @size-change="changeSize" />
  </div>
</template>
