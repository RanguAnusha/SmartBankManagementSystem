<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>Mini Statement</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/miniStatement.css">
</head>
<body>

<div class="container">
    <h2>Last 10 Transactions for Account: ${accountNumber}</h2>

    <c:if test="${empty transactions}">
        <p class="no-data">No transactions found.</p>
    </c:if>

    <c:if test="${not empty transactions}">
        <table>
            <thead>
                <tr>
                    <th>Date</th>
                    <th>Type</th>
                    <th>Other Account</th>
                    <th>Amount</th>
                    <th>Status</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="tx" items="${transactions}">
                    <c:choose>
                        <c:when test="${tx.fromAccount == accountNumber}">
                            <tr class="debit">
                                <td>${tx.transactionDate}</td>
                                <td>Debit</td>
                                <td>${tx.toAccount}</td>
                                <td>- ₹${tx.amount}</td>
                                <td>${tx.status}</td>
                            </tr>
                        </c:when>
                        <c:otherwise>
                            <tr class="credit">
                                <td>${tx.transactionDate}</td>
                                <td>Credit</td>
                                <td>${tx.fromAccount}</td>
                                <td>+ ₹${tx.amount}</td>
                                <td>${tx.status}</td>
                            </tr>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>
            </tbody>
        </table>
    </c:if>

    <div class="pagination">
        <c:if test="${currentPage > 0}">
            <a href="transactions?accountNumber=${accountNumber}&page=${currentPage - 1}" class="btn">⬅ Previous</a>
        </c:if>

        <span>Page ${currentPage + 1} of ${totalPages}</span>

        <c:if test="${currentPage + 1 < totalPages}">
            <a href="transactions?accountNumber=${accountNumber}&page=${currentPage + 1}" class="btn">Next ➡</a>
        </c:if>
    </div>

    <div class="back-btn">
        <a href="${pageContext.request.contextPath}/bank/user/userdashboard" class="btn-dashboard">🏠 Go to Dashboard</a>
    </div>
</div>

</body>
</html>
