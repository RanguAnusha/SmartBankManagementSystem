<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Dashboard</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/userDashboard.css">
</head>
<body>

<div class="dashboard-container">
    <h1>Welcome, <span>${userName}</span></h1>
    <h2>User Dashboard</h2>

    <div class="dashboard-links">
        <a href="${pageContext.request.contextPath}/bank/user/viewBalance" class="dash-btn">💰 View Balance</a>
        <a href="${pageContext.request.contextPath}/bank/user/transferfunds" class="dash-btn">💸 Fund Transfer</a>
        <a href="${pageContext.request.contextPath}/bank/user/trasactions" class="dash-btn">📜 Statement</a>
        <a href="${pageContext.request.contextPath}/bank/user/ministatement" class="dash-btn">📄 Mini Statement</a>
        <a href="${pageContext.request.contextPath}/bank/user/loanapply" class="dash-btn">🏦 Loan Apply</a>
        <a href="${pageContext.request.contextPath}/bank/user/loanstatus" class="dash-btn">📊 Loan Status</a>
        <a href="${pageContext.request.contextPath}/bank/user/logout" class="logout-btn">🚪 Log Out</a>
    </div>
</div>

</body>
</html>
