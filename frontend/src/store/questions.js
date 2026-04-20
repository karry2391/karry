import { defineStore } from 'pinia';
import api from '../utils/api';

export const useQuestionsStore = defineStore('questions', {
  state: () => ({ questions: [] }),
  actions: {
    async fetchQuestions() {
      const response = await api.get('/questions');
      this.questions = response.data;
    },
    async addQuestion(payload) {
      const response = await api.post('/questions', payload);
      this.questions.push(response.data);
    },
    async getInsight(id) {
      const response = await api.get(`/questions/${id}/insight`);
      return response.data;
    }
  }
});
