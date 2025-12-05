# MyFitnessWeb 运行教程

本指南以中文介绍如何在本地构建并运行基于 JSP/Servlet 的 MyFitnessWeb 项目，涵盖环境准备、构建、部署和体验步骤。

## 环境要求
- JDK 8 或更高版本（建议 8/11）。
- Maven 3.8+（项目已在 `pom.xml` 内锁定编译、资源、打包插件版本）。
- Servlet 4 兼容的应用服务器，例如 Tomcat 9+（默认示例使用 8080 端口）。
- 推荐现代浏览器访问（Chrome/Edge/Firefox）。

> 项目使用内存 DAO，重启后数据会清空，适合课堂演示。如果需要持久化，请自行替换 DAO 层为数据库实现。

## 获取代码
```bash
git clone <你的仓库地址>
cd karry/MyFitnessWeb
```

## 构建 WAR 包
1. 如果处于校园或受限网络，已在 `pom.xml` 内配置了阿里云与中央的并行仓库，可直接使用；如仍有 403，可在 Maven 的 `settings.xml` 再次声明镜像。
2. 执行构建（可省略测试）：
   ```bash
   mvn clean package -DskipTests
   ```
3. 构建完成后生成 `target/myfitness.war`，最终包名由 `finalName` 设置为 `myfitness`。

## 部署到 Tomcat
1. 将 `target/myfitness.war` 拷贝到 Tomcat 的 `webapps/` 目录。
2. 启动 Tomcat：
   ```bash
   <TOMCAT_HOME>/bin/startup.sh   # Linux/macOS
   <TOMCAT_HOME>\bin\startup.bat # Windows
   ```
3. 首次启动会自动解压 WAR，浏览器访问：
   ````
   http://localhost:8080/myfitness/
   ````

## 首次体验流程（示例）
1. 打开首页后点击“注册”创建账号（用户数据保存在内存中）。
2. 登录后依次体验：
   - 在“计划”页新增/编辑一周健身计划。
   - 在“每日打卡”页填写动作、组数、次数、重量并提交。
   - 在“历史”页按日期查看过去打卡记录。
   - 在“统计”页查看柱状图统计（训练次数、时长等）。
   - 在“动作库”页查看或新增动作，创建计划时可直接选用。

## 常见问题
- **Maven 下载 403/超时**：已在 `pom.xml` 内声明阿里云镜像与中央兜底；若依然失败，可在 `~/.m2/settings.xml` 中配置公司/校园代理或额外镜像。
- **端口占用**：修改 Tomcat `conf/server.xml` 的 `<Connector port="8080" />`，并以新端口访问。
- **数据丢失**：内存 DAO 设计使然，重启服务器后请重新注册并创建数据。

## IDE 快速运行
- IntelliJ IDEA / Spring Tool Suite 可直接以 Maven 项目导入 `MyFitnessWeb`，使用 **Run/Debug Configurations → Tomcat Server** 将 `myfitness.war` 部署为 exploded 或 war 包运行。

祝使用愉快！
