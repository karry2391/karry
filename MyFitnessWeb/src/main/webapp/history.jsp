<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.myfitness.model.CheckinRecord" %>
<%
    String username = (String) session.getAttribute("username");
    if (username == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    List<CheckinRecord> records = (List<CheckinRecord>) request.getAttribute("records");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>训练记录</title>
    <link rel="stylesheet" href="css/main.css" />
</head>
<body>
<h2>训练记录</h2>
<form method="get" action="history">
    <label>起始日期：<input type="date" name="from" value="<%= request.getAttribute("from") %>"></label>
    <label>结束日期：<input type="date" name="to" value="<%= request.getAttribute("to") %>"></label>
    <button type="submit">查询</button>
</form>
<table>
    <tr><th>日期</th><th>时长(分钟)</th><th>动作</th></tr>
    <% if (records != null) { for (CheckinRecord r : records) { %>
    <tr>
        <td><%= r.getDate() %></td>
        <td><%= r.getTotalMinutes() %></td>
        <td><ul>
            <% for (CheckinRecord.PerformedAction pa : r.getPerformedActions()) { %>
                <li><%= pa.getName() %> - <%= pa.getSets() %> 组 x <%= pa.getReps() %> 次 @ <%= pa.getWeight() %>kg</li>
            <% } %>
        </ul></td>
    </tr>
    <% } } %>
</table>
</body>
</html>
