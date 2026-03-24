<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Dashboard - Tour Management System</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background-color: #f5f5f5; }
        .navbar { background-color: #2c3e50; padding: 15px 30px; display: flex; justify-content: space-between; align-items: center; color: white; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
        .navbar h1 { font-size: 24px; display: flex; align-items: center; gap: 10px; }
        .navbar-right { display: flex; gap: 20px; align-items: center; }
        .navbar a { color: white; text-decoration: none; font-size: 14px; }
        .navbar a:hover { text-decoration: underline; }
        .logout { background-color: #e74c3c; padding: 8px 15px; border-radius: 3px; }
        .logout:hover { background-color: #c0392b; }
        .container { max-width: 1200px; margin: 30px auto; padding: 0 20px; }
        .welcome { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); color: white; padding: 40px; border-radius: 10px; margin-bottom: 30px; box-shadow: 0 4px 6px rgba(0,0,0,0.1); }
        .welcome h2 { font-size: 28px; margin-bottom: 10px; }
        .welcome p { font-size: 14px; opacity: 0.9; }
        .cards { display: grid; grid-template-columns: repeat(auto-fit, minmax(250px, 1fr)); gap: 20px; margin-bottom: 30px; }
        .card { background: white; padding: 30px; border-radius: 10px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); text-align: center; cursor: pointer; transition: 0.3s; }
        .card:hover { box-shadow: 0 4px 12px rgba(0,0,0,0.15); transform: translateY(-5px); }
        .card-icon { font-size: 48px; margin-bottom: 15px; }
        .card h3 { color: #333; margin-bottom: 10px; }
        .card p { color: #666; font-size: 14px; margin-bottom: 15px; }
        .btn { padding: 10px 20px; background-color: #667eea; color: white; border: none; border-radius: 5px; cursor: pointer; text-decoration: none; display: inline-block; }
        .btn:hover { background-color: #764ba2; }
        footer { margin-top: 50px; padding: 20px; background-color: #2c3e50; color: white; text-align: center; }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>🌍 Tour Management</h1>
        <div class="navbar-right">
            <span>Welcome, ${sessionScope.userFullName}!</span>
            <a href="${pageContext.request.contextPath}/auth?action=logout" class="logout">Logout</a>
        </div>
    </div>

    <div class="container">
        <div class="welcome">
            <h2>Welcome back, ${sessionScope.userFullName}! 👋</h2>
            <p>Start exploring amazing tours and create your next adventure</p>
        </div>

        <div class="cards">
            <div class="card">
                <div class="card-icon">✈️</div>
                <h3>Browse Tours</h3>
                <p>Explore amazing destinations worldwide</p>
                <a href="${pageContext.request.contextPath}/customer?action=browse-tours" class="btn">View Tours</a>
            </div>

            <div class="card">
                <div class="card-icon">📅</div>
                <h3>My Bookings</h3>
                <p>View and manage your tour bookings</p>
                <a href="${pageContext.request.contextPath}/customer?action=my-bookings" class="btn">View Bookings</a>
            </div>
        </div>
    </div>

    <footer>
        <p>&copy; 2026 Tour Management System. All rights reserved.</p>
    </footer>
</body>
</html>