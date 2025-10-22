<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Registration - Boutique Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        body, html {
            height: 100%;
            margin: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            background: url('images/boutique.jpg') no-repeat center center fixed;
            background-size: cover;
        }
        .form-container {
            background-color: rgba(255,255,255,0.95);
            padding: 30px 40px;
            border-radius: 10px;
            box-shadow: 0 0 15px rgba(0,0,0,0.3);
            width: 400px;
            text-align: center;
        }
        h2 { color: #007BFF; margin-bottom: 20px; }
        input { border-radius: 5px; }
        .btn-primary { background-color: #007BFF; border: none; width: 100%; }
        .alert-msg { margin-bottom: 15px; }
    </style>
</head>
<body>
<div class="form-container">
    <h2>User Registration</h2>

    <!-- Display error message -->
    <c:if test="${not empty sessionScope.userError}">
        <div class="alert alert-danger alert-msg">${sessionScope.userError}</div>
        <c:remove var="userError" scope="session"/>
    </c:if>

    <!-- Display success message -->
    <c:if test="${not empty sessionScope.userSuccess}">
        <div class="alert alert-success alert-msg">${sessionScope.userSuccess}</div>
        <c:remove var="userSuccess" scope="session"/>
    </c:if>

   <form action="${pageContext.request.contextPath}/userRegister" method="post">

        <div class="mb-3">
            <input type="text" name="name" class="form-control" placeholder="Full Name" required/>
        </div>
        <div class="mb-3">
            <input type="email" name="email" class="form-control" placeholder="Email" required/>
        </div>
        <div class="mb-3">
            <input type="tel" name="phone" class="form-control" placeholder="Phone Number" 
                   pattern="[0-9]{10}" title="Enter a 10-digit phone number" required/>
        </div>
        <div class="mb-3">
            <input type="password" name="password" class="form-control" placeholder="Password" required/>
        </div>
        <div class="mb-3">
            <input type="password" name="confirmPassword" class="form-control" placeholder="Confirm Password" required/>
        </div>
        <button type="submit" class="btn btn-primary">Register</button>
    </form>

    <p class="mt-3">Already have an account? <a href="userLogin.jsp">Login here</a></p>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
