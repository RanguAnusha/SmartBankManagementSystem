<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Fund Transfer</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/fundTransfer.css">
</head>
<body>

<div class="transfer-container">
    <h1>💸 Fund Transfer</h1>
    <form action="${pageContext.request.contextPath}/bank/user/transferfunds" method="post" class="transfer-form">
        <label for="receiverAccountNumber">Receiver Account Number:</label>
        <input type="text" id="receiverAccountNumber" name="receiverAccountNumber" required placeholder="Enter account number">

        <label for="amount">Amount to Transfer:</label>
        <input type="number" id="amount" name="amount" step="0.01" required placeholder="Enter amount">

        <button type="submit" class="btn">Transfer</button>
    </form>

    <a href="${pageContext.request.contextPath}/bank/user/userdashboard" class="back-link">← Back to Dashboard</a>
</div>

</body>
</html>
