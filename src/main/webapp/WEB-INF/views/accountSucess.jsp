<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Account Created</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/accountSucess.css">
</head>
<body>

<div class="container">
    <h1>🎉 Account Created Successfully!</h1>
    <p class="success-msg">The new user account has been created successfully.</p>
    <a href="${pageContext.request.contextPath}/bank/admin/adminDashboard" class="btn">Go to Dashboard</a>
</div>

</body>
</html>
