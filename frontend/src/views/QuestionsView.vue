<template>
  <section class="card">
    <h2>AI 错题本</h2>
    <form @submit.prevent="create">
      <input v-model="form.subject" placeholder="学科" required />
      <select v-model="form.difficulty">
        <option>简单</option>
        <option>中等</option>
        <option>困难</option>
      </select>
      <textarea v-model="form.content" placeholder="题目内容" rows="3" required></textarea>
      <textarea v-model="form.answer" placeholder="参考答案" rows="2"></textarea>
      <button type="submit">添加题目</button>
    </form>
    <article v-for="question in questions" :key="question.id" class="card">
      <header>
        <h3>{{ question.subject }} — {{ question.difficulty }}</h3>
        <small>{{ new Date(question.created_at).toLocaleString() }}</small>
      </header>
      <p>{{ question.content }}</p>
      <p v-if="question.answer">答案：{{ question.answer }}</p>
      <button @click="insight(question.id)">生成智能分析</button>
      <div v-if="insights[question.id]">
        <p>{{ insights[question.id].explanation }}</p>
        <p><strong>相似题：</strong> {{ insights[question.id].similar_questions.join('；') }}</p>
        <p><strong>薄弱知识点：</strong> {{ insights[question.id].weak_points.join('、') || '无' }}</p>
      </div>
    </article>
  </section>
</template>

<script setup>
import { reactive, onMounted } from 'vue';
import { storeToRefs } from 'pinia';
import { useQuestionsStore } from '../store/questions';

const store = useQuestionsStore();
const { questions } = storeToRefs(store);
const insights = reactive({});

const form = reactive({
  subject: '',
  difficulty: '中等',
  content: '',
  answer: ''
});

async function create() {
  await store.addQuestion({ ...form });
  form.subject = '';
  form.content = '';
  form.answer = '';
}

async function insight(id) {
  insights[id] = await store.getInsight(id);
}

onMounted(() => {
  store.fetchQuestions();
});
</script>

<style scoped>
form {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 0.75rem;
  margin-bottom: 1.5rem;
}

textarea {
  grid-column: 1 / -1;
}

button {
  background-color: #9333ea;
  color: white;
  border: none;
  padding: 0.6rem 1rem;
  border-radius: 0.5rem;
  cursor: pointer;
}
</style>
