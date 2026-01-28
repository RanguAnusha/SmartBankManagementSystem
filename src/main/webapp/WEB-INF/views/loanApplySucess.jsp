<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Loan Applied Successfully</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/loanApplySuccess.css">
</head>
<body>

<div class="success-container">
    <h1>🎉 Successfully Applied for Loan</h1>
    <p class="message">You can track your loan status anytime below.</p>

    <div class="btn-group">
        <a href="${pageContext.request.contextPath}/bank/user/loanstatus" class="btn primary">View Loan Status</a>
        <a href="${pageContext.request.contextPath}/bank/user/userdashboard" class="btn secondary">Go to Dashboard</a>
    </div>
</div>

</body>
</html>
