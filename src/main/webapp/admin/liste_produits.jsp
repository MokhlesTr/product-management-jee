<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des Produits - Admin</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">
</head>
<body class="bg-light">
    <jsp:include page="header_admin.jsp" />
    
    <div class="container">
        <div class="card shadow-sm border-0">
            <div class="card-header bg-white py-3 d-flex justify-content-between align-items-center">
                <h5 class="mb-0">Liste des Produits</h5>
                <form action="liste" method="get" class="d-flex">
                    <input type="text" name="mc" value="${mc}" class="form-control form-control-sm me-2" placeholder="Rechercher...">
                    <button type="submit" class="btn btn-primary btn-sm">Filtrer</button>
                </form>
            </div>
            <div class="card-body">
                <div class="table-responsive">
                    <table class="table table-hover align-middle">
                        <thead class="table-light">
                            <tr>
                                <th>ID</th>
                                <th>Désignation</th>
                                <th>Prix</th>
                                <th>Quantité</th>
                                <th class="text-end">Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach items="${listep}" var="p">
                                <tr>
                                    <td>${p.id}</td>
                                    <td><strong>${p.nom}</strong></td>
                                    <td><fmt:formatNumber value="${p.prix}" type="currency" currencySymbol="DT" /></td>
                                    <td>
                                        <span class="badge ${p.quantite < 5 ? 'bg-danger' : 'bg-info'}">
                                            ${p.quantite}
                                        </span>
                                    </td>
                                    <td class="text-end">
                                        <a href="edit?id=${p.id}" class="btn btn-warning btn-sm">
                                            <i class="bi bi-pencil"></i>
                                        </a>
                                        <a href="delete?id=${p.id}" class="btn btn-danger btn-sm" onclick="return confirm('Supprimer ce produit ?')">
                                            <i class="bi bi-trash"></i>
                                        </a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
