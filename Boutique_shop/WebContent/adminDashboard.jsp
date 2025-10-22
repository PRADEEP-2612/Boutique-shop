<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    // Redirect to admin login if not logged in
    if (session.getAttribute("adminName") == null) {
        response.sendRedirect("adminLogin.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard - Boutique Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        body, html { margin: 0; padding: 0; height: 100%; background-color: #f8f9fa; }
        .container-bg {
            background: url('${pageContext.request.contextPath}/images/boutique.jpg') no-repeat center center fixed;
            background-size: cover;
            height: 300px;
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            color: #ffffff;
            text-align: center;
        }
        h1 { color: #007BFF; font-size: 3rem; }
        p { font-size: 1.2rem; }
        .dashboard-container {
            margin-top: -100px;
            padding: 30px;
        }
        .card {
            border: none;
            border-radius: 15px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            transition: transform 0.2s;
        }
        .card:hover { transform: scale(1.05); }
        .card-title {
            font-size: 1.5rem;
            font-weight: bold;
        }
        .card-body {
            text-align: center;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <ul class="navbar-nav me-auto mb-2 mb-lg-0">
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/adminDashboard.jsp">Dashboard</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/products.jsp">Products</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/orders.jsp">Orders</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/users.jsp">Users</a></li>
        </ul>
        <ul class="navbar-nav ms-auto mb-2 mb-lg-0">
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/logout">Logout</a></li>
        </ul>
    </div>
</nav>

<!-- Welcome Section -->
<div class="container-bg">
    <h1>Welcome, <c:out value="${sessionScope.adminName}"/>!</h1>
    <p>Manage your boutique efficiently — track users, products, and orders.</p>
</div>

<!-- Dashboard Cards -->
<div class="container dashboard-container">
    <div class="row g-4">
        <!-- Total Users -->
        <div class="col-md-3">
            <div class="card text-white bg-primary">
                <div class="card-body">
                    <h5 class="card-title">Total Users</h5>
                    <h2><c:out value="${totalUsers != null ? totalUsers : 125}"/></h2>
                </div>
            </div>
        </div>
        <!-- Total Products -->
        <div class="col-md-3">
            <div class="card text-white bg-success">
                <div class="card-body">
                    <h5 class="card-title">Total Products</h5>
                    <h2><c:out value="${totalProducts != null ? totalProducts : 80}"/></h2>
                </div>
            </div>
        </div>
        <!-- Total Orders -->
        <div class="col-md-3">
            <div class="card text-white bg-warning">
                <div class="card-body">
                    <h5 class="card-title">Total Orders</h5>
                    <h2><c:out value="${totalOrders != null ? totalOrders : 45}"/></h2>
                </div>
            </div>
        </div>
        <!-- Total Sales -->
        <div class="col-md-3">
            <div class="card text-white bg-danger">
                <div class="card-body">
                    <h5 class="card-title">Total Sales</h5>
                    <h2>₹<c:out value="${totalSales != null ? totalSales : 27500}"/></h2>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
