<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Reset Password</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/resetPassword.css">
</head>
<body>
<form action="${pageContext.request.contextPath}/bank/user/resetPassword" method="post">
<h1>Create a new Password!</h1>
<label>Password : </label>
<input type="text" name="password" placeholder="password"><br><br>
<input type="submit" value="Change Password">
</form>
</body>
</html>