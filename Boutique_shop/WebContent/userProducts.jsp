<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    // Redirect to login if user not logged in
    if (session.getAttribute("userName") == null) {
        response.sendRedirect("userLogin.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Products - Boutique Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        body {
            background: url('images/boutique.jpg') no-repeat center center fixed;
            background-size: cover;
        }
        .overlay-container {
            background-color: rgba(255,255,255,0.95);
            padding: 20px;
            border-radius: 10px;
            margin-top: 30px;
        }
        img.product-img { 
            height:50px; width:50px; object-fit:cover; 
        }
        h3 { color:#007BFF; margin-top:20px; }
    </style>
</head>
<body>

<jsp:include page="navbar.jsp" />

<div class="container overlay-container">

    <!-- Messages -->
    <c:if test="${not empty sessionScope.message}">
        <div class="alert alert-success alert-dismissible fade show" role="alert">
            ${sessionScope.message}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <c:remove var="message" scope="session"/>
    </c:if>

    <c:if test="${not empty sessionScope.error}">
        <div class="alert alert-danger alert-dismissible fade show" role="alert">
            ${sessionScope.error}
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <c:remove var="error" scope="session"/>
    </c:if>

    <h3>Available Products</h3>
    <div class="table-responsive">
        <table class="table table-bordered table-striped align-middle text-center">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Category</th>
                    <th>Price (₹)</th>
                    <th>Image</th>
                    <th>Quantity</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="product" items="${products}">
                    <tr>
                        <td>${product.id}</td>
                        <td>${product.name}</td>
                        <td>${product.categoryName}</td>
                        <td>${product.price}</td>
                        <td>
                            <img src="${product.imagePath}" class="product-img" alt="${product.name != null ? product.name : 'Product Image'}" />
                        </td>
                        <td>
                            <form action="${pageContext.request.contextPath}/AddToCartServlet" method="post" class="d-flex justify-content-center align-items-center">
                                <input type="hidden" name="productId" value="${product.id}" />
                                <input type="number" name="quantity" value="1" min="1" class="form-control form-control-sm me-2" style="width:60px;" />
                                <button type="submit" class="btn btn-primary btn-sm">Add to Cart</button>
                            </form>
                        </td>
                        <td></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty products}">
                    <tr><td colspan="7" class="text-center">No products available</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
