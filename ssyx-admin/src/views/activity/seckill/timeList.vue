<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：秒杀时间段列表页
 */
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '@/api/activity/seckillTime'

defineOptions({ name: 'SeckillTimeList' })
const router = useRouter()

const list = ref<any[]>([])
const listLoading = ref(true)
const dialogVisible = ref(false)
const saveBtnDisabled = ref(false)
const seckillTime = reactive({ id: '', name: '', startTime: '', endTime: '', status: 1 })

async function fetchData() {
  listLoading.value = true
  try {
    const response = await api.getList()
    list.value = response.data
  } finally { listLoading.value = false }
}

function add() { dialogVisible.value = true; Object.assign(seckillTime, { id: '', name: '', startTime: '', endTime: '', status: 1 }) }

async function edit(id: number | string) {
  dialogVisible.value = true
  const response = await api.getById(id)
  Object.assign(seckillTime, response.data)
}

function saveOrUpdate() {
  saveBtnDisabled.value = true
  if (!seckillTime.id) { saveData() } else { updateData() }
}

async function saveData() {
  const response = await api.save({ ...seckillTime })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); dialogVisible.value = false; fetchData() }
}
async function updateData() {
  const response = await api.updateById({ ...seckillTime })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); dialogVisible.value = false; fetchData() }
}

async function removeDataById(id: number | string) {
  try {
    await ElMessageBox.confirm('此操作将永久删除该记录, 是否继续?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await api.removeById(id)
    fetchData()
    ElMessage({ type: 'success', message: '删除成功!' })
  } catch { ElMessage({ type: 'info', message: '已取消删除' }) }
}

async function updateStatus(row: any) {
  try {
    await ElMessageBox.confirm('是否要修改该状态?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await api.updateStatus(row.id, row.status)
    ElMessage({ type: 'success', message: '修改成功!' })
  } catch { ElMessage({ type: 'info', message: '取消修改' }) }
}

onMounted(fetchData)
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" @click="add()">添加</el-button>
      <el-button size="small" @click="router.back()" style="margin: 0 10px">返回</el-button>
    </el-card>
    <el-table v-loading="listLoading" :data="list" stripe border style="width: 100%; margin-top: 10px">
      <el-table-column label="序号" width="70" align="center"><template #default="scope">{{ scope.$index + 1 }}</template></el-table-column>
      <el-table-column prop="name" label="场次名称" />
      <el-table-column prop="startTime" label="每日开始时间" />
      <el-table-column prop="endTime" label="每日结束时间" />
      <el-table-column label="启用状态" width="200" align="center">
        <template #default="scope"><el-switch @change="updateStatus(scope.row)" :active-value="1" :inactive-value="0" v-model="scope.row.status" /></template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" />
      <el-table-column label="操作" width="200" align="center">
        <template #default="scope">
          <el-button type="primary" link size="small" @click="edit(scope.row.id)">编辑</el-button>
          <el-button type="danger" link size="small" @click="removeDataById(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-dialog title="添加活动" v-model="dialogVisible" width="40%">
      <el-form label-width="150px" size="small">
        <el-form-item label="秒杀时间段名称："><el-input v-model="seckillTime.name" style="width: 250px" /></el-form-item>
        <el-form-item label="每日开始时间："><el-time-picker v-model="seckillTime.startTime" placeholder="请选择时间" value-format="HH:mm:ss" /></el-form-item>
        <el-form-item label="每日结束时间："><el-time-picker v-model="seckillTime.endTime" placeholder="请选择时间" value-format="HH:mm:ss" /></el-form-item>
        <el-form-item label="是否启用">
          <el-radio-group v-model="seckillTime.status">
            <el-radio :value="1">启用</el-radio>
            <el-radio :value="0">不启用</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false" size="small">取 消</el-button>
        <el-button type="primary" @click="saveOrUpdate()" size="small">确 定</el-button>
      </template>
    </el-dialog>
  </div>
</template>
