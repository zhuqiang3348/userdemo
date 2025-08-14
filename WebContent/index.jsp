<%@ page import="com.demo.model.User,java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>用户列表</title></head>
<body>
<h2>用户列表</h2>
<a href="add.jsp">添加用户</a>
<table border="1">
    <tr><th>ID</th><th>用户名</th><th>电话</th><th>年龄</th><th>性别</th><th>操作</th></tr>
    <%
        List<User> users = (List<User>) request.getAttribute("users");
        if(users != null){
            for(User u : users){
    %>
    <tr>
        <td><%= u.getUser_id() %></td>
        <td><%= u.getUser_name() %></td>
        <td><%= u.getUser_phone() %></td>
        <td><%= u.getUser_age() %></td>
        <td><%= u.getUser_sex() %></td>
        <td>
            <a href="update.jsp?id=<%= u.getUser_id() %>">修改</a>
            <a href="DeleteUserServlet?id=<%= u.getUser_id() %>">删除</a>
        </td>
    </tr>
    <%
            }
        }
    %>
</table>
</body>
</html>
