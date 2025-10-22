<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container-fluid">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/userDashboard.jsp">Boutique Shop</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#userNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="userNav">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                <li class="nav-item">
                    <a class="nav-link ${fn:startsWith(pageContext.request.servletPath,'/userDashboard.jsp') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}/userDashboard.jsp">Dashboard</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:startsWith(pageContext.request.servletPath,'/userProducts.jsp') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}/userProducts.jsp">Products</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:startsWith(pageContext.request.servletPath,'/cart.jsp') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}/cart.jsp">Cart</a>
                </li>
                <li class="nav-item">
                    <a class="nav-link ${fn:startsWith(pageContext.request.servletPath,'/contacts.jsp') ? 'active' : ''}"
                       href="${pageContext.request.contextPath}/contacts.jsp">Contact</a>
                </li>
            </ul>

            <ul class="navbar-nav ms-auto mb-2 mb-lg-0">
                <c:if test="${not empty sessionScope.userName}">
                    <li class="nav-item">
                        <span class="navbar-text text-light me-3">Hello, ${sessionScope.userName}!</span>
                    </li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/logout">Logout</a></li>
                </c:if>
                <c:if test="${empty sessionScope.userName}">
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/userLogin.jsp">Login</a></li>
                    <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/userRegister.jsp">Register</a></li>
                </c:if>
            </ul>
        </div>
    </div>
</nav>
