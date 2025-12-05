<%@ page contentType="text/html; charset=UTF-8" %>
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>我的健身主页</title>
    <link rel="stylesheet" href="css/main.css" />
</head>
<body>
<header>
    <h1>欢迎，<%= username %></h1>
    <nav>
        <a href="plans">训练计划</a>
        <a href="checkin">每日打卡</a>
        <a href="history">历史记录</a>
        <a href="stats.jsp">数据统计</a>
        <a href="actions">动作库</a>
        <a href="logout">退出</a>
    </nav>
</header>
<section>
    <p>在这里快速跳转到各功能页面，保持你的训练连贯性。</p>
</section>
</body>
</html>
