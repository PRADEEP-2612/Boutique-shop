<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<nav class="navbar navbar-expand-lg navbar-dark bg-dark mb-4">
    <div class="container-fluid">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/index.jsp">Boutique Shop</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav me-auto">
                <li class="nav-item">
                    <a class="nav-link ${pageContext.request.servletPath == '/index.jsp' ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/index.jsp">Home</a>
                </li>

                <li class="nav-item">
                    <a class="nav-link ${fn:startsWith(pageContext.request.servletPath, '/products.jsp') ? 'active' : ''}" 
                       href="${pageContext.request.contextPath}/products.jsp">Products</a>
                </li>

                <c:choose>
                    <c:when test="${sessionScope.userRole == 'admin'}">
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/adminDashboard.jsp">Dashboard</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/orders.jsp">Orders</a>
                        </li>
                    </c:when>
                    <c:when test="${sessionScope.userRole == 'user'}">
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/userDashboard.jsp">Dashboard</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/cart.jsp">Cart</a>
                        </li>
                    </c:when>
                    <c:otherwise>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/userLogin.jsp">Login</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link" href="${pageContext.request.contextPath}/userRegister.jsp">Register</a>
                        </li>
                    </c:otherwise>
                </c:choose>
            </ul>

            <c:if test="${not empty sessionScope.userRole}">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/logout">Logout</a>
                    </li>
                </ul>
            </c:if>
        </div>
    </div>
</nav>
