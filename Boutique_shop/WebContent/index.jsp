<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>Boutique Shop</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <style>
        body, html { margin:0; padding:0; height:100%; }
        .container-bg {
            background: url('${pageContext.request.contextPath}/images/boutique.jpg') no-repeat center center fixed;
            background-size: cover;
            height: calc(100vh - 56px);
            display: flex; align-items: center; justify-content: center;
            text-align: center; color: #ffffff;
        }
        h1 { color: #007BFF; font-size: 3rem; }
        p { font-size: 1.2rem; }
    </style>
</head>
<body>

<jsp:include page="/navbar.jsp" /> 

<div class="container-bg">
    <div>
        <h1>Welcome to Boutique Shop</h1>
        <p>Manage and explore the latest collection of products efficiently</p>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
