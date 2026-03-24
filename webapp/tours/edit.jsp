<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Tour - Tour Management System</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
        }
        .navbar {
            background-color: #333;
            padding: 15px 20px;
            color: white;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .navbar h1 {
            font-size: 24px;
        }
        .nav-menu {
            list-style: none;
            display: flex;
            gap: 20px;
        }
        .nav-menu a {
            color: white;
            text-decoration: none;
            font-size: 14px;
        }
        .nav-menu a:hover {
            text-decoration: underline;
        }
        .container {
            max-width: 700px;
            margin: 40px auto;
            padding: 0 20px;
        }
        .form-container {
            background-color: white;
            padding: 30px;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .form-container h2 {
            margin-bottom: 20px;
            color: #333;
        }
        .form-group {
            margin-bottom: 20px;
        }
        label {
            display: block;
            margin-bottom: 5px;
            font-weight: bold;
            color: #333;
        }
        .required {
            color: red;
        }
        input[type="text"],
        input[type="number"],
        input[type="date"],
        textarea,
        select {
            width: 100%;
            padding: 10px;
            border: 1px solid #ddd;
            border-radius: 3px;
            font-size: 14px;
        }
        input[type="text"]:focus,
        input[type="number"]:focus,
        input[type="date"]:focus,
        textarea:focus,
        select:focus {
            outline: none;
            border-color: #007bff;
            box-shadow: 0 0 5px rgba(0,123,255,0.3);
        }
        textarea {
            resize: vertical;
            min-height: 100px;
        }
        .form-row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }
        .form-actions {
            display: flex;
            gap: 10px;
            margin-top: 30px;
        }
        .btn {
            padding: 10px 20px;
            border: none;
            border-radius: 3px;
            font-size: 14px;
            cursor: pointer;
            text-decoration: none;
            display: inline-block;
        }
        .btn-primary {
            background-color: #007bff;
            color: white;
        }
        .btn-primary:hover {
            background-color: #0056b3;
        }
        .btn-secondary {
            background-color: #6c757d;
            color: white;
        }
        .btn-secondary:hover {
            background-color: #545b62;
        }
        .alert {
            padding: 15px;
            margin-bottom: 20px;
            border-radius: 3px;
        }
        .alert-danger {
            background-color: #f8d7da;
            color: #721c24;
            border: 1px solid #f5c6cb;
        }
        footer {
            margin-top: 40px;
            padding: 20px;
            background-color: #333;
            color: white;
            text-align: center;
        }
    </style>
</head>
<body>
    <div class="navbar">
        <h1>🌍 Tour Management System</h1>
        <ul class="nav-menu">
            <li><a href="${pageContext.request.contextPath}/index.jsp">Home</a></li>
            <li><a href="${pageContext.request.contextPath}/tour?action=list">Tours</a></li>
        </ul>
    </div>

    <div class="container">
        <div class="form-container">
            <h2>✎ Edit Tour</h2>

            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>

            <form method="POST" action="${pageContext.request.contextPath}/tour?action=update">
                <input type="hidden" name="id" value="${tour.id}">

                <div class="form-group">
                    <label for="title">Tour Title: <span class="required">*</span></label>
                    <input type="text" id="title" name="title" value="${tour.title}" placeholder="e.g., Paris City Tour" required>
                </div>

                <div class="form-group">
                    <label for="description">Description: <span class="required">*</span></label>
                    <textarea id="description" name="description" placeholder="Enter tour description" required>${tour.description}</textarea>
                </div>

                <div class="form-group">
                    <label for="location">Location: <span class="required">*</span></label>
                    <input type="text" id="location" name="location" value="${tour.location}" placeholder="e.g., Paris, France" required>
                </div>

                <div class="form-group">
                    <label for="price">Price ($): <span class="required">*</span></label>
                    <input type="number" id="price" name="price" value="${tour.price}" placeholder="e.g., 1200.00" step="0.01" min="0" required>
                </div>

                <div class="form-row">
                    <div class="form-group">
                        <label for="startDate">Start Date: <span class="required">*</span></label>
                        <input type="date" id="startDate" name="startDate" value="${tour.startDate}" required>
                    </div>

                    <div class="form-group">
                        <label for="endDate">End Date: <span class="required">*</span></label>
                        <input type="date" id="endDate" name="endDate" value="${tour.endDate}" required>
                    </div>
                </div>

                <div class="form-actions">
                    <button type="submit" class="btn btn-primary">✓ Update Tour</button>
                    <a href="${pageContext.request.contextPath}/tour?action=list" class="btn btn-secondary">✕ Cancel</a>
                </div>
            </form>
        </div>
    </div>

    <footer>
        <p>&copy; 2026 Tour Management System. All rights reserved.</p>
    </footer>
</body>
</html>