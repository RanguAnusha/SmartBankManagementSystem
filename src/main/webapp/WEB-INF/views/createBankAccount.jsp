<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Create Bank Account</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/createBankAccount.css">
</head>
<body>

<div class="container">
    <h1>Create Bank Account</h1>
    <hr>

    <form action="${pageContext.request.contextPath}/bank/admin/createAccount" method="post" class="form">
        <label>Full Name:</label>
        <input type="text" name="fullName" placeholder="Enter Full Name" required>

        <label>Email:</label>
        <input type="email" name="email" placeholder="Enter Email" required>

        <label>Aadhar Number:</label>
        <input type="text" name="aadharNumber" placeholder="Enter Aadhar Number" required>

        <label>PAN Number:</label>
        <input type="text" name="panNumber" placeholder="Enter PAN Number" required>

        <label>Mobile Number:</label>
        <input type="text" name="mobileNumber" placeholder="Enter Mobile Number" required>

        <label>District:</label>
        <input type="text" name="district" placeholder="Enter District" required>

        <label>Mandal:</label>
        <input type="text" name="mandal" placeholder="Enter Mandal" required>

        <label>Village:</label>
        <input type="text" name="village" placeholder="Enter Village" required>

        <label>Pin Code:</label>
        <input type="number" name="pincode" placeholder="Enter Pin Code" required>

        <input type="submit" value="Create Account" class="btn">
    </form>

    <a href="${pageContext.request.contextPath}/bank/admin/adminDashboard" class="back-link">← Go Back to Dashboard</a>
</div>

</body>
</html>
