<%@ page import="com.demo.dao.UserDAO,com.demo.model.User" %>
<%@ page contentType="text/html;charset=UTF-8" %>
<%
    int id = Integer.parseInt(request.getParameter("id"));
    UserDAO dao = new UserDAO();
    User u = dao.findById(id);
%>
<html>
<head><title>修改用户</title></head>
<body>
<h2>修改用户</h2>
<form action="UpdateUserServlet" method="post">
    <input type="hidden" name="user_id" value="<%= u.getUser_id() %>">
    用户名：<input type="text" name="user_name" value="<%= u.getUser_name() %>" required><br>
    密码：<input type="password" name="user_pwd" value="<%= u.getUser_pwd() %>" required><br>
    电话：<input type="text" name="user_phone" value="<%= u.getUser_phone() %>" required><br>
    年龄：<input type="text" name="user_age" value="<%= u.getUser_age() %>"><br>
    性别：
    <select name="user_sex">
        <option value="男" <%= "男".equals(u.getUser_sex())?"selected":"" %>>男</option>
        <option value="女" <%= "女".equals(u.getUser_sex())?"selected":"" %>>女</option>
    </select><br>
    <input type="submit" value="修改">
</form>
<a href="ListUserServlet">返回列表</a>
</body>
</html>
