<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Payments List - Tour Management System</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f5f5f5; }
        .navbar { background-color: #2c3e50; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; color: white; }
        .navbar h1 { font-size: 24px; display: flex; align-items: center; gap: 10px; }
        .navbar a { color: white; text-decoration: none; margin: 0 15px; font-size: 14px; }
        .navbar a:hover { text-decoration: underline; }
        .container { max-width: 1200px; margin: 30px auto; padding: 0 20px; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; }
        .header h2 { font-size: 28px; color: #2c3e50; display: flex; align-items: center; gap: 10px; }
        .btn { padding: 12px 24px; border: none; border-radius: 5px; font-size: 14px; cursor: pointer; text-decoration: none; display: inline-block; transition: 0.3s; }
        .btn-primary { background-color: #3498db; color: white; }
        .btn-primary:hover { background-color: #2980b9; }
        .btn-warning { background-color: #ffc107; color: black; font-size: 12px; padding: 8px 12px; }
        .btn-warning:hover { background-color: #e0a800; }
        .btn-danger { background-color: #dc3545; color: white; font-size: 12px; padding: 8px 12px; }
        .btn-danger:hover { background-color: #c82333; }
        table { width: 100%; border-collapse: collapse; background-color: white; box-shadow: 0 2px 4px rgba(0,0,0,0.1); border-radius: 5px; overflow: hidden; }
        th { background-color: #34495e; color: white; padding: 15px; text-align: left; font-weight: 600; }
        td { padding: 15px; border-bottom: 1px solid #ecf0f1; }
        tr:hover { background-color: #f8f9fa; }
        .empty-message { background-color: #d1ecf1; color: #0c5460; padding: 20px; border-radius: 5px; text-align: center; margin-top: 20px; }
        .amount { color: #27ae60; font-weight: bold; }
        .status-pending { background-color: #ffc107; color: black; padding: 5px 10px; border-radius: 3px; font-size: 12px; }
        .status-completed { background-color: #28a745; color: white; padding: 5px 10px; border-radius: 3px; font-size: 12px; }
        .status-failed { background-color: #dc3545; color: white; padding: 5px 10px; border-radius: 3px; font-size: 12px; }
        .actions { display: flex; gap: 5px; }
        footer { margin-top: 50px; padding: 20px; background-color: #2c3e50; color: white; text-align: center; }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>🌍 Tour Management System</h1>
        <div>
            <a href="${pageContext.request.contextPath}/">Home</a>
            <a href="${pageContext.request.contextPath}/tour?action=list">Tours</a>
            <a href="${pageContext.request.contextPath}/user?action=list">Users</a>
            <a href="${pageContext.request.contextPath}/booking?action=list">Bookings</a>
            <a href="${pageContext.request.contextPath}/payment?action=list">Payments</a>
        </div>
    </div>

    <div class="container">
        <div class="header">
            <h2>💳 Payments Management</h2>
            <a href="${pageContext.request.contextPath}/payment?action=add" class="btn btn-primary">+ Record Payment</a>
        </div>

        <c:if test="${empty payments}">
            <div class="empty-message">
                No payments found. <a href="${pageContext.request.contextPath}/payment?action=add" style="color: #0c5460; text-decoration: underline;">Record one now</a>
            </div>
        </c:if>

        <c:if test="${not empty payments}">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Booking ID</th>
                        <th>Amount</th>
                        <th>Method</th>
                        <th>Status</th>
                        <th>Payment Date</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="payment" items="${payments}">
                        <tr>
                            <td>${payment.id}</td>
                            <td>${payment.bookingId}</td>
                            <td class="amount">$${payment.amount}</td>
                            <td>${payment.method}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${payment.status == 'pending'}">
                                        <span class="status-pending">PENDING</span>
                                    </c:when>
                                    <c:when test="${payment.status == 'completed'}">
                                        <span class="status-completed">COMPLETED</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="status-failed">FAILED</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>${payment.paymentDate}</td>
                            <td>
                                <div class="actions">
                                    <a href="${pageContext.request.contextPath}/payment?action=edit&id=${payment.id}" class="btn btn-warning">✏️ Edit</a>
                                    <a href="${pageContext.request.contextPath}/payment?action=delete&id=${payment.id}" class="btn btn-danger" onclick="return confirm('Are you sure?')">🗑️ Delete</a>
                                </div>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>
    </div>

    <footer>
        <p>&copy; 2026 Tour Management System. All rights reserved.</p>
    </footer>
</body>
</html>