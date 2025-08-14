<%@ page import="com.demo.dao.UserDAO,com.demo.model.User" %>
<%
    int id = Integer.parseInt(request.getParameter("id"));
    User u = new UserDAO().findById(id);
%>
<html>
<head><title>查看用户</title></head>
<body>
<h2>查看用户</h2>
用户名：<%= u.getUser_name() %><br>
电话：<%= u.getUser_phone() %><br>
年龄：<%= u.getUser_age() %><br>
性别：<%= u.getUser_sex() %><br>
<a href="ListUserServlet">返回列表</a>
</body>
</html>
