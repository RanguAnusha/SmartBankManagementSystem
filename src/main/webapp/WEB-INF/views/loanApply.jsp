<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Apply Loan</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/loanApply.css">
</head>
<body>

<div class="loan-container">
    <h1>💰 Apply for a Loan</h1>

    <form action="${pageContext.request.contextPath}/bank/user/loanapply" method="post" class="loan-form">
        <label for="reason">Reason to Apply:</label>
        <input type="text" id="reason" name="reason" placeholder="Enter reason for loan" required>

        <label for="amount">Loan Amount:</label>
        <input type="number" id="amount" name="amount" placeholder="Enter loan amount" required>

        <button type="submit" class="btn">Submit</button>
    </form>

    <a href="${pageContext.request.contextPath}/bank/user/userdashboard" class="back-link">← Back to Dashboard</a>
</div>

</body>
</html>
