<script setup>
import { onMounted, reactive, ref } from 'vue'
import axios from 'axios'

const api = axios.create({
  baseURL: 'http://localhost:8080/api'
})

const stats = reactive({
  fieldCount: 0,
  totalFieldArea: 0,
  batchCount: 0,
  totalSilkwormCount: 0,
  feedingCount: 0,
  totalLeafWeight: 0
})

const fields = ref([])
const batches = ref([])
const feedings = ref([])
const alerts = ref([])

const fieldForm = reactive({ name: '', location: '', area: 1 })
const batchForm = reactive({ roomName: '', stage: '一龄', count: 1 })
const feedingForm = reactive({ batchId: '', feedDate: '', leafWeight: 1 })

const stages = ['一龄', '二龄', '三龄', '四龄', '五龄']

const loadAll = async () => {
  const [fieldRes, batchRes, feedingRes, statRes, alertRes] = await Promise.all([
    api.get('/fields'),
    api.get('/batches'),
    api.get('/feedings'),
    api.get('/stats'),
    api.get('/alerts')
  ])

  fields.value = fieldRes.data
  batches.value = batchRes.data
  feedings.value = feedingRes.data
  Object.assign(stats, statRes.data)
  alerts.value = alertRes.data
}

const addField = async () => {
  await api.post('/fields', {
    ...fieldForm,
    area: Number(fieldForm.area)
  })
  fieldForm.name = ''
  fieldForm.location = ''
  fieldForm.area = 1
  await loadAll()
}

const addBatch = async () => {
  await api.post('/batches', {
    ...batchForm,
    count: Number(batchForm.count)
  })
  batchForm.roomName = ''
  batchForm.stage = '一龄'
  batchForm.count = 1
  await loadAll()
}

const addFeeding = async () => {
  await api.post('/feedings', {
    ...feedingForm,
    batchId: Number(feedingForm.batchId),
    leafWeight: Number(feedingForm.leafWeight)
  })
  feedingForm.batchId = ''
  feedingForm.feedDate = ''
  feedingForm.leafWeight = 1
  await loadAll()
}

onMounted(loadAll)
</script>

<template>
  <h1>桑蚕管理系统（轻量版）</h1>

  <div v-if="alerts.length > 0" class="panel alerts-panel">
    <h3>⚠️ 预警信息</h3>
    <div v-for="alert in alerts" :key="alert.id" 
         :class="['alert-item', alert.level === '严重' ? 'alert-danger' : 'alert-warning']">
      <div class="alert-header">
        <span class="alert-type">{{ alert.type }}</span>
        <span :class="['alert-level', alert.level === '严重' ? 'level-danger' : 'level-warning']">
          {{ alert.level }}
        </span>
      </div>
      <div class="alert-message">{{ alert.message }}</div>
      <div class="alert-batch">关联批次：{{ alert.batchInfo }}</div>
      <div class="alert-detail">{{ alert.detail }}</div>
    </div>
  </div>

  <div class="panel grid">
    <div>桑园数量：{{ stats.fieldCount }}</div>
    <div>桑园总面积：{{ stats.totalFieldArea }} 亩</div>
    <div>蚕批次数量：{{ stats.batchCount }}</div>
    <div>在养蚕总数：{{ stats.totalSilkwormCount }} 只</div>
    <div>喂养记录数：{{ stats.feedingCount }}</div>
    <div>桑叶总消耗：{{ stats.totalLeafWeight }} kg</div>
  </div>

  <div class="panel">
    <h3>新增桑园</h3>
    <input v-model="fieldForm.name" placeholder="桑园名称" />
    <input v-model="fieldForm.location" placeholder="位置" />
    <input v-model="fieldForm.area" type="number" min="0.1" step="0.1" placeholder="面积" />
    <button @click="addField">保存</button>

    <table>
      <thead>
        <tr><th>ID</th><th>名称</th><th>位置</th><th>面积(亩)</th></tr>
      </thead>
      <tbody>
        <tr v-for="item in fields" :key="item.id">
          <td>{{ item.id }}</td><td>{{ item.name }}</td><td>{{ item.location }}</td><td>{{ item.area }}</td>
        </tr>
      </tbody>
    </table>
  </div>

  <div class="panel">
    <h3>新增蚕批次</h3>
    <input v-model="batchForm.roomName" placeholder="蚕室" />
    <select v-model="batchForm.stage">
      <option v-for="stage in stages" :key="stage" :value="stage">{{ stage }}</option>
    </select>
    <input v-model="batchForm.count" type="number" min="1" placeholder="数量" />
    <button @click="addBatch">保存</button>

    <table>
      <thead>
        <tr><th>ID</th><th>蚕室</th><th>龄期</th><th>数量</th></tr>
      </thead>
      <tbody>
        <tr v-for="item in batches" :key="item.id">
          <td>{{ item.id }}</td><td>{{ item.roomName }}</td><td>{{ item.stage }}</td><td>{{ item.count }}</td>
        </tr>
      </tbody>
    </table>
  </div>

  <div class="panel">
    <h3>新增喂养记录</h3>
    <select v-model="feedingForm.batchId">
      <option value="">选择批次</option>
      <option v-for="item in batches" :key="item.id" :value="item.id">
        {{ item.id }} - {{ item.roomName }}
      </option>
    </select>
    <input v-model="feedingForm.feedDate" type="date" />
    <input v-model="feedingForm.leafWeight" type="number" min="0.1" step="0.1" placeholder="桑叶重量kg" />
    <button @click="addFeeding">保存</button>

    <table>
      <thead>
        <tr><th>ID</th><th>批次ID</th><th>日期</th><th>桑叶用量(kg)</th></tr>
      </thead>
      <tbody>
        <tr v-for="item in feedings" :key="item.id">
          <td>{{ item.id }}</td><td>{{ item.batchId }}</td><td>{{ item.feedDate }}</td><td>{{ item.leafWeight }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>
