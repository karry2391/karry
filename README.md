# AI 学习平台

本代码仓库提供了一个完整的 AI 驱动学习平台脚手架，后端基于 FastAPI，前端采用 Vue 3（Vite）。代码实现了六大核心模块的代表性接口、服务与界面视图，覆盖系统设计中提出的功能需求。

## 项目概览

平台分为六个主要模块：

1. **智能番茄钟系统** —— 提供可自定义的专注计时器、任务标签管理、学习效率统计，并利用 AI 优化学习时段及休息建议。
2. **智能笔记系统** —— 集成带语法高亮的 Markdown 编辑器、笔记分类与标签、全文搜索功能，以及 AI 总结、思维导图生成、知识点关联与质量评估能力。
3. **AI 错题本** —— 支持 OCR 拍照上传或手动录入错题，按科目/难度分类，生成统计数据，并借助 AI 识别题型、生成解析、推荐相似题、分析薄弱知识点与智能复习提醒。
4. **知识图谱系统** —— 可视化展示知识点网络，维护前置/后续关系，提供学习路径推荐，结合 AI 实现图谱构建、路径规划与掌握度评估。
5. **AI 学习助手** —— 提供智能问答、学习计划生成、个性化建议、学习方法推荐及智能对话练习。
6. **数据分析系统** —— 汇总学习时长、番茄钟完成率、知识掌握度、错题纠正率等指标，辅以 AI 学习效率预测、个性化报告与学习状态识别。

## 仓库结构

```
ai-learning-platform/
├── backend/
│   ├── app/
│   │   ├── api/
│   │   │   ├── endpoints/
│   │   │   │   ├── analysis.py
│   │   │   │   ├── knowledge.py
│   │   │   │   ├── notes.py
│   │   │   │   ├── pomodoro.py
│   │   │   │   ├── questions.py
│   │   │   │   └── users.py
│   │   │   ├── __init__.py
│   │   │   └── router.py
│   │   ├── core/
│   │   │   ├── config.py
│   │   │   ├── database.py
│   │   │   └── security.py
│   │   ├── models/
│   │   │   ├── __init__.py
│   │   │   ├── knowledge.py
│   │   │   ├── note.py
│   │   │   ├── pomodoro.py
│   │   │   └── user.py
│   │   ├── schemas/
│   │   │   ├── __init__.py
│   │   │   ├── analysis.py
│   │   │   ├── knowledge.py
│   │   │   ├── notes.py
│   │   │   ├── pomodoro.py
│   │   │   ├── questions.py
│   │   │   └── users.py
│   │   ├── services/
│   │   │   ├── __init__.py
│   │   │   ├── ai_service.py
│   │   │   ├── analysis_service.py
│   │   │   ├── knowledge_service.py
│   │   │   ├── note_service.py
│   │   │   ├── pomodoro_service.py
│   │   │   └── question_service.py
│   │   └── main.py
│   ├── requirements.txt
│   ├── tests/
│   │   ├── __init__.py
│   │   └── test_health.py
│   └── Dockerfile
├── frontend/
│   ├── package.json
│   ├── public/
│   │   └── index.html
│   ├── src/
│   │   ├── components/
│   │   │   └── StatCard.vue
│   │   ├── router/
│   │   │   └── index.js
│   │   ├── store/
│   │   │   ├── index.js
│   │   │   └── questions.js
│   │   ├── utils/
│   │   │   └── api.js
│   │   ├── views/
│   │   │   ├── App.vue
│   │   │   ├── DashboardView.vue
│   │   │   ├── KnowledgeView.vue
│   │   │   ├── NotesView.vue
│   │   │   ├── PomodoroView.vue
│   │   │   └── QuestionsView.vue
│   │   ├── main.js
│   │   └── styles.css
│   ├── vite.config.js
│   └── Dockerfile
├── docker-compose.yml
├── .env.example
└── docs/
    └── system-design.md
```

## 后端亮点

- **FastAPI 应用**：按领域划分的路由模块，涵盖番茄钟、笔记、错题、知识图谱、分析与用户管理接口。
- **配置与安全**：利用 Pydantic 管理配置、提供 JWT 工具、以及异步 SQLAlchemy 会话，方便后续接入数据库。
- **服务层设计**：异步 Mock 服务模拟多种 AI 能力（推荐、总结、洞察、学习路径、分析），方便替换为真实算法。
- **数据结构**：使用 Pydantic/SQLAlchemy 定义 API 数据契约与模型，后续可拓展为持久化存储。
- **测试示例**：提供异步 HTTPX 用例，验证 API 路由是否正常工作。

### 后端运行步骤

**环境准备**

- Python 3.10 及以上版本
- （可选）[Poetry](https://python-poetry.org/) 或 `pip`

**使用 virtualenv + pip**

```bash
cd backend
python -m venv .venv
source .venv/bin/activate  # Windows 请执行 .venv\\Scripts\\activate
pip install --upgrade pip
pip install -r requirements.txt
cp ../.env.example .env  # 按需修改机密配置
uvicorn app.main:app --reload --host 0.0.0.0 --port 8000
```

交互式 API 文档可通过 `http://localhost:8000/docs` 访问。

**使用 Poetry（可选）**

```bash
cd backend
poetry install
poetry run uvicorn app.main:app --reload
```

## 前端亮点

- **Vue 3 + Vite** 单页应用，集成 Pinia 状态管理、Vue Router 导航与 Axios API 客户端。
- **视图页面**：仪表盘、番茄钟、笔记管理、错题本、知识图谱等核心界面均已接入 API。
- **复用组件**：提供 `StatCard` 等统计卡片组件，用于展示关键指标。

### 前端运行步骤

```bash
cd frontend
npm install
cp .env.example .env  # 如后端部署在其他地址，请调整 VITE_API_BASE_URL
npm run dev -- --host 0.0.0.0 --port 5173
```

随后在浏览器访问 `http://localhost:5173`。

如需指向后端服务，请在 `.env`（或 `.env.local`）中设置 `VITE_API_BASE_URL`，默认值为 `http://localhost:8000/api`。

## 容器化开发

仓库提供了前后端的 Docker 配置。可通过以下命令快速启动完整环境：

```bash
docker-compose up --build
```

启动后，后端服务位于 `http://localhost:8000`，前端服务位于 `http://localhost:5173`。

## 参考文档

- 系统设计蓝图： [docs/system-design.md](docs/system-design.md)
- 项目自查记录： [docs/audit.md](docs/audit.md)
- 运行教程： [docs/run-guide.md](docs/run-guide.md)

## 后续工作建议

- 将内存中的服务实现替换为持久化数据库与后台任务。
- 接入真实的 AI 能力（摘要、推荐、错题解析）与大语言模型服务。
- 扩充自动化测试与 CI 工作流。
