<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>Loan Status</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/loanStatus.css">
</head>
<body>

    <div class="container">
        <h2>Loan Status for Account: ${accountNumber}</h2>

        <c:if test="${empty loans}">
            <p class="no-loan">No Loans to Display.</p>
        </c:if>

        <c:if test="${not empty loans}">
            <table>
                <thead>
                    <tr>
                        <th>Reason</th>
                        <th>Amount</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="tx" items="${loans}">
                        <tr>
                            <td>${tx.reason}</td>
                            <td>₹${tx.amount}</td>
                            <td class="status ${tx.status}">${tx.status}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>

        <div class="back-btn">
            <a href="${pageContext.request.contextPath}/bank/user/userdashboard" class="btn">Go to Dashboard</a>
        </div>
    </div>

</body>
</html>
