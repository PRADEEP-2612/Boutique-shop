<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit Product - Boutique Shop</title>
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
            width: 60%;
        }
        img.product-img { max-width: 150px; margin-bottom: 10px; object-fit: cover; }
        h3 { color: #007BFF; margin-top: 20px; }
    </style>
</head>
<body>
<jsp:include page="navbar.jsp" />

<div class="container overlay-container">

    <c:if test="${not empty sessionScope.message}">
        <div class="alert alert-success">${sessionScope.message}</div>
        <c:remove var="message" scope="session"/>
    </c:if>
    <c:if test="${not empty sessionScope.error}">
        <div class="alert alert-danger">${sessionScope.error}</div>
        <c:remove var="error" scope="session"/>
    </c:if>

    <c:if test="${not empty product}">
        <h3>Edit Product</h3>
        <form action="editProduct" method="post" enctype="multipart/form-data">
            <input type="hidden" name="id" value="${product.id}" />

            <div class="mb-3">
                <label class="form-label">Name</label>
                <input class="form-control" type="text" name="name" value="${product.name}" required/>
            </div>

            <div class="mb-3">
                <label class="form-label">Price (₹)</label>
                <input class="form-control" type="number" step="0.01" name="price" value="${product.price}" required/>
            </div>

            <div class="mb-3">
                <label class="form-label">Current Image</label><br/>
                <img src="${pageContext.request.contextPath}/${product.image_path}" class="product-img" alt="Product Image"/>
            </div>

            <div class="mb-3">
                <label class="form-label">Change Image (optional)</label>
                <input type="file" class="form-control" name="imageFile" accept="image/*"/>
            </div>

            <div class="mb-3">
                <label class="form-label">Category</label>
                <select class="form-control" name="categoryId" required>
                    <option value="">Select Category</option>
                    <option value="1" <c:if test="${product.category_id==1}">selected</c:if>>Men Formal</option>
                    <option value="2" <c:if test="${product.category_id==2}">selected</c:if>>Men Casual</option>
                    <option value="3" <c:if test="${product.category_id==3}">selected</c:if>>Women Formal</option>
                    <option value="4" <c:if test="${product.category_id==4}">selected</c:if>>Women Casual</option>
                </select>
            </div>

            <div class="d-flex gap-2">
                <button class="btn btn-primary" type="submit">Update Product</button>
                <a href="products.jsp" class="btn btn-secondary">Cancel</a>
            </div>
        </form>
    </c:if>

    <c:if test="${empty product}">
        <div class="alert alert-warning">Product not found.</div>
    </c:if>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
