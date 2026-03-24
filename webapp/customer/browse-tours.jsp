<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Browse Tours - Tour Management System</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f5f5f5; }
        .navbar { background-color: #2c3e50; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; color: white; }
        .navbar h1 { font-size: 24px; }
        .navbar a { color: white; text-decoration: none; margin: 0 15px; font-size: 14px; }
        .navbar a:hover { text-decoration: underline; }
        .container { max-width: 1200px; margin: 30px auto; padding: 0 20px; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; }
        .header h2 { font-size: 28px; color: #333; }
        .logout { background-color: #e74c3c; color: white; padding: 8px 15px; border-radius: 3px; text-decoration: none; }
        .logout:hover { background-color: #c0392b; }
        .tour-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(300px, 1fr)); gap: 20px; }
        .tour-card { background: white; border-radius: 10px; overflow: hidden; box-shadow: 0 2px 8px rgba(0,0,0,0.1); transition: 0.3s; }
        .tour-card:hover { box-shadow: 0 4px 16px rgba(0,0,0,0.2); transform: translateY(-5px); }
        .tour-card-header { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 20px; }
        .tour-card-header h3 { font-size: 20px; margin-bottom: 5px; }
        .tour-card-body { padding: 20px; }
        .tour-location { color: #666; font-size: 14px; margin-bottom: 10px; }
        .tour-description { color: #777; font-size: 13px; margin-bottom: 15px; line-height: 1.5; }
        .tour-dates { color: #999; font-size: 12px; margin-bottom: 15px; }
        .tour-price { color: #27ae60; font-weight: bold; font-size: 20px; margin-bottom: 15px; }
        .btn-book { width: 100%; padding: 12px; background-color: #667eea; color: white; border: none; border-radius: 5px; cursor: pointer; font-size: 14px; font-weight: 600; transition: 0.3s; }
        .btn-book:hover { background-color: #764ba2; }
        .empty-message { background-color: #d1ecf1; color: #0c5460; padding: 20px; border-radius: 5px; text-align: center; }
        footer { margin-top: 50px; padding: 20px; background-color: #2c3e50; color: white; text-align: center; }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>🌍 Tour Management</h1>
        <div>
            <a href="${pageContext.request.contextPath}/customer?action=dashboard">Dashboard</a>
            <a href="${pageContext.request.contextPath}/customer?action=my-bookings">My Bookings</a>
            <a href="${pageContext.request.contextPath}/auth?action=logout" class="logout">Logout</a>
        </div>
    </div>

    <div class="container">
        <div class="header">
            <h2>✈️ Available Tours</h2>
        </div>

        <c:if test="${empty tours}">
            <div class="empty-message">
                No tours available at the moment. Check back soon!
            </div>
        </c:if>

        <c:if test="${not empty tours}">
            <div class="tour-grid">
                <c:forEach var="tour" items="${tours}">
                    <div class="tour-card">
                        <div class="tour-card-header">
                            <h3>${tour.title}</h3>
                            <div class="tour-location">📍 ${tour.location}</div>
                        </div>
                        <div class="tour-card-body">
                            <p class="tour-description">${tour.description}</p>
                            <div class="tour-dates">
                                <strong>📅 Duration:</strong><br>
                                ${tour.startDate} to ${tour.endDate}
                            </div>
                            <div class="tour-price">
                                💵 $${tour.price}
                            </div>
                            <form method="POST" action="${pageContext.request.contextPath}/customer?action=book-tour">
                                <input type="hidden" name="tourId" value="${tour.id}">
                                <button type="submit" class="btn-book">📅 Book Now</button>
                            </form>
                        </div>
                    </div>
                </c:forEach>
            </div>
        </c:if>
    </div>

    <footer>
        <p>&copy; 2026 Tour Management System. All rights reserved.</p>
    </footer>
</body>
</html>