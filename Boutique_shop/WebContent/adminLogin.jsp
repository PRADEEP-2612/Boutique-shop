<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<div class="container mt-5" style="max-width: 400px;">
    <h2>Admin Login</h2>
    <c:if test="${not empty sessionScope.adminError}">
        <div class="alert alert-danger">${sessionScope.adminError}</div>
        <c:remove var="adminError" scope="session"/>
    </c:if>
    <form action="${pageContext.request.contextPath}/adminLogin" method="post">
        <div class="mb-3">
            <input type="text" name="username" class="form-control" placeholder="Username" required/>
        </div>
        <div class="mb-3">
            <input type="password" name="password" class="form-control" placeholder="Password" required/>
        </div>
        <button type="submit" class="btn btn-primary w-100">Login</button>
    </form>
</div>
</body>
</html>
