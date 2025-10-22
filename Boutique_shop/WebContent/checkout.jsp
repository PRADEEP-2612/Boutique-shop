<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Checkout - Boutique Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<jsp:include page="navbar.jsp"/>

<div class="container mt-3">
    <h3>Checkout</h3>

    <c:if test="${not empty sessionScope.cart}">
        <table class="table table-bordered">
            <thead>
            <tr>
                <th>Image</th>
                <th>Name</th>
                <th>Price (₹)</th>
                <th>Quantity</th>
                <th>Subtotal</th>
            </tr>
            </thead>
            <tbody>
            <c:set var="total" value="0"/>
            <c:forEach var="item" items="${sessionScope.cart}">
                <tr>
                    <td><img src="${item.imagePath}" style="width:50px; height:50px;"/></td>
                    <td>${item.name}</td>
                    <td>${item.price}</td>
                    <td>${item.quantity}</td>
                    <td>${item.subtotal}</td>
                </tr>
                <c:set var="total" value="${total + item.subtotal}"/>
            </c:forEach>
            <tr>
                <td colspan="4" class="text-end"><strong>Total:</strong></td>
                <td><strong>₹${total}</strong></td>
            </tr>
            </tbody>
        </table>

        <h5>Selected Payment Method:</h5>
        <p><strong><c:out value="${sessionScope.paymentMethod}"/></strong></p>

        <form action="confirmOrder" method="post">
            <button class="btn btn-success">Confirm Order</button>
        </form>

    </c:if>

    <c:if test="${empty sessionScope.cart}">
        <p>Your cart is empty.</p>
    </c:if>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
