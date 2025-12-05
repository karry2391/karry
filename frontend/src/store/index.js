import { defineStore } from 'pinia';
import api from '../utils/api';

export const useDashboardStore = defineStore('dashboard', {
  state: () => ({
    overview: null,
    loading: false
  }),
  actions: {
    async fetchOverview() {
      this.loading = true;
      try {
        const response = await api.get('/analysis/overview');
        this.overview = response.data;
      } finally {
        this.loading = false;
      }
    }
  }
});

export const useNotesStore = defineStore('notes', {
  state: () => ({ notes: [], loading: false }),
  actions: {
    async fetchNotes() {
      this.loading = true;
      try {
        const response = await api.get('/notes');
        this.notes = response.data;
      } finally {
        this.loading = false;
      }
    },
    async createNote(payload) {
      const response = await api.post('/notes', payload);
      this.notes.push(response.data);
    }
  }
});

export const usePomodoroStore = defineStore('pomodoro', {
  state: () => ({ sessions: [], recommendation: null }),
  actions: {
    async fetchSessions() {
      const response = await api.get('/pomodoro/sessions');
      this.sessions = response.data;
    },
    async createSession(payload) {
      const response = await api.post('/pomodoro/sessions', payload);
      this.sessions.push(response.data);
    },
    async fetchRecommendation() {
      const response = await api.get('/pomodoro/recommendation');
      this.recommendation = response.data;
    }
  }
});
