<%--
  Created by IntelliJ IDEA.
  User: MrZhang
  Date: 周六 2025-9-27
  Time: 11:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>登录成功</title>
</head>
<body>
    <h2>欢迎 <%= request.getAttribute("username") %>!</h2>
    <p>登录时间：<%= new java.util.Date() %></p>
</body>
</html>