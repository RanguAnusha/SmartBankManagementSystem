<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Login</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/userLogin.css">
</head>
<body>

<div class="container">
    <h1>User Login</h1>
    <hr>
    <form action="${pageContext.request.contextPath}/bank/user/login" method="post" class="login-form">
        <label for="accountNumber">Account Number</label>
        <input type="text" id="accountNumber" name="accountNumber" placeholder="Enter your account number" required>

        <label for="password">Password</label>
        <input type="password" id="password" name="password" placeholder="Enter your password" required>

        <input type="submit" value="Login" class="btn">
    </form>

    <p class="alt-link">
        <a href="${pageContext.request.contextPath}/bank/admin/login">Go to Admin Login</a>
    </p>
</div>

</body>
</html>
