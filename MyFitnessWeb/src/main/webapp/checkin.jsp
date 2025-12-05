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
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>每日打卡</title>
    <link rel="stylesheet" href="css/main.css" />
    <script>
        function addRow() {
            const container = document.getElementById('actionRows');
            const row = document.createElement('div');
            row.innerHTML = document.getElementById('template').innerHTML;
            container.appendChild(row);
        }
    </script>
</head>
<body>
<h2>填写今日训练</h2>
<% if (error != null) { %>
<div class="error"><%= error %></div>
<% } %>
<form action="checkin" method="post">
    <label>日期：<input type="date" name="date" value="<%= java.time.LocalDate.now() %>" required></label><br>
    <div id="actionRows">
        <div>
            <select name="actionName">
                <% for (Action action : actions) { %>
                    <option value="<%= action.getName() %>"><%= action.getName() %> - <%= action.getTargetMuscle() %></option>
                <% } %>
            </select>
            组数：<input type="number" name="sets" value="3" min="1" />
            次数：<input type="number" name="reps" value="10" min="1" />
            重量(kg)：<input type="number" step="0.5" name="weight" value="0" />
        </div>
    </div>
    <button type="button" onclick="addRow()">添加动作</button><br>
    <label>总训练时长(分钟)：<input type="number" name="minutes" value="60" min="1" required></label><br>
    <button type="submit">提交打卡</button>
</form>
<div id="template" style="display:none">
    <div>
        <select name="actionName">
            <% for (Action action : actions) { %>
                <option value="<%= action.getName() %>"><%= action.getName() %> - <%= action.getTargetMuscle() %></option>
            <% } %>
        </select>
        组数：<input type="number" name="sets" value="3" min="1" />
        次数：<input type="number" name="reps" value="10" min="1" />
        重量(kg)：<input type="number" step="0.5" name="weight" value="0" />
    </div>
</div>
</body>
</html>
