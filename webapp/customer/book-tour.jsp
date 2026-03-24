<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Book Tour - Tour Management System</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f5f5f5; }
        .navbar { background-color: #2c3e50; padding: 15px 30px; color: white; }
        .navbar h1 { font-size: 24px; }
        .container { max-width: 600px; margin: 40px auto; padding: 0 20px; }
        .form-container { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
        .form-container h2 { color: #333; margin-bottom: 20px; }
        .tour-details { background: #f9f9f9; padding: 20px; border-radius: 5px; margin-bottom: 20px; border-left: 4px solid #667eea; }
        .tour-details p { margin: 8px 0; color: #555; }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 8px; color: #333; font-weight: 600; }
        input, textarea { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 5px; font-size: 14px; }
        input:focus, textarea:focus { outline: none; border-color: #667eea; }
        textarea { resize: vertical; min-height: 80px; }
        .form-actions { display: flex; gap: 10px; margin-top: 30px; }
        .btn { padding: 12px 24px; border: none; border-radius: 5px; font-size: 14px; cursor: pointer; font-weight: 600; flex: 1; }
        .btn-primary { background-color: #667eea; color: white; }
        .btn-primary:hover { background-color: #764ba2; }
        .btn-secondary { background-color: #6c757d; color: white; }
        .btn-secondary:hover { background-color: #545b62; }
        .error-message { background-color: #f8d7da; color: #721c24; padding: 12px; border-radius: 5px; margin-bottom: 20px; }
        footer { margin-top: 50px; padding: 20px; background-color: #2c3e50; color: white; text-align: center; }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>🌍 Book Your Tour</h1>
    </div>

    <div class="container">
        <div class="form-container">
            <h2>Confirm Your Booking</h2>

            <c:if test="${not empty error}">
                <div class="error-message">${error}</div>
            </c:if>

            <c:if test="${not empty tour}">
                <div class="tour-details">
                    <h3 style="color: #667eea; margin-bottom: 10px;">${tour.title}</h3>
                    <p><strong>📍 Location:</strong> ${tour.location}</p>
                    <p><strong>📅 Dates:</strong> ${tour.startDate} to ${tour.endDate}</p>
                    <p><strong>💵 Price:</strong> $${tour.price}</p>
                    <p><strong>ℹ️ Description:</strong> ${tour.description}</p>
                </div>

                <form method="POST" action="${pageContext.request.contextPath}/customer?action=confirm-booking">
                    <input type="hidden" name="tourId" value="${tour.id}">

                    <div class="form-group">
                        <label for="numPersons">Number of Persons:</label>
                        <input type="number" id="numPersons" name="numPersons" min="1" value="1" required>
                    </div>

                    <div class="form-group">
                        <label for="specialRequests">Special Requests (Optional):</label>
                        <textarea id="specialRequests" name="specialRequests" placeholder="Any special requests?"></textarea>
                    </div>

                    <div class="form-actions">
                        <button type="submit" class="btn btn-primary">✓ Confirm Booking</button>
                        <a href="${pageContext.request.contextPath}/customer?action=browse-tours" class="btn btn-secondary">✕ Cancel</a>
                    </div>
                </form>
            </c:if>

            <c:if test="${empty tour}">
                <div class="error-message">
                    Tour not found. <a href="${pageContext.request.contextPath}/customer?action=browse-tours" style="color: inherit;">Back to tours</a>
                </div>
            </c:if>
        </div>
    </div>

    <footer>
        <p>&copy; 2026 Tour Management System. All rights reserved.</p>
    </footer>
</body>
</html>