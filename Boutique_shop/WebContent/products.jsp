<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Products - Boutique Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        body { background: url('images/boutique.jpg') no-repeat center center fixed; background-size: cover; }
        .overlay-container { background-color: rgba(255,255,255,0.95); padding: 20px; border-radius: 10px; margin-top: 30px; }
        img.product-img { height:50px; width:50px; object-fit:cover; }
        h3 { color:#007BFF; margin-top:20px; }
    </style>
</head>
<body>
<jsp:include page="navbar.jsp" />
<div class="container overlay-container">

    <!-- Messages -->
    <c:if test="${not empty sessionScope.message}">
        <div class="alert alert-success">${sessionScope.message}</div>
        <c:remove var="message" scope="session"/>
    </c:if>
    <c:if test="${not empty sessionScope.error}">
        <div class="alert alert-danger">${sessionScope.error}</div>
        <c:remove var="error" scope="session"/>
    </c:if>

    <!-- Products Table -->
    <h3>Available Products</h3>
    <table class="table table-bordered table-striped">
        <thead class="table-dark">
            <tr>
                <th>ID</th><th>Name</th><th>Category</th><th>Price (₹)</th><th>Image</th><th>Actions</th>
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
                       <img src="image?name=${product.imagePath}" class="product-img"/>

                    </td>
                    <td>
                        <c:if test="${sessionScope.userRole=='admin'}">
                            <form action="editProduct" method="get" style="display:inline;">
                                <input type="hidden" name="id" value="${product.id}" />
                                <button class="btn btn-warning btn-sm">Edit</button>
                            </form>
                            <form action="deleteProduct" method="post" style="display:inline;" onsubmit="return confirm('Are you sure?');">
                                <input type="hidden" name="id" value="${product.id}" />
                                <button class="btn btn-danger btn-sm">Delete</button>
                            </form>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
            <c:if test="${empty products}">
                <tr><td colspan="6" class="text-center">No products available</td></tr>
            </c:if>
        </tbody>
    </table>

    <!-- Add Product Form -->
    <c:if test="${sessionScope.userRole=='admin'}">
        <h3>Add New Product</h3>
        <form action="addProduct" method="post" enctype="multipart/form-data" style="width:60%;">
            <div class="mb-2"><label>Name</label><input class="form-control" type="text" name="name" required/></div>
            <div class="mb-2"><label>Price</label><input class="form-control" type="number" step="0.01" name="price" required/></div>
            <div class="mb-2"><label>Category</label>
                <select class="form-control" name="categoryId" required>
                    <option value="">Select Category</option>
                    <option value="1">Men Formal</option>
                    <option value="2">Men Casual</option>
                    <option value="3">Women Formal</option>
                    <option value="4">Women Casual</option>
                </select>
            </div>
            <div class="mb-2"><label>Image</label><input type="file" class="form-control" name="imageFile" accept="image/*" required/></div>
            <button class="btn btn-primary" type="submit">Add Product</button>
        </form>
    </c:if>

</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
