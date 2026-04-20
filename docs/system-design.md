# AI 学习平台系统设计蓝图

## 1. 概述

AI 学习平台是一套集专注管理、知识整理、智能辅导与学习数据分析于一体的学习助手。系统采用模块化架构：后端使用 FastAPI，前端为现代化 JavaScript 单页应用，同时通过独立的 AI 微服务承担机器学习相关工作负载，可随时扩展到云端部署。

## 2. 架构

### 2.1 整体架构示意

```
+-------------------------+           +--------------------+
|  Web / Mobile Clients   |  <----->  |   Frontend (SPA)   |
+-------------------------+           +--------------------+
             |                                 |
             v                                 v
+-----------------------------------------------------------+
|                 API Gateway / Backend (FastAPI)           |
|  Auth Service | Pomodoro Service | Note Service | AI Core |
|  Question Service | Knowledge Graph | Analytics Service   |
+-----------------------------------------------------------+
             |                                 |
             v                                 v
+-------------------------+           +--------------------+
|  PostgreSQL / Timescale |           |    Redis / MQ      |
+-------------------------+           +--------------------+
             |                                 |
             v                                 v
+-----------------------------------------------------------+
|                    AI/ML Microservices                    |
|  LLM Orchestration | OCR Pipeline | Recommendation Engine |
+-----------------------------------------------------------+
```

### 2.2 后端组件

- **API 层**：按照业务域组织 FastAPI 路由（番茄钟、笔记、错题、知识图谱、分析、AI 助手）。
- **核心工具**：配置管理、安全机制（JWT 与 OAuth2）、数据库会话处理以及 Celery 任务队列集成。
- **模型与模式**：SQLAlchemy 模型映射 PostgreSQL 数据表；Pydantic 模式负责数据校验与序列化。
- **服务层**：封装业务逻辑，通过统一的 `AIService` 接口对接外部 AI 提供方（OpenAI、本地模型等）。
- **任务队列**：利用 Celery 搭配 Redis 或 RabbitMQ 处理耗时任务（OCR、摘要、批量分析）。
- **AI 集成**：预留 LLM、OCR 引擎（Tesseract、PaddleOCR）以及向量数据库（Pinecone、FAISS）等适配器。

### 2.3 前端组件

- **开发框架**：Vue 3 + Vite + TypeScript，保证开发效率与类型安全。
- **状态管理**：采用 Pinia/Vuex 管理番茄钟、笔记、错题、知识图谱、分析、用户等模块状态。
- **路由系统**：Vue Router 并结合角色权限守卫。
- **界面库**：基于 Tailwind CSS 结合 Naive UI/Element Plus 等组件库快速搭建界面。
- **数据可视化**：ECharts / D3.js 用于绘制统计图与知识网络。
- **编辑器**：集成 TipTap/Editor.js 等 Markdown 编辑器，支持语法高亮与导出插件。

## 3. 模块设计

### 3.1 智能番茄钟系统

- **核心实体**：`User`、`Task`、`PomodoroSession`、`FocusStats`。
- **工作流**：
  1. 用户创建带标签的任务并估算所需时间；
  2. 前端番茄钟通过 WebSocket 与后端同步进度；
  3. 会话数据实时写入，系统每日汇总统计结果。
- **AI 能力**：
  - 分析历史专注记录，推断最佳学习时段；
  - 根据过往反馈预测最合适的休息时长。

### 3.2 智能笔记系统

- **核心实体**：`Note`、`Notebook`、`Tag`、`Attachment`、`Summary`、`MindMapNode`。
- **主要特性**：实时 Markdown 编辑、（可选）WebRTC 协同编辑、版本历史追踪。
- **AI 能力**：
  - 使用 Transformer 模型生成笔记摘要；
  - 通过概念抽取与层级聚类构建思维导图；
  - 借助语义向量推荐关联知识点；
  - 根据可读性与覆盖度评估笔记质量。

### 3.3 AI 错题本

- **核心实体**：`Question`、`Subject`、`DifficultyLevel`、`ErrorRecord`、`Solution`、`ReviewSchedule`。
- **工作流**：
  - OCR 流水线：图片上传 → 任务队列 → OCR 微服务 → 结构化文本 → 分类存储；
  - 手动录入界面支持 LaTeX/MathJax；
  - 根据间隔重复算法生成复习计划。
- **AI 能力**：
  - 分类模型识别题型（选择、证明、编程等）；
  - 借助大语言模型生成解析与提示，并进行结果校验；
  - 使用语义检索推荐相似题；
  - 结合贝叶斯知识追踪分析薄弱点；
  - 根据记忆曲线自动推送复习提醒。

### 3.4 知识图谱系统

- **核心实体**：`KnowledgeNode`、`Relation`、`LearningPath`、`MasteryRecord`。
- **主要特性**：力导向图可视化、前置关系维护、推荐学习路径导出。
- **AI 能力**：
  - 从笔记/错题中自动抽取实体构建知识图谱；
  - 利用图算法（最短路径+掌握度约束）规划学习路径；
  - 融合测验成绩与学习时长评估掌握度。

### 3.5 AI 学习助手

- **功能范围**：
  - 面向笔记、错题、知识图谱的上下文问答（RAG 流程）；
  - 基于强化学习生成个性化学习计划；
  - 结合分析指标提供自适应学习建议；
  - （可扩展）语音互动的情景对话练习。

### 3.6 数据分析系统

- **数据仓库**：采用 TimescaleDB 或 ClickHouse 存储聚合学习指标。
- **可视化面板**：灵活配置学习时长、番茄钟完成率、知识掌握度热力图、错题纠正趋势等图表。
- **AI 能力**：
  - 利用 XGBoost/LSTM 等模型预测学习效率；
  - 通过模板引擎生成个性化 PDF 报告；
  - 对生理或效率信号进行聚类，识别学习状态。

## 4. 安全与隐私

- 基于 JWT 的身份认证与刷新机制；
- 针对学生、教师、管理员的角色权限控制；
- OCR 图片与附件存储在安全的对象存储（兼容 S3）；
- 审计日志及符合 GDPR 的数据留存策略。

## 5. 部署策略

- **Docker Compose**：用于本地开发，编排后端、前端、数据库、Redis、Celery 等服务；
- **CI/CD**：流水线执行单元测试、代码规范检查、类型检查并构建镜像；
- **生产部署**：基于 Kubernetes 或 Docker Swarm 实现后端与 AI 微服务的水平扩展；
- **监控体系**：Prometheus、Grafana、ELK 负责可观测性与日志收集。

## 6. 后续增强方向

- 推出移动端（Flutter/React Native）；
- 接入可穿戴设备，实现专注度跟踪；
- 游戏化机制（成就、奖励系统）；
- 支持协作式学习小组，共享知识图谱。

## 7. 参考资料

- FastAPI 官方文档：https://fastapi.tiangolo.com/
- Vue 3 官方文档：https://vuejs.org/
- OpenAI API：https://platform.openai.com/docs/
- Celery 文档：https://docs.celeryq.dev/
