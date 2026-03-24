<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add New User - Tour Management System</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f5f5f5; margin: 0; }
        .navbar { background-color: #333; padding: 20px; color: white; text-align: center; }
        .navbar h1 { margin: 0; }
        .container { max-width: 600px; margin: 40px auto; padding: 0 20px; }
        .form-container { background-color: white; padding: 30px; border-radius: 5px; box-shadow: 0 2px 5px rgba(0,0,0,0.1); }
        .form-group { margin-bottom: 20px; }
        label { display: block; margin-bottom: 5px; font-weight: bold; color: #333; }
        input, textarea, select { width: 100%; padding: 10px; border: 1px solid #ddd; border-radius: 3px; font-size: 14px; }
        textarea { resize: vertical; min-height: 100px; }
        input:focus, textarea:focus, select:focus { outline: none; border-color: #007bff; box-shadow: 0 0 5px rgba(0,123,255,0.3); }
        .form-actions { display: flex; gap: 10px; margin-top: 30px; }
        .btn { padding: 10px 20px; border: none; border-radius: 3px; font-size: 14px; cursor: pointer; text-decoration: none; display: inline-block; }
        .btn-primary { background-color: #007bff; color: white; }
        .btn-primary:hover { background-color: #0056b3; }
        .btn-secondary { background-color: #6c757d; color: white; }
        .btn-secondary:hover { background-color: #545b62; }
        .alert-danger { background-color: #f8d7da; color: #721c24; border: 1px solid #f5c6cb; padding: 15px; margin-bottom: 20px; border-radius: 3px; }
        .required { color: red; }
        footer { margin-top: 40px; padding: 20px; background-color: #333; color: white; text-align: center; }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>🌍 Tour Management System</h1>
    </div>

    <div class="container">
        <div class="form-container">
            <h2>➕ Add New User</h2>
            
            <c:if test="${not empty error}">
                <div class="alert-danger">${error}</div>
            </c:if>

            <form method="POST" action="${pageContext.request.contextPath}/user?action=add">
                <div class="form-group">
                    <label for="username">Username: <span class="required">*</span></label>
                    <input type="text" id="username" name="username" placeholder="Enter username" required>
                </div>

                <div class="form-group">
                    <label for="password">Password: <span class="required">*</span></label>
                    <input type="password" id="password" name="password" placeholder="Enter password" required>
                </div>

                <div class="form-group">
                    <label for="fullName">Full Name: <span class="required">*</span></label>
                    <input type="text" id="fullName" name="fullName" placeholder="Enter full name" required>
                </div>

                <div class="form-group">
                    <label for="role">Role: <span class="required">*</span></label>
                    <select id="role" name="role" required>
                        <option value="">-- Select Role --</option>
                        <option value="USER">USER</option>
                        <option value="ADMIN">ADMIN</option>
                    </select>
                </div>

                <div class="form-actions">
                    <button type="submit" class="btn btn-primary">✓ Add User</button>
                    <a href="${pageContext.request.contextPath}/user?action=list" class="btn btn-secondary">✕ Cancel</a>
                </div>
            </form>
        </div>
    </div>

    <footer>
        <p>&copy; 2026 Tour Management System. All rights reserved.</p>
    </footer>
</body>
</html>