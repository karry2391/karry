<template>
  <section class="card">
    <h2>知识图谱</h2>
    <form @submit.prevent="create">
      <input v-model="form.name" placeholder="知识点名称" required />
      <textarea v-model="form.description" placeholder="知识点描述" rows="2" required></textarea>
      <input v-model="form.prerequisites" placeholder="前置知识点编号（逗号分隔）" />
      <button type="submit">添加知识点</button>
    </form>
    <ul>
      <li v-for="node in nodes" :key="node.id">
        <strong>{{ node.name }}</strong> — {{ node.description }}
        <span v-if="node.prerequisites.length"> | 前置知识点：{{ node.prerequisites.join('、') }}</span>
      </li>
    </ul>
    <div class="card" v-if="path">
      <h3>推荐学习路径</h3>
      <p>{{ path.path.join(' → ') }}</p>
      <p>{{ path.recommendation }}</p>
    </div>
  </section>
</template>

<script setup>
import { reactive, ref, onMounted } from 'vue';
import api from '../utils/api';

const nodes = ref([]);
const path = ref(null);

const form = reactive({
  name: '',
  description: '',
  prerequisites: ''
});

async function fetchNodes() {
  const response = await api.get('/knowledge/nodes');
  nodes.value = response.data;
}

async function fetchPath() {
  const response = await api.get('/knowledge/paths');
  path.value = response.data;
}

async function create() {
  await api.post('/knowledge/nodes', {
    name: form.name,
    description: form.description,
    prerequisites: form.prerequisites
      ? form.prerequisites.split(',').map(id => Number(id.trim())).filter(Boolean)
      : []
  });
  form.name = '';
  form.description = '';
  form.prerequisites = '';
  await fetchNodes();
  await fetchPath();
}

onMounted(async () => {
  await fetchNodes();
  await fetchPath();
});
</script>

<style scoped>
form {
  display: flex;
  flex-direction: column;
  gap: 0.75rem;
  margin-bottom: 1.5rem;
}

button {
  align-self: flex-start;
  background-color: #0ea5e9;
  color: white;
  border: none;
  padding: 0.5rem 1rem;
  border-radius: 0.5rem;
  cursor: pointer;
}
</style>
