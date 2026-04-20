<template>
  <main>
    <h1>AI 学习平台</h1>
    <nav>
      <RouterLink to="/">数据总览</RouterLink>
      <RouterLink to="/pomodoro">番茄钟</RouterLink>
      <RouterLink to="/notes">智能笔记</RouterLink>
      <RouterLink to="/questions">AI 错题本</RouterLink>
      <RouterLink to="/knowledge">知识图谱</RouterLink>
    </nav>
    <RouterView />
  </main>
</template>

<script setup>
</script>

<style scoped>
nav a {
  text-decoration: none;
  font-weight: 600;
}
</style>
