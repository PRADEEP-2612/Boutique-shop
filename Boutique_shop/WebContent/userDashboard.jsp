<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    if (session.getAttribute("userName") == null) {
        response.sendRedirect("userLogin.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Dashboard - Boutique Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        body, html { margin:0; padding:0; height:100%; }
        .container-bg {
            background: url('images/boutique.jpg') no-repeat center center fixed;
            background-size: cover;
            height: calc(100vh - 56px);
            display: flex;
            flex-direction: column;
            align-items: center;
            justify-content: center;
            color: #ffffff;
            text-align: center;
        }
        h1 { color: #007BFF; font-size: 3rem; }
        p { font-size: 1.2rem; }
        .btn-dashboard { margin: 10px; padding: 10px 20px; font-size: 1.1rem; }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <ul class="navbar-nav me-auto mb-2 mb-lg-0">
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/userDashboard.jsp">Dashboard</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/userProducts.jsp">Products</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/cart.jsp">Cart</a></li>
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/userOrders.jsp">My Orders</a></li>
        </ul>
        <ul class="navbar-nav ms-auto mb-2 mb-lg-0">
            <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/logout">Logout</a></li>
        </ul>
    </div>
</nav>

<div class="container-bg">
    <h1>Welcome, <c:out value="${sessionScope.userName}"/>!</h1>
    <p>Browse products, manage your cart, and track your orders from below:</p>

    <div>
        <a href="${pageContext.request.contextPath}/userProducts.jsp" class="btn btn-primary btn-dashboard">Browse Products</a>
        <a href="${pageContext.request.contextPath}/cart.jsp" class="btn btn-success btn-dashboard">View Cart</a>
        <a href="${pageContext.request.contextPath}/userOrders.jsp" class="btn btn-info btn-dashboard">My Orders</a>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
