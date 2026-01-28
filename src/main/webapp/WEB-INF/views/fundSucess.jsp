<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Transfer Successful</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/transferSuccess.css">
</head>
<body>

<div class="container">
    <h1>✅ Amount Sent Successfully!</h1>
    <p class="success-msg">Your fund transfer was completed without any issues.</p>

    <div class="links">
        <a href="${pageContext.request.contextPath}/bank/user/userdashboard" class="btn">🏠 Back to Dashboard</a>
        <a href="${pageContext.request.contextPath}/bank/user/transferfunds" class="btn secondary">💸 Make Another Transfer</a>
    </div>
</div>

</body>
</html>
