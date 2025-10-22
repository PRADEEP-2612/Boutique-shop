<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Shopping Cart - Boutique Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>

<jsp:include page="navbar.jsp" />

<div class="container mt-4">
    <h3 class="mb-4 text-primary">🛒 Your Shopping Cart</h3>

    <c:if test="${not empty sessionScope.cart}">
        <table class="table table-bordered align-middle text-center">
            <thead class="table-dark">
                <tr>
                    <th>Image</th>
                    <th>Name</th>
                    <th>Price (₹)</th>
                    <th>Quantity</th>
                    <th>Subtotal (₹)</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:set var="total" value="0" />
                <c:forEach var="item" items="${sessionScope.cart}">
                    <tr>
                        <td><img src="${item.imagePath}" alt="${item.name}" style="width:60px;height:60px;object-fit:cover;border-radius:8px;"/></td>
                        <td>${item.name}</td>
                        <td>${item.price}</td>
                        <td>${item.quantity}</td>
                        <td>${item.subtotal}</td>
                        <td>
                            <form action="removeFromCart" method="post" style="display:inline;">
                                <input type="hidden" name="productId" value="${item.productId}" />
                                <button type="submit" class="btn btn-danger btn-sm">Remove</button>
                            </form>
                        </td>
                    </tr>
                    <c:set var="total" value="${total + item.subtotal}" />
                </c:forEach>
                <tr class="table-secondary">
                    <td colspan="4" class="text-end"><strong>Total:</strong></td>
                    <td colspan="2"><strong>₹${total}</strong></td>
                </tr>
            </tbody>
        </table>

        <form action="checkout" method="post" class="mt-4">
            <div class="mb-3">
                <label for="paymentMethod" class="form-label fw-bold">Select Payment Method:</label>
                <select class="form-select" name="paymentMethod" id="paymentMethod" required>
                    <option value="" disabled selected>Choose Payment Method</option>
                    <option value="Credit/Debit Card">Credit/Debit Card</option>
                    <option value="PayPal">PayPal</option>
                    <option value="Cash on Delivery">Cash on Delivery</option>
                </select>
            </div>
            <button class="btn btn-success" type="submit">Proceed to Checkout</button>
        </form>

    </c:if>

    <c:if test="${empty sessionScope.cart}">
        <div class="alert alert-info mt-4">
            Your cart is empty. <a href="products.jsp" class="alert-link">Continue shopping</a>.
        </div>
    </c:if>

    <c:if test="${not empty sessionScope.message}">
        <div class="alert alert-success mt-4">
            ${sessionScope.message}
        </div>
        <c:remove var="message" scope="session" />
    </c:if>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
