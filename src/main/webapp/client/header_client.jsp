<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<nav class="navbar navbar-expand-lg navbar-light bg-white border-bottom mb-4">
    <div class="container">
        <a class="navbar-brand fw-bold text-primary" href="${pageContext.request.contextPath}/client/catalogue">ShopPro</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav me-auto">
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/client/catalogue">Catalogue</a>
                </li>
            </ul>
            <div class="navbar-nav align-items-center">
                <a href="${pageContext.request.contextPath}/client/panier" class="nav-link position-relative me-3">
                    <i class="bi bi-cart3 fs-5"></i>
                    <c:if test="${not empty panier}">
                        <span class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger">
                            ${panier.size()}
                        </span>
                    </c:if>
                </a>
                <span class="navbar-text me-3 small">
                    Bonjour, <strong>${utilisateur.login}</strong>
                </span>
                <a class="btn btn-outline-danger btn-sm" href="${pageContext.request.contextPath}/logout">Déconnexion</a>
            </div>
        </div>
    </div>
</nav>
