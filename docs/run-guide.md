# 运行教程（本地开发与容器化）

本文档提供从零到可访问界面的完整运行指南，覆盖本地开发方式（后端 + 前端分开运行）以及一键容器化启动。所有步骤均以中文说明，并给出常用验证方法与故障排查提示。

## 1. 前置准备

- 操作系统：macOS / Linux / Windows 均可
- 基础工具：Git、Python 3.10+、Node.js 18+、npm（或 pnpm/yarn）、Docker（可选，用于容器化）
- 克隆代码：
  ```bash
  git clone <your-fork-or-repo-url>
  cd karry
  ```

## 2. 环境变量

仓库提供 `.env.example` 示例。按需复制后修改：
```bash
cp .env.example .env
```

- 对后端生效的变量位于 `backend/.env`（从根目录复制后可继续调整数据库、JWT 等配置）。
- 前端默认从 `.env` 中读取 `VITE_API_BASE_URL`，指向后端地址，通常为 `http://localhost:8000/api`。

## 3. 一键容器化启动（推荐快速体验）

确保已安装 Docker 与 Docker Compose：
```bash
docker-compose up --build
```
- 前端：<http://localhost:5173>
- 后端：<http://localhost:8000>（Swagger 文档 <http://localhost:8000/docs>）

如需停止并清理：
```bash
docker-compose down
```

## 4. 本地运行（开发模式）

### 4.1 启动后端（FastAPI）
```bash
cd backend
python -m venv .venv
source .venv/bin/activate  # Windows 使用 .venv\\Scripts\\activate
pip install --upgrade pip
pip install -r requirements.txt
cp ../.env.example .env  # 可继续编辑 JWT/数据库配置
uvicorn app.main:app --reload --host 0.0.0.0 --port 8000
```
验证：浏览器访问 <http://localhost:8000/docs>，应能看到交互式 API 文档。

### 4.2 启动前端（Vue 3 + Vite）
```bash
cd frontend
npm install
cp .env.example .env  # 若后端非本地或端口不同，请修改 VITE_API_BASE_URL
npm run dev -- --host 0.0.0.0 --port 5173
```
验证：浏览器访问 <http://localhost:5173>，仪表盘、番茄钟、笔记、错题本、知识图谱等页面应能加载。

## 5. 常用验证与健康检查

- 后端健康检查示例（如果已实现）：
  ```bash
  curl http://localhost:8000/health
  ```
- 查看 API 路由：访问 <http://localhost:8000/docs> 或 <http://localhost:8000/redoc>
- 前端联调：在界面操作番茄钟、笔记、错题本模块，确认请求可达后端（可在浏览器网络面板查看）。

## 6. 开发调试提示

- 如果前端跨域或接口地址错误，请检查 `.env` 中的 `VITE_API_BASE_URL` 与后端端口是否一致。
- 如需绑定到内网/局域网访问，前后端启动命令均已通过 `--host 0.0.0.0` 开放监听。
- 端口冲突时，可修改前端 `npm run dev` 后的 `--port` 参数，或调整后端 `--port`。

## 7. 常见问题

| 问题 | 可能原因 | 解决方案 |
| --- | --- | --- |
| 安装依赖失败 | 公司代理/网络限制 | 配置镜像源或离线安装依赖包 |
| 前端接口 404 | API 前缀不一致 | 确认 `VITE_API_BASE_URL` 末尾包含 `/api`（示例：`http://localhost:8000/api`） |
| 无法访问 Swagger | 后端未启动或端口被占用 | 重启 `uvicorn`，或在启动命令中调整端口后重试 |
| Docker 启动缓慢 | 首次构建镜像耗时 | 预先拉取基础镜像，或保持镜像缓存避免重复构建 |

## 8. 后续可选操作

- 为后端添加数据库与迁移工具（如 Alembic），替换当前内存 Mock 存储。
- 在 CI 中增加 `pytest`、前端 `npm test` / `npm run lint`，保证持续集成质量。
- 部署到云主机时，可将环境变量配置在平台提供的 Secret 管理中，并使用 `docker-compose` 或 K8s 编排。

