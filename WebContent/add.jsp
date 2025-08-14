<html>
<head><title>添加用户</title></head>
<body>
<h2>添加用户</h2>
<form action="AddUserServlet" method="post">
    用户名：<input type="text" name="user_name" required><br>
    密码：<input type="password" name="user_pwd" required><br>
    电话：<input type="text" name="user_phone" required><br>
    年龄：<input type="text" name="user_age"><br>
    性别：
    <select name="user_sex">
        <option value="男">男</option>
        <option value="女">女</option>
    </select><br>
    <input type="submit" value="提交">
</form>
<a href="ListUserServlet">返回列表</a>
</body>
</html>
