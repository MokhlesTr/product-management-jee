<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Produits</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    <style>
        .badge-success {
            background-color: #28a745;
            color: white;
            padding: 5px 10px;
            border-radius: 5px;
            font-size: 12px;
        }
        .badge-danger {
            background-color: #dc3545;
            color: white;
            padding: 5px 10px;
            border-radius: 5px;
            font-size: 12px;
        }
    </style>
</head>
<body>
<%@ include file="header.html" %>
<br><br>
<div class="container mt-5">
    
    <h1 class="text-center mb-4">Liste des Produits</h1>

    <form class="d-flex my-3" method="get" action="search">
        <input name="mc"
               value="${mc}"
               type="text"
               class="form-control mr-2"
               placeholder="Rechercher un produit..." />
        <button type="submit" class="btn btn-primary">
            Rechercher
        </button>
    </form>

    <c:if test="${empty listep}">
        <h2 class="alert alert-danger">
            Aucune liste de produits n'a été trouvée.
        </h2>
    </c:if>

    <c:if test="${not empty listep}">
        <table class="table table-bordered table-striped table-hover">
                <tr>
                    <th>Status</th>
                    <th>ID</th>
                    <th>Nom</th>
                    <th>Prix</th>
                    <th>Quantité</th>
                    <th>Action</th>
                </tr>
            <c:forEach items="${listep}" var="p" varStatus="s">
                <tr class="${s.index %2 ==0 ?'table-secondary':''}">
                    <td>
                        <c:if test="${s.first}">
                            <span class="badge badge-success">Premier</span>
                        </c:if>
                        <c:if test="${s.last}">
                            <span class="badge badge-danger">Dernier</span>
                        </c:if>
                    </td>
                    <td>${p.id}</td>
                    <td>${p.nom}</td>
                    <td>${p.prix} €</td>
                    <td>
	                    <c:if test="${p.quantite > 0}"><span class="badge bg-success">En stock</span></c:if>
						<c:if test="${p.quantite == 0}"><span class="badge bg-danger">Rupture de stock</span></c:if>
                    </td>
                    <td>
                        <a href="delete?id=${p.id}" class="btn btn-danger btn-sm">
                            <span class="fa fa-trash"></span>
                        </a>
                        <a href="edit?id=${p.id}" class="btn btn-warning btn-sm">
                            <span class="fa fa-edit"></span>
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </table>
        </c:if>
    
    <a href="ajout" class="btn btn-success mt-3">
        <span class="fa fa-plus"></span> Ajouter un produit
    </a>
    
</div>
</body>
</html>