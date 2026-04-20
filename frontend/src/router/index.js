import { createRouter, createWebHistory } from 'vue-router';

import DashboardView from '../views/DashboardView.vue';
import NotesView from '../views/NotesView.vue';
import PomodoroView from '../views/PomodoroView.vue';
import QuestionsView from '../views/QuestionsView.vue';
import KnowledgeView from '../views/KnowledgeView.vue';

const routes = [
  { path: '/', name: 'dashboard', component: DashboardView },
  { path: '/notes', name: 'notes', component: NotesView },
  { path: '/pomodoro', name: 'pomodoro', component: PomodoroView },
  { path: '/questions', name: 'questions', component: QuestionsView },
  { path: '/knowledge', name: 'knowledge', component: KnowledgeView }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

export default router;
