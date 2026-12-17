<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：秒杀活动列表页
 */
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import api from '@/api/activity/seckill'

defineOptions({ name: 'SeckillList' })
const router = useRouter()

const list = ref<any[]>([])
const listLoading = ref(true)
const total = ref(0)
const page = ref(1)
const limit = ref(10)
const searchObj = reactive<Record<string, any>>({})
const dialogVisible = ref(false)
const saveBtnDisabled = ref(false)
const seckill = reactive({ id: '', title: '', startTime: '', endTime: '', status: 1 })

function changeSize(size: number) { limit.value = size; fetchData(1) }

async function fetchData(p = 1) {
  page.value = p
  listLoading.value = true
  try {
    const response = await api.getPageList(page.value, limit.value, searchObj)
    list.value = response.data.records
    total.value = response.data.total
  } finally { listLoading.value = false }
}

function addTimeList() { router.push({ path: '/activity/seckill/timeList' }) }
function selectTime(row: any) { router.push({ path: '/activity/seckill/selectTimeList', query: { seckillId: row.id } }) }

function add() { dialogVisible.value = true; Object.assign(seckill, { id: '', title: '', startTime: '', endTime: '', status: 1 }) }

async function edit(id: number | string) {
  dialogVisible.value = true
  const response = await api.getById(id)
  Object.assign(seckill, response.data)
}

function saveOrUpdate() {
  saveBtnDisabled.value = true
  if (!seckill.id) { saveData() } else { updateData() }
}

async function saveData() {
  const response = await api.save({ ...seckill })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); dialogVisible.value = false; fetchData(1) }
}
async function updateData() {
  const response = await api.updateById({ ...seckill })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); dialogVisible.value = false; fetchData(1) }
}

async function removeDataById(id: number | string) {
  try {
    await ElMessageBox.confirm('此操作将永久删除该记录, 是否继续?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await api.removeById(id)
    fetchData(page.value)
    ElMessage({ type: 'success', message: '删除成功!' })
  } catch { ElMessage({ type: 'info', message: '已取消删除' }) }
}

async function updateStatus(row: any) {
  try {
    await ElMessageBox.confirm('是否要修改该状态?', '提示', { confirmButtonText: '确定', cancelButtonText: '取消', type: 'warning' })
    await api.updateStatus(row.id, row.status)
    ElMessage({ type: 'success', message: '修改成功!' })
  } catch {
    ElMessage({ type: 'info', message: '取消修改' })
    fetchData()
  }
}

onMounted(() => fetchData())
</script>

<template>
  <div class="app-container">
    <el-card class="operate-container" shadow="never">
      <i style="margin-top: 5px">数据列表</i>
      <el-button size="small" @click="add()">添加</el-button>
      <el-button size="small" @click="addTimeList()" style="margin: 0 10px">秒杀时间段列表</el-button>
    </el-card>
    <el-table v-loading="listLoading" :data="list" stripe border style="width: 100%; margin-top: 10px">
      <el-table-column label="序号" width="70" align="center">
        <template #default="scope">{{ (page - 1) * limit + scope.$index + 1 }}</template>
      </el-table-column>
      <el-table-column prop="title" label="活动标题" />
      <el-table-column prop="startTime" label="开始日期" />
      <el-table-column prop="endTime" label="结束日期" />
      <el-table-column label="上线/下线" width="200" align="center">
        <template #default="scope">
          <el-switch @change="updateStatus(scope.row)" :active-value="1" :inactive-value="0" v-model="scope.row.status" />
        </template>
      </el-table-column>
      <el-table-column prop="createTime" label="创建时间" />
      <el-table-column label="操作" width="200" align="center">
        <template #default="scope">
          <el-button type="primary" link size="small" @click="selectTime(scope.row)">设置商品</el-button>
          <el-button type="primary" link size="small" @click="edit(scope.row.id)">编辑</el-button>
          <el-button type="danger" link size="small" @click="removeDataById(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination :current-page="page" :total="total" :page-size="limit" :page-sizes="[5, 10, 20, 30, 40, 50, 100]" style="padding: 30px 0; text-align: center" layout="sizes, prev, pager, next, jumper, total" @current-change="fetchData" @size-change="changeSize" />
    <el-dialog title="添加活动" v-model="dialogVisible" width="40%">
      <el-form label-width="150px" size="small">
        <el-form-item label="活动标题："><el-input v-model="seckill.title" style="width: 250px" /></el-form-item>
        <el-form-item label="开始时间：">
          <el-date-picker v-model="seckill.startTime" type="date" placeholder="请选择时间" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="结束时间：">
          <el-date-picker v-model="seckill.endTime" type="date" placeholder="请选择时间" value-format="YYYY-MM-DD" />
        </el-form-item>
        <el-form-item label="上线/下线">
          <el-radio-group v-model="seckill.status">
            <el-radio :value="1">上线</el-radio>
            <el-radio :value="0">下线</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item>
          <el-button @click="dialogVisible = false" size="small">取 消</el-button>
          <el-button type="primary" @click="saveOrUpdate()" size="small">确 定</el-button>
        </el-form-item>
      </el-form>
    </el-dialog>
  </div>
</template>
