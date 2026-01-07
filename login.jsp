<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login Page</title>
</head>
<body>

<h2>User Login</h2>

<form action="login" method="post">
    <label>Username:</label><br>
    <input type="text" name="username" required><br><br>

    <label>Password:</label><br>
    <input type="password" name="password" required><br><br>

    <input type="submit" value="Login">
</form>

<!-- Display error message if login fails -->
<p style="color:red;">
<%
    String error = (String) request.getAttribute("error");
    if (error != null) {
        out.print(error);
    }
%>
</p>

</body>
</html>