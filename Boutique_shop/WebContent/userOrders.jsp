<%@ page contentType="text/html; charset=UTF-8" %>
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
    <title>My Orders - Boutique Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        .product-img { width:50px; height:50px; object-fit:cover; }
        .order-card { margin-bottom: 15px; border-radius:10px; }
        .card-header { background-color:#007BFF; color:white; }
        .card-body { background-color:#f8f9fa; }
    </style>
</head>
<body>

<jsp:include page="navbar.jsp" />

<div class="container mt-4">
    <h3>My Orders</h3>

    <c:if test="${not empty orders}">
        <c:forEach var="order" items="${orders}">
            <div class="card order-card">
                <div class="card-header">
                    <strong>Order ID:</strong> ${order.id} | 
                    <strong>Date:</strong> ${order.orderDate} | 
                    <strong>Total:</strong> ₹${order.total} | 
                    <strong>Payment:</strong> ${order.paymentMethod}
                </div>
                <div class="card-body">
                    <table class="table table-bordered table-striped">
                        <thead class="table-dark">
                            <tr>
                                <th>Product</th>
                                <th>Image</th>
                                <th>Quantity</th>
                                <th>Price (₹)</th>
                                <th>Subtotal (₹)</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:set var="orderTotal" value="0" />
                            <c:forEach var="item" items="${order.items}">
                                <tr>
                                    <td>${item.name}</td>
                                    <td><img class="product-img" src="${item.image}" alt="${item.name}" /></td>
                                    <td>${item.quantity}</td>
                                    <td>${item.price}</td>
                                    <td>
                                        <c:set var="subtotal" value="${item.price * item.quantity}" />
                                        ${subtotal}
                                        <c:set var="orderTotal" value="${orderTotal + subtotal}" />
                                    </td>
                                </tr>
                            </c:forEach>
                            <tr>
                                <td colspan="4" class="text-end"><strong>Order Total:</strong></td>
                                <td><strong>₹${orderTotal}</strong></td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </c:forEach>
    </c:if>

    <c:if test="${empty orders}">
        <div class="alert alert-info">You have not placed any orders yet.</div>
    </c:if>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
