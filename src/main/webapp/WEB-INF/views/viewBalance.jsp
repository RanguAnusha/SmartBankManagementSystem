<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Balance</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/viewBalance.css">
</head>
<body>

<div class="balance-container">
    <h1>💰 Account Balance</h1>
    <p class="balance-amount">Current Balance: <span>₹${balance}</span></p>
    
    <a href="${pageContext.request.contextPath}/bank/user/userdashboard" class="btn">← Back to Dashboard</a>
</div>

</body>
</html>
