<template>
  <section class="card">
    <header>
      <h2>学习总览</h2>
      <button @click="refresh" :disabled="loading">刷新数据</button>
    </header>
    <div v-if="loading">正在加载数据…</div>
    <div v-else-if="overview">
      <div class="stats">
        <StatCard title="专注时长（分钟）">{{ overview.total_focus_minutes }}</StatCard>
        <StatCard title="番茄钟完成率">{{ (overview.pomodoro_completion_rate * 100).toFixed(0) }}%</StatCard>
        <StatCard title="效率预测">{{ (overview.forecasted_efficiency * 100).toFixed(0) }}% — {{ overview.status }}</StatCard>
      </div>
      <div>
        <h3>掌握度分布</h3>
        <ul>
          <li v-for="(score, subject) in overview.mastery_distribution" :key="subject">
            {{ subject }}：{{ (score * 100).toFixed(0) }}%
          </li>
        </ul>
      </div>
    </div>
    <div v-else>
      <p>暂无分析数据，请先开始专注任务。</p>
    </div>
  </section>
</template>

<script setup>
import { onMounted } from 'vue';
import { storeToRefs } from 'pinia';
import { useDashboardStore } from '../store';
import StatCard from '../components/StatCard.vue';

const store = useDashboardStore();
const { overview, loading } = storeToRefs(store);

function refresh() {
  store.fetchOverview();
}

onMounted(refresh);
</script>

<style scoped>
header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.stats {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
  gap: 1rem;
  margin-bottom: 1.5rem;
}

button {
  padding: 0.4rem 0.8rem;
  border: none;
  background-color: #2563eb;
  color: white;
  border-radius: 0.4rem;
  cursor: pointer;
}

button:disabled {
  background-color: #9ca3af;
  cursor: not-allowed;
}
</style>
