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
    <title>数据统计</title>
    <link rel="stylesheet" href="css/main.css" />
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
</head>
<body>
<h2>个人训练数据</h2>
<canvas id="chart" width="400" height="200"></canvas>
<script>
    fetch('stats')
        .then(resp => resp.json())
        .then(data => {
            const ctx = document.getElementById('chart').getContext('2d');
            new Chart(ctx, {
                type: 'bar',
                data: {
                    labels: ['打卡次数', '总时长(分钟)', '动作数量'],
                    datasets: [{
                        label: '训练概览',
                        data: [data.totalCheckins, data.totalMinutes, data.totalActions],
                        backgroundColor: ['#4caf50', '#2196f3', '#ff9800']
                    }]
                }
            });
        });
</script>
</body>
</html>
