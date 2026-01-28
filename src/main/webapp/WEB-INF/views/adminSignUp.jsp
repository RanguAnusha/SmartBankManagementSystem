<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Sign Up</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/adminSignUp.css">
</head>
<body>

<div class="container">
    <h1>Admin Sign Up</h1>
    <hr>
    <form action="${pageContext.request.contextPath}/bank/admin/signUp" method="post" class="login-form">

        <label for="adminEmail">Email</label>
        <input type="email" id="adminEmail" name="adminEmail" placeholder="Enter your email" required>

        <label for="password">Password</label>
        <input type="password" id="password" name="password" placeholder="Enter password" required>

        <label for="confirmPassword">Confirm Password</label>
        <input type="password" id="confirmPassword" name="confirmPassword" placeholder="Confirm password" required>

        <input type="submit" value="Sign Up" class="btn">
    </form>

    <p class="alt-link">
        Already have an account? 
        <a href="${pageContext.request.contextPath}/bank/admin/login">Login</a>
    </p>
    <p class="alt-link">
        <a href="${pageContext.request.contextPath}/bank/user/login">Go to User Login</a>
    </p>
</div>

</body>
</html>
