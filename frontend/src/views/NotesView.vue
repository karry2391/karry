<template>
  <section class="card">
    <h2>智能笔记</h2>
    <form @submit.prevent="create">
      <input v-model="form.title" placeholder="笔记标题" required />
      <textarea v-model="form.content" placeholder="Markdown 内容" rows="4" required></textarea>
      <input v-model="form.tags" placeholder="标签（逗号分隔）" />
      <button type="submit">保存笔记</button>
    </form>
    <article v-for="note in notes" :key="note.id" class="card">
      <header>
        <h3>{{ note.title }}</h3>
        <small>{{ new Date(note.created_at).toLocaleString() }}</small>
      </header>
      <p>{{ note.content }}</p>
      <p v-if="note.tags.length">标签：{{ note.tags.join('、') }}</p>
      <button @click="summarize(note.id)">生成智能摘要</button>
      <p v-if="summaries[note.id]">{{ summaries[note.id].summary }}（评分 {{ summaries[note.id].quality_score }}）</p>
    </article>
  </section>
</template>

<script setup>
import { reactive, onMounted } from 'vue';
import { storeToRefs } from 'pinia';
import { useNotesStore } from '../store';
import api from '../utils/api';

const store = useNotesStore();
const { notes } = storeToRefs(store);

const form = reactive({
  title: '',
  content: '',
  tags: ''
});

const summaries = reactive({});

async function create() {
  await store.createNote({
    title: form.title,
    content: form.content,
    tags: form.tags ? form.tags.split(',').map(tag => tag.trim()) : []
  });
  form.title = '';
  form.content = '';
  form.tags = '';
}

async function summarize(id) {
  const response = await api.get(`/notes/${id}/summary`);
  summaries[id] = response.data;
}

onMounted(() => {
  store.fetchNotes();
});
</script>

<style scoped>
form {
  display: flex;
  flex-direction: column;
  gap: 0.75rem;
  margin-bottom: 2rem;
}

textarea {
  resize: vertical;
}

button {
  align-self: flex-start;
  background-color: #f97316;
  color: white;
  border: none;
  padding: 0.4rem 0.8rem;
  border-radius: 0.4rem;
  cursor: pointer;
}
</style>
