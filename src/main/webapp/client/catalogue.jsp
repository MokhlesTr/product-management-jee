<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Catalogue Produits - ShopPro</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">
    <style>
        .product-card {
            transition: box-shadow 0.3s;
            border: none;
            border-radius: 12px;
        }
        .product-card:hover {
            box-shadow: 0 10px 20px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body class="bg-light">
    <jsp:include page="header_client.jsp" />
    
    <div class="container">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>Notre Catalogue</h2>
            <form action="catalogue" method="get" class="d-flex">
                <input type="text" name="mc" value="${mc}" class="form-control me-2" placeholder="Rechercher...">
                <button type="submit" class="btn btn-primary">Chercher</button>
            </form>
        </div>
        
        <div class="row row-cols-1 row-cols-md-3 g-4">
            <c:forEach items="${produits}" var="p">
                <div class="col">
                    <div class="card h-100 product-card shadow-sm">
                        <div class="card-body">
                            <h5 class="card-title">${p.nom}</h5>
                            <p class="text-muted small">Disponibilité: ${p.quantite} en stock</p>
                            <h4 class="text-primary mb-3">
                                <fmt:formatNumber value="${p.prix}" type="currency" currencySymbol="DT" />
                            </h4>
                            <div class="d-grid">
                                <a href="ajouterPanier?id=${p.id}" class="btn btn-outline-primary ${p.quantite <= 0 ? 'disabled' : ''}">
                                    <i class="bi bi-cart-plus me-2"></i> Ajouter au panier
                                </a>
                            </div>
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
