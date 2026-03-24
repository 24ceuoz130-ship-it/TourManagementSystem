<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <title>Tour Details - Tour Management System</title>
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
            max-width: 800px;
            margin: 40px auto;
            padding: 0 20px;
        }
        .details-container {
            background-color: white;
            padding: 30px;
            border-radius: 5px;
            box-shadow: 0 2px 5px rgba(0,0,0,0.1);
        }
        .details-container h2 {
            margin-bottom: 30px;
            color: #333;
            border-bottom: 2px solid #007bff;
            padding-bottom: 15px;
        }
        .detail-row {
            display: grid;
            grid-template-columns: 150px 1fr;
            margin-bottom: 20px;
            align-items: start;
        }
        .detail-label {
            font-weight: bold;
            color: #333;
            padding-right: 20px;
        }
        .detail-value {
            color: #555;
            line-height: 1.6;
        }
        .price {
            color: #28a745;
            font-weight: bold;
            font-size: 18px;
        }
        .location {
            color: #6c757d;
            font-size: 16px;
        }
        .description {
            background-color: #f8f9fa;
            padding: 15px;
            border-left: 3px solid #007bff;
            border-radius: 3px;
            line-height: 1.8;
        }
        .dates {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 20px;
        }
        .date-box {
            background-color: #e8f4f8;
            padding: 15px;
            border-radius: 3px;
        }
        .date-label {
            font-size: 12px;
            color: #6c757d;
            text-transform: uppercase;
            font-weight: bold;
        }
        .date-value {
            font-size: 16px;
            color: #333;
            margin-top: 5px;
        }
        .actions {
            display: flex;
            gap: 10px;
            margin-top: 30px;
            padding-top: 30px;
            border-top: 1px solid #ddd;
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
        <div class="details-container">
            <h2>✈️ ${tour.title}</h2>

            <div class="detail-row">
                <div class="detail-label">Location:</div>
                <div class="detail-value location">${tour.location}</div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Price:</div>
                <div class="detail-value price">$<fmt:formatNumber value="${tour.price}" pattern="0.00"/></div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Description:</div>
                <div class="detail-value">
                    <div class="description">${tour.description}</div>
                </div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Duration:</div>
                <div class="detail-value">${tour.durationInDays} days</div>
            </div>

            <div class="detail-row">
                <div class="detail-label">Dates:</div>
                <div class="detail-value">
                    <div class="dates">
                        <div class="date-box">
                            <div class="date-label">Start Date</div>
                            <div class="date-value">${tour.startDate}</div>
                        </div>
                        <div class="date-box">
                            <div class="date-label">End Date</div>
                            <div class="date-value">${tour.endDate}</div>
                        </div>
                    </div>
                </div>
            </div>

            <div class="actions">
                <a href="${pageContext.request.contextPath}/tour?action=edit&id=${tour.id}" class="btn btn-primary">✎ Edit Tour</a>
                <a href="${pageContext.request.contextPath}/tour?action=list" class="btn btn-secondary">← Back to Tours</a>
            </div>
        </div>
    </div>

    <footer>
        <p>&copy; 2026 Tour Management System. All rights reserved.</p>
    </footer>
</body>
</html>