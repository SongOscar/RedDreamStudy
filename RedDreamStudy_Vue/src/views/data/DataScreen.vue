<template>
  <div class="page-container screen">
    <div class="page-header"><span class="page-title">红色研学数据大屏</span></div>
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card><div ref="pieChart" style="width:100%;height:360px"></div></el-card>
      </el-col>
      <el-col :span="12">
        <el-card><div ref="barChart" style="width:100%;height:360px"></div></el-card>
      </el-col>
    </el-row>
    <el-card style="margin-top:20px">
      <template #header>研学热度趋势</template>
      <div ref="lineChart" style="width:100%;height:300px"></div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import { getDashboardStats } from '../../api'

const pieChart = ref(null)
const barChart = ref(null)
const lineChart = ref(null)

onMounted(async () => {
  await nextTick()
  const pie = echarts.init(pieChart.value)
  pie.setOption({
    tooltip: { trigger: 'item' },
    legend: { bottom: 0 },
    series: [{
      type: 'pie', radius: ['40%', '70%'],
      data: [
        { value: 40, name: '革命旧址' }, { value: 30, name: '党史展馆' },
        { value: 20, name: '红色乡村' }, { value: 10, name: '纪念场馆' }
      ],
      emphasis: { itemStyle: { shadowBlur: 10 } }
    }]
  })

  const bar = echarts.init(barChart.value)
  bar.setOption({
    tooltip: { trigger: 'axis' },
    xAxis: { data: ['延安', '井冈山', '西柏坡', '南湖', '遵义', '韶山'] },
    yAxis: {},
    series: [{ type: 'bar', data: [320, 280, 200, 190, 170, 310], itemStyle: { color: '#c62828' } }]
  })

  const line = echarts.init(lineChart.value)
  line.setOption({
    tooltip: { trigger: 'axis' },
    xAxis: { data: ['1月', '2月', '3月', '4月', '5月', '6月', '7月', '8月'] },
    yAxis: {},
    series: [
      { name: '研学人次', type: 'line', data: [800, 1200, 2000, 2400, 1800, 3200, 4500, 3800], smooth: true },
      { name: '党建团建', type: 'line', data: [400, 600, 900, 1100, 950, 1400, 2000, 1700], smooth: true }
    ]
  })
})
</script>

<style scoped>
.screen h3 { color: #b71c1c; margin-bottom: 16px; font-size: 18px; }
</style>
