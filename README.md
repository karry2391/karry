# MyFitnessWeb 示例项目

一个基于 JSP/Servlet 的个人健身计划与打卡系统示例。项目包含用户注册登录、训练计划管理、每日训练打卡、历史记录查询、数据统计以及动作库管理等功能，使用内存 DAO 方便本地演示。

## 主要功能
- 用户注册与登录（RegisterServlet / LoginServlet / LogoutServlet）。
- 健身计划 CRUD（PlanServlet，页面 plans.jsp、plan_edit.jsp）。
- 每日训练打卡（CheckinServlet，页面 checkin.jsp）。
- 训练历史记录查询（HistoryServlet，页面 history.jsp）。
- 个人数据统计图表（StatsServlet + stats.jsp 使用 Chart.js）。
- 动作库查看与自定义（ActionServlet，页面 actions.jsp）。

## 快速运行
完整的中文部署与体验步骤详见 [RUNNING.md](RUNNING.md)。若只需最短路径，可按以下三步：
1. 使用支持 Servlet 4 的容器（如 Tomcat 9+）。
2. 执行 `mvn package` 生成 WAR 包，部署到容器。
3. 访问首页后注册/登录即可体验全部功能。

> 如果在校园/离线环境遇到 Maven Central 403，可直接使用随项目附带的阿里云镜像与备用中央仓库配置（已写入 pom.xml），并且资源、编译、打包插件都已显式锁定版本以减少联网请求；插件仓库也同样提供了阿里云镜像，减少解析失败。

> 本示例使用内存存储，便于课堂作业展示；如需持久化，可替换 DAO 层为数据库实现。
