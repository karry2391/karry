<template>
  <div class="stat-card">
    <h3>{{ title }}</h3>
    <p><slot /></p>
  </div>
</template>

<script setup>
defineProps({
  title: {
    type: String,
    required: true
  }
});
</script>

<style scoped>
.stat-card {
  background: white;
  padding: 1rem;
  border-radius: 0.75rem;
  box-shadow: 0 8px 24px rgba(15, 23, 42, 0.08);
}

h3 {
  margin-top: 0;
}
</style>
