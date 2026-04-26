<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mon Panier - ShopPro</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">
</head>
<body class="bg-light">
    <jsp:include page="header_client.jsp" />
    
    <div class="container">
        <h2 class="mb-4">Récapitulatif de votre panier</h2>
        
        <c:choose>
            <c:when test="${empty panier}">
                <div class="text-center py-5">
                    <i class="bi bi-cart-x fs-1 text-muted"></i>
                    <h4 class="mt-3 text-muted">Votre panier est vide</h4>
                    <a href="catalogue" class="btn btn-primary mt-3">Retour au catalogue</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="card shadow-sm border-0">
                    <div class="card-body">
                        <table class="table align-middle">
                            <thead>
                                <tr>
                                    <th>Produit</th>
                                    <th>Prix Unitaire</th>
                                    <th>Quantité</th>
                                    <th>Sous-total</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:set var="total" value="0" />
                                <c:forEach items="${panier.values()}" var="item">
                                    <tr>
                                        <td>
                                            <strong>${item.produit.nom}</strong>
                                        </td>
                                        <td><fmt:formatNumber value="${item.produit.prix}" type="currency" currencySymbol="DT" /></td>
                                        <td>${item.quantite}</td>
                                        <td><fmt:formatNumber value="${item.sousTotal}" type="currency" currencySymbol="DT" /></td>
                                    </tr>
                                    <c:set var="total" value="${total + item.sousTotal}" />
                                </c:forEach>
                            </tbody>
                            <tfoot class="table-light">
                                <tr>
                                    <td colspan="3" class="text-end fw-bold fs-5">Total Général :</td>
                                    <td class="fw-bold fs-5 text-primary">
                                        <fmt:formatNumber value="${total}" type="currency" currencySymbol="DT" />
                                    </td>
                                </tr>
                            </tfoot>
                        </table>
                        
                        <div class="d-flex justify-content-between mt-4">
                            <a href="viderPanier" class="btn btn-outline-danger" onclick="return confirm('Vider tout le panier ?')">
                                <i class="bi bi-trash me-2"></i> Vider le panier
                            </a>
                            <a href="#" class="btn btn-success px-5 disabled">
                                <i class="bi bi-check2-circle me-2"></i> Passer la commande
                            </a>
                        </div>
                    </div>
                </div>
            </c:otherwise>
        </c:choose>
    </div>
</body>
</html>
