<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：活动表单页
 */
import { ref, reactive, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import api from '@/api/activity/activityInfo'

defineOptions({ name: 'ActivityInfoForm' })
const route = useRoute()
const router = useRouter()

const activityInfo = reactive({ id: '', activityName: '', activityType: 'FULL_REDUCTION', activityDesc: '', startTime: '', endTime: '' })
const saveBtnDisabled = ref(false)

function init() {
  if (route.params.id) {
    fetchDataById(route.params.id as string)
  } else {
    Object.assign(activityInfo, { id: '', activityName: '', activityType: 'FULL_REDUCTION', activityDesc: '', startTime: '', endTime: '' })
  }
}

watch(() => route.path, init)

function saveOrUpdate() {
  saveBtnDisabled.value = true
  if (!activityInfo.id) { saveData() } else { updateData() }
}

async function saveData() {
  const response = await api.save({ ...activityInfo })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); router.push({ path: '/activity/activityInfo/list' }) }
}
async function updateData() {
  const response = await api.updateById({ ...activityInfo })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); router.push({ path: '/activity/activityInfo/list' }) }
}
function back() { router.push({ path: '/activity/activityInfo/list' }) }
async function fetchDataById(id: string) { const response = await api.getById(id); Object.assign(activityInfo, response.data) }

onMounted(init)
</script>

<template>
  <div class="app-container">
    <el-form label-width="120px">
      <el-form-item label="活动名称"><el-input v-model="activityInfo.activityName" /></el-form-item>
      <el-form-item label="活动类型">
        <el-radio-group v-model="activityInfo.activityType">
          <el-radio value="FULL_REDUCTION">满减</el-radio>
          <el-radio value="FULL_DISCOUNT">满量打折</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="活动时间">
        <el-date-picker v-model="activityInfo.startTime" type="date" placeholder="选择开始日期" value-format="YYYY-MM-DD" />
        至
        <el-date-picker v-model="activityInfo.endTime" type="date" placeholder="选择结束日期" value-format="YYYY-MM-DD" />
      </el-form-item>
      <el-form-item label="活动描述"><el-input v-model="activityInfo.activityDesc" type="textarea" :rows="3" /></el-form-item>
      <el-form-item>
        <el-button :disabled="saveBtnDisabled" type="primary" @click="saveOrUpdate">保存</el-button>
        <el-button @click="back">返回</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
