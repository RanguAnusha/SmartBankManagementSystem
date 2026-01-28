<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css"><link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/adminDashboard.css">
</head>
<body>

<div class="container dashboard">
    <h1>Welcome, <span class="highlight">${adminName}</span></h1>
    <h2>Admin Dashboard</h2>
    <hr>

    <div class="dashboard-links">
        <a href="${pageContext.request.contextPath}/bank/admin/createAccount" class="btn">Create User Account</a>
        <a href="${pageContext.request.contextPath}/bank/admin/allLoans" class="btn">View All Loans</a>
        <a href="${pageContext.request.contextPath}/bank/admin/logOut" class="btn logout">Log Out</a>
    </div>
</div>

</body>
</html>
