<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<title>All Loans</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/allLoans.css">
</head>
<body>

<div class="loan-table-container">
    <h2>All Loan Applications</h2>

    <c:if test="${empty loans}">
        <p style="text-align: center; color: red;">No Loans to Display.</p>
    </c:if>

    <c:if test="${not empty loans}">
        <table>
            <tr>
                <th>Loan ID</th>
                <th>Reason</th>
                <th>Amount</th>
                <th>Status</th>
            </tr>

            <c:forEach var="tx" items="${loans}">
                <tr>
                    <td>${tx.loanApplyId}</td>
                    <td>${tx.reason}</td>
                    <td>₹${tx.amount}</td>
                    <td>
                        <form action="${pageContext.request.contextPath}/bank/admin/updateStatus" method="post">
                            <input type="hidden" name="loanApplyId" value="${tx.loanApplyId}">
                            <select name="status">
                                <option value="PENDING" ${tx.status == 'PENDING' ? 'selected' : ''}>Pending</option>
                                <option value="APPROVED" ${tx.status == 'APPROVED' ? 'selected' : ''}>Approved</option>
                                <option value="REJECTED" ${tx.status == 'REJECTED' ? 'selected' : ''}>Rejected</option>
                            </select>
                            <input type="submit" value="Update">
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </c:if>

    <a href="${pageContext.request.contextPath}/bank/admin/adminDashboard" class="dashboard-link">
        ← Go to Dashboard
    </a>
</div>

</body>
</html>
