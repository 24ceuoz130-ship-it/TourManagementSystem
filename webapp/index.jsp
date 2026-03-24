<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Tour Management System - Home</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; display: flex; justify-content: center; align-items: center; }
        .container { background: white; padding: 60px; border-radius: 10px; box-shadow: 0 10px 40px rgba(0,0,0,0.2); text-align: center; max-width: 600px; }
        h1 { color: #333; font-size: 36px; margin-bottom: 10px; }
        .subtitle { color: #666; font-size: 16px; margin-bottom: 40px; }
        .features { text-align: left; margin: 30px 0; background: #f5f5f5; padding: 20px; border-radius: 5px; }
        .features ul { list-style: none; }
        .features li { padding: 10px 0; color: #555; }
        .features li:before { content: "✓ "; color: #667eea; font-weight: bold; margin-right: 10px; }
        .button-group { display: flex; gap: 15px; margin-top: 40px; justify-content: center; }
        .btn { padding: 15px 30px; border: none; border-radius: 5px; font-size: 16px; font-weight: 600; cursor: pointer; text-decoration: none; display: inline-block; transition: 0.3s; }
        .btn-primary { background-color: #667eea; color: white; }
        .btn-primary:hover { background-color: #764ba2; transform: translateY(-2px); box-shadow: 0 5px 15px rgba(102,126,234,0.4); }
        .btn-secondary { background-color: #6c757d; color: white; }
        .btn-secondary:hover { background-color: #545b62; }
        .admin-section { margin-top: 40px; padding-top: 30px; border-top: 2px solid #eee; }
        .admin-link { color: #999; font-size: 12px; margin-top: 20px; }
        .admin-link a { color: #667eea; text-decoration: none; font-weight: 600; }
        .admin-link a:hover { text-decoration: underline; }
    </style>
</head>
<body>
    <div class="container">
        <h1>🌍 Tour Management System</h1>
        <p class="subtitle">Book your next adventure with us!</p>

        <div class="features">
            <h3 style="color: #333; margin-bottom: 15px;">What we offer:</h3>
            <ul>
                <li>Browse exciting tours worldwide</li>
                <li>Easy booking process</li>
                <li>Secure payment system</li>
                <li>Track your bookings</li>
            </ul>
        </div>

        <div class="button-group">
            <a href="${pageContext.request.contextPath}/login.jsp" class="btn btn-primary">🔐 Login</a>
            <a href="${pageContext.request.contextPath}/register.jsp" class="btn btn-secondary">📝 Register</a>
        </div>

        <div class="admin-section">
            <p style="color: #666; font-size: 12px;">Admin access?</p>
            <div class="admin-link">
                <a href="${pageContext.request.contextPath}/login.jsp">Go to Admin Portal</a>
            </div>
        </div>
    </div>
</body>
</html>