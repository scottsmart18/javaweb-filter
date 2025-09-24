<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<html>

<head>
    <title>Tile</title>
</head>
<body>
<h1>当前在线人数为：<%=request.getSession().getServletContext().getAttribute("onlineCount")%></h1>



</body>
</html>