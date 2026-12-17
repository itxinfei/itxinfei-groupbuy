<script setup lang="ts">
/**
 * 作者：心飞为你飞
 * 主页：https://gitee.com/itxinfei
 * 仓库：https://gitee.com/itxinfei/itxinfei-groupbuy
 * 描述：平台属性表单页
 */
import { ref, reactive, watch } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import api from '@/api/product/attr'

defineOptions({ name: 'AttrForm' })
const route = useRoute()
const router = useRouter()

const attr = reactive({ id: '', name: '', inputType: '', selectList: '', attrGroupId: '' })
const saveBtnDisabled = ref(false)

function init() {
  if (route.params.id) {
    fetchDataById(route.params.id as string)
  } else {
    Object.assign(attr, { id: '', name: '', inputType: '', selectList: '', attrGroupId: '' })
    attr.attrGroupId = (route.query.attrGroupId as string) || ''
  }
}

watch(() => route.path, init)

function saveOrUpdate() {
  saveBtnDisabled.value = true
  if (!attr.id) { saveData() } else { updateData() }
}

async function saveData() {
  const response = await api.save({ ...attr })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); router.push({ path: '/product/attr/list/' + attr.attrGroupId }) }
}
async function updateData() {
  const response = await api.updateById({ ...attr })
  if (response.code) { ElMessage({ type: 'success', message: response.message }); router.push({ path: '/product/attr/list/' + attr.attrGroupId }) }
}
function back() { router.push({ path: '/product/attr/list/' + attr.attrGroupId }) }
async function fetchDataById(id: string) { const response = await api.getById(id); Object.assign(attr, response.data) }

onMounted(init)
</script>

<template>
  <div class="app-container">
    <el-form label-width="120px">
      <el-form-item label="属性名称"><el-input v-model="attr.name" /></el-form-item>
      <el-form-item label="属性录入方式">
        <el-radio-group v-model="attr.inputType">
          <el-radio :value="0">手动录入</el-radio>
          <el-radio :value="1">列表中选择</el-radio>
        </el-radio-group>
      </el-form-item>
      <el-form-item label="属性值可选值"><el-input v-model="attr.selectList" type="textarea" :rows="3" /></el-form-item>
      <el-form-item>
        <el-button :disabled="saveBtnDisabled" type="primary" @click="saveOrUpdate">保存</el-button>
        <el-button @click="back">返回</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
