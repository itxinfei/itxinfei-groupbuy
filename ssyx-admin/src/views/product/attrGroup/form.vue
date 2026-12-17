<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：平台属性分组表单页
 */
import { ref, reactive, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import api from '@/api/product/attrGroup'

defineOptions({ name: 'AttrGroupForm' })
const route = useRoute()
const router = useRouter()

const attrGroup = reactive({ id: '', name: '', sort: '', remark: '' })
const saveBtnDisabled = ref(false)

function init() {
  if (route.params.id) {
    fetchDataById(route.params.id as string)
  } else {
    Object.assign(attrGroup, { id: '', name: '', sort: '', remark: '' })
  }
}

watch(() => route.path, init)

function saveOrUpdate() {
  saveBtnDisabled.value = true
  if (!attrGroup.id) { saveData() } else { updateData() }
}

async function saveData() {
  const response = await api.save({ ...attrGroup })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); router.push({ path: '/product/attrGroup/list' }) }
}
async function updateData() {
  const response = await api.updateById({ ...attrGroup })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); router.push({ path: '/product/attrGroup/list' }) }
}
function back() { router.push({ path: '/product/attrGroup/list' }) }
async function fetchDataById(id: string) { const response = await api.getById(id); Object.assign(attrGroup, response.data) }

onMounted(init)
</script>

<template>
  <div class="app-container">
    <el-form label-width="120px">
      <el-form-item label="组名"><el-input v-model="attrGroup.name" /></el-form-item>
      <el-form-item label="排序"><el-input v-model="attrGroup.sort" /></el-form-item>
      <el-form-item label="备注"><el-input v-model="attrGroup.remark" /></el-form-item>
      <el-form-item>
        <el-button :disabled="saveBtnDisabled" type="primary" @click="saveOrUpdate">保存</el-button>
        <el-button @click="back">返回</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
