<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>OTP Verification</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/otpVerify.css">
</head>
<body>
    <div class="otp-container">
        <h1>OTP Verification</h1>
        <p class="hint">Please check your email and enter the OTP below.</p>

        <form action="${pageContext.request.contextPath}/bank/user/otpVerify" method="post">
            <label>Enter OTP:</label>
            <input type="number" name="otp" placeholder="Enter OTP" required>
            <input type="submit" value="Submit">
        </form>

        <div class="resend-section">
            <p>Didn't receive the code?</p>
            <a href="${pageContext.request.contextPath}/bank/user/resendOTP" class="resend-link">Resend OTP</a>
        </div>
    </div>
</body>
</html>
