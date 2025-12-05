<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.myfitness.model.Action" %>
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    List<Action> actions = (List<Action>) request.getAttribute("actions");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>动作库</title>
    <link rel="stylesheet" href="css/main.css" />
</head>
<body>
<h2>动作库</h2>
<table>
    <tr><th>名称</th><th>目标肌群</th><th>描述</th></tr>
    <% if (actions != null) { for (Action a : actions) { %>
    <tr>
        <td><%= a.getName() %></td>
        <td><%= a.getTargetMuscle() %></td>
        <td><%= a.getDescription() %></td>
    </tr>
    <% } } %>
</table>
<h3>新增自定义动作</h3>
<form action="actions" method="post">
    <label>名称：<input type="text" name="name" required></label><br>
    <label>目标肌群：<input type="text" name="target" required></label><br>
    <label>描述：<input type="text" name="description"></label><br>
    <button type="submit">添加</button>
</form>
</body>
</html>
