<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.myfitness.model.Plan" %>
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    List<Plan> plans = (List<Plan>) request.getAttribute("plans");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>训练计划</title>
    <link rel="stylesheet" href="css/main.css" />
</head>
<body>
<header><h2>我的训练计划</h2><a href="index.jsp">返回首页</a></header>
<a class="button" href="plans?id=0">新增计划</a>
<table>
    <tr><th>名称</th><th>描述</th><th>动作</th><th>操作</th></tr>
    <% if (plans != null) { for (Plan plan : plans) { %>
    <tr>
        <td><%= plan.getTitle() %></td>
        <td><%= plan.getDescription() %></td>
        <td><ul><% for(String act : plan.getActions()) { %><li><%= act %></li><% } %></ul></td>
        <td>
            <a href="plans?id=<%= plan.getId() %>">编辑</a>
            <form action="plans" method="post" style="display:inline">
                <input type="hidden" name="action" value="delete" />
                <input type="hidden" name="id" value="<%= plan.getId() %>" />
                <button type="submit">删除</button>
            </form>
        </td>
    </tr>
    <% } } %>
</table>
</body>
</html>
