<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Bookings - Tour Management System</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f5f5f5; }
        .navbar { background-color: #2c3e50; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; color: white; }
        .navbar h1 { font-size: 24px; }
        .navbar a { color: white; text-decoration: none; margin: 0 15px; font-size: 14px; }
        .navbar a:hover { text-decoration: underline; }
        .container { max-width: 1000px; margin: 30px auto; padding: 0 20px; }
        .header { margin-bottom: 30px; }
        .header h2 { font-size: 28px; color: #333; }
        table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 2px 4px rgba(0,0,0,0.1); border-radius: 5px; overflow: hidden; }
        th { background-color: #2c3e50; color: white; padding: 15px; text-align: left; font-weight: 600; }
        td { padding: 15px; border-bottom: 1px solid #ecf0f1; }
        tr:hover { background-color: #f8f9fa; }
        .status-pending { background-color: #ffc107; color: black; padding: 5px 10px; border-radius: 3px; font-size: 12px; }
        .status-confirmed { background-color: #28a745; color: white; padding: 5px 10px; border-radius: 3px; font-size: 12px; }
        .status-cancelled { background-color: #dc3545; color: white; padding: 5px 10px; border-radius: 3px; font-size: 12px; }
        .empty-message { background-color: #d1ecf1; color: #0c5460; padding: 20px; border-radius: 5px; text-align: center; }
        .logout { background-color: #e74c3c; color: white; padding: 8px 15px; border-radius: 3px; text-decoration: none; }
        .logout:hover { background-color: #c0392b; }
        footer { margin-top: 50px; padding: 20px; background-color: #2c3e50; color: white; text-align: center; }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>🌍 My Bookings</h1>
        <div>
            <a href="${pageContext.request.contextPath}/customer?action=dashboard">Dashboard</a>
            <a href="${pageContext.request.contextPath}/customer?action=browse-tours">Browse Tours</a>
            <a href="${pageContext.request.contextPath}/auth?action=logout" class="logout">Logout</a>
        </div>
    </div>

    <div class="container">
        <div class="header">
            <h2>📅 Your Bookings</h2>
        </div>

        <c:if test="${empty bookings}">
            <div class="empty-message">
                You haven't booked any tours yet. <a href="${pageContext.request.contextPath}/customer?action=browse-tours" style="color: inherit;">Browse available tours</a>
            </div>
        </c:if>

        <c:if test="${not empty bookings}">
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Booking Date</th>
                        <th>Status</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="booking" items="${bookings}">
                        <tr>
                            <td>${booking.id}</td>
                            <td>${booking.bookingDate}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${booking.status == 'pending'}">
                                        <span class="status-pending">PENDING</span>
                                    </c:when>
                                    <c:when test="${booking.status == 'confirmed'}">
                                        <span class="status-confirmed">CONFIRMED</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="status-cancelled">CANCELLED</span>
                                    </c:otherwise>
                                </c:choose>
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