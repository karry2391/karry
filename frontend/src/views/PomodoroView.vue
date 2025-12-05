<template>
  <section class="card">
    <h2>番茄钟记录</h2>
    <form @submit.prevent="create">
      <input v-model="form.task_name" placeholder="任务名称" required />
      <input v-model.number="form.focus_minutes" type="number" min="5" placeholder="专注时长（分钟）" required />
      <input v-model.number="form.break_minutes" type="number" min="1" placeholder="休息时长（分钟）" required />
      <input v-model="form.tag" placeholder="标签" />
      <button type="submit">添加记录</button>
    </form>
    <ul>
      <li v-for="session in sessions" :key="session.id">
        <strong>{{ session.task_name }}</strong> — {{ session.focus_minutes }} 分钟专注 / {{ session.break_minutes }} 分钟休息
      </li>
    </ul>
    <div class="card" v-if="recommendation">
      <h3>推荐专注节奏</h3>
      <p>{{ recommendation.optimal_focus_minutes }} 分钟专注 / {{ recommendation.optimal_break_minutes }} 分钟休息</p>
      <p>{{ recommendation.message }}</p>
    </div>
  </section>
</template>

<script setup>
import { reactive, onMounted } from 'vue';
import { storeToRefs } from 'pinia';
import { usePomodoroStore } from '../store';

const store = usePomodoroStore();
const { sessions, recommendation } = storeToRefs(store);

const form = reactive({
  task_name: '',
  focus_minutes: 25,
  break_minutes: 5,
  tag: ''
});

async function create() {
  await store.createSession({
    task_name: form.task_name,
    focus_minutes: form.focus_minutes,
    break_minutes: form.break_minutes,
    tag: form.tag
  });
  await store.fetchRecommendation();
  form.task_name = '';
  form.tag = '';
}

onMounted(async () => {
  await store.fetchSessions();
  await store.fetchRecommendation();
});
</script>

<style scoped>
form {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
  gap: 0.75rem;
  margin-bottom: 1rem;
}

button {
  background-color: #10b981;
  color: white;
  border: none;
  padding: 0.6rem 1rem;
  border-radius: 0.5rem;
  cursor: pointer;
}
</style>
