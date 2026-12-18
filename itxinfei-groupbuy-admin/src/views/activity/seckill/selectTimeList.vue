<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：秒杀时间段选择页
 */
import { ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import api from '@/api/activity/seckillTime'

defineOptions({ name: 'SelectSeckillTime' })
const route = useRoute()
const router = useRouter()

const list = ref<any[]>([])
const listLoading = ref(true)
const seckillId = route.query.seckillId as string

async function fetchData() {
  listLoading.value = true
  try {
    const response = await api.getList()
    list.value = response.data
  } finally { listLoading.value = false }
}

function showRelation(row: any) {
  router.push({ path: '/activity/seckill/seckillSkuList', query: { seckillId, seckillTimeId: row.id } })
}

onMounted(fetchData)
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" @click="router.back()">返回</el-button>
    </el-card>
    <el-table v-loading="listLoading" :data="list" stripe border style="width: 100%; margin-top: 10px">
      <el-table-column label="序号" width="70" align="center"><template #default="scope">{{ scope.$index + 1 }}</template></el-table-column>
      <el-table-column prop="name" label="场次名称" />
      <el-table-column prop="startTime" label="每日开始时间" />
      <el-table-column prop="endTime" label="每日结束时间" />
      <el-table-column label="启用状态" width="200" align="center">
        <template #default="scope"><el-switch :active-value="1" :inactive-value="0" v-model="scope.row.status" /></template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" />
      <el-table-column label="操作" width="200" align="center">
        <template #default="scope"><el-button type="primary" link size="small" @click="showRelation(scope.row)">商品列表</el-button></template>
      </el-table-column>
    </el-table>
  </div>
</template>
