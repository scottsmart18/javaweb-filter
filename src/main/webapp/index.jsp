<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*" %>
<html>

<head>
    <title>$Tile$</title>
</head>
<body>
<h1>登  录</h1>
<div>
    <%-- 这里提交的路径需要项目的路径 --%>
    <%-- <form action="${pageContext.request.contextPath}/req" method="post">
        <label for="name">用户名:</label>
        <input type="text" name="username" required></br>
        <label for="password">密  码:</label>
        <input type="password" name="password" required>
        <input type="submit" value="Submit">
    </form> --%>
    <%= new Date() %>
    <hr>
</div>
<%
    int sum=0;
    for (int i = 1; i <=100 ; i++) {
        sum += i;
    }
    out.print("<h1>1到100的和是："+sum+"</h1>");
%>

<%
    int x=10;
    out.print(x);
%>
<p>这是一个JSP文档</p>

<%
    int y=20;
    out.print(y);
%>
<hr>
<%
    for (int i = 0; i < 5; i++) {
%>
<h1>Hello Word! ${i} <%-- <%=i %> --%></h1>
<% } %>
<hr>
<%!
    static{
        System.out.println("静态代码块,loading...");
    }

    private int globalVar=0;

    public void david(){
        System.out.println("进入了david方法");
    }
%>
</body>
</html>