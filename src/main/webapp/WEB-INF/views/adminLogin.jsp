<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Login</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/adminLogin.css">
</head>
<body>

<div class="container">
    <h1>Admin Login</h1>
    <hr>
    <form action="${pageContext.request.contextPath}/bank/admin/login" method="post" class="login-form">
        <label for="adminEmail">Email</label>
        <input type="email" id="adminEmail" name="adminEmail" placeholder="Enter your email" required>

        <label for="password">Password</label>
        <input type="password" id="password" name="password" placeholder="Enter your password" required>

        <input type="submit" value="Login" class="btn">
    </form>

    <p class="alt-link">
        Are you a new user? 
        <a href="${pageContext.request.contextPath}/bank/admin/signUp">Sign Up</a>
    </p>
    <p class="alt-link">
        <a href="${pageContext.request.contextPath}/bank/user/login">Go to User Login</a>
    </p>
</div>

</body>
</html>
