<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Our Products - Boutique Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        body {
            background: url('images/boutique.jpg') no-repeat center center fixed;
            background-size: cover;
        }
        .overlay-container {
            background: rgba(255, 255, 255, 0.95);
            padding: 30px;
            border-radius: 15px;
            margin-top: 40px;
            margin-bottom: 40px;
        }
        .card {
            border-radius: 15px;
            transition: transform 0.2s, box-shadow 0.2s;
        }
        .card:hover {
            transform: translateY(-5px);
            box-shadow: 0 8px 20px rgba(0,0,0,0.3);
        }
        .card img {
            height: 200px;
            object-fit: cover;
            border-top-left-radius: 15px;
            border-top-right-radius: 15px;
        }
        .card-title {
            color: #007BFF;
            font-weight: 600;
        }
        .card-text {
            font-weight: bold;
        }
        .btn-cart {
            background-color: #007BFF;
            border: none;
            width: 100%;
        }
        .btn-cart:hover {
            background-color: #0056b3;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<jsp:include page="navbar.jsp" />

<div class="container overlay-container">
    <h3 class="mb-4 text-center">Our Products</h3>
    <div class="row g-4">
        <c:forEach var="product" items="${products}">
            <div class="col-sm-6 col-md-4 col-lg-3">
                <div class="card h-100">
                    <img src="${product.imagePath}" class="card-img-top" alt="${product.name}" />
                    <div class="card-body d-flex flex-column">
                        <h5 class="card-title">${product.name}</h5>
                        <p class="card-text mb-3">₹${product.price}</p>
                        <form action="UserAddToCartServlet" method="post" class="mt-auto">
                            <input type="hidden" name="productId" value="${product.id}"/>
                            <button type="submit" class="btn btn-cart">Add to Cart</button>
                        </form>
                    </div>
                </div>
            </div>
        </c:forEach>

        <c:if test="${empty products}">
            <div class="col-12 text-center">
                <p class="fs-5">No products available at the moment. Please check back later.</p>
            </div>
        </c:if>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
