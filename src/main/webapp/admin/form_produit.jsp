<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>${mode == 'edit' ? 'Modifier' : 'Ajouter'} Produit</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <jsp:include page="header_admin.jsp" />
    
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card shadow-sm border-0">
                    <div class="card-header bg-white py-3">
                        <h5 class="mb-0">${mode == 'edit' ? 'Modifier le produit #' : 'Nouveau'} ${produit.id}</h5>
                    </div>
                    <div class="card-body p-4">
                        <form action="save" method="post">
                            <input type="hidden" name="id" value="${produit.id}">
                            
                            <div class="mb-3">
                                <label class="form-label">Désignation</label>
                                <input type="text" name="nom" class="form-control" value="${produit.nom}" required>
                            </div>
                            
                            <div class="mb-3">
                                <label class="form-label">Prix (DT)</label>
                                <div class="input-group">
                                    <input type="number" step="0.01" name="prix" class="form-control" value="${produit.prix}" required>
                                    <span class="input-group-text">DT</span>
                                </div>
                            </div>
                            
                            <div class="mb-3">
                                <label class="form-label">Quantité en stock</label>
                                <input type="number" name="quantite" class="form-control" value="${produit.quantite}" required>
                            </div>
                            
                            <div class="d-flex justify-content-between mt-4">
                                <a href="liste" class="btn btn-outline-secondary">Annuler</a>
                                <button type="submit" class="btn btn-primary px-4">
                                    ${mode == 'edit' ? 'Enregistrer les modifications' : 'Ajouter le produit'}
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
