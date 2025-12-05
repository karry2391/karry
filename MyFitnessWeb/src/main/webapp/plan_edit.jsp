<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.myfitness.model.Plan" %>
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    Plan plan = (Plan) request.getAttribute("plan");
    boolean isNew = plan == null || plan.getId() == 0;
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title><%= isNew ? "新增" : "编辑" %>计划</title>
    <link rel="stylesheet" href="css/main.css" />
</head>
<body>
<h2><%= isNew ? "新增" : "编辑" %>训练计划</h2>
<% if (error != null) { %>
<div class="error"><%= error %></div>
<% } %>
<form action="plans" method="post">
    <input type="hidden" name="id" value="<%= plan != null ? plan.getId() : 0 %>" />
    <label>名称：<input type="text" name="title" value="<%= plan != null ? plan.getTitle() : "" %>" required></label><br>
    <label>描述：<input type="text" name="description" value="<%= plan != null ? plan.getDescription() : "" %>"></label><br>
    <label>动作列表（每行一个）：<br>
        <textarea name="actions" rows="6" cols="50"><%
            if (plan != null) {
                for (String act : plan.getActions()) {
                    out.println(act);
                }
            }
        %></textarea>
    </label><br>
    <button type="submit">保存</button>
    <a href="plans">返回列表</a>
</form>
</body>
</html>
