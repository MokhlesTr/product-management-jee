<!-- header.html -->
<%@page import="entities.Produit"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body>
<%@ include file="header.html" %>
<br><br>

<% String action=(String)request.getAttribute("action");

	Produit p=(Produit)request.getAttribute("produit");

%>


<div class="container">
    <div class="card">
        <div>
            <div class="card-header">
                <h2 class="text text-primary">
                    <i class="fas fa-plus-circle"></i> Ajouter Produit
                </h2>
            </div>  
            <div class="card-body">
                <form method="post" action="save">
                <input type="hidden" name="id" value="<%=p.getId()%>">
                    <!-- Champ ID (auto-généré ou optionnel) -->
                    <div class="form-group">

                    <!-- Champ Nom -->
                    <div class="form-group">
                        <label for="nom">
                            <i class="fas fa-tag"></i> Nom du produit:
                        </label>
                        <input type="text" 
                               class="form-control" 
                               id="nom" 
                               name="nom" 
                               placeholder="Entrez le nom du produit"
                               value="<%=p.getNom()%>"
                               required>
                    </div>

                    <!-- Champ Prix -->
                    <div class="form-group">
                        <label for="prix">
                            <i class="fas fa-dollar-sign"></i> Prix:
                        </label>
                        <div class="input-group">
                            <div class="input-group-prepend">
                                <span class="input-group-text">$</span>
                            </div>
                            <input type="number" 
                                   step="0.01" 
                                   class="form-control" 
                                   id="prix" 
                                   name="prix" 
                                   value="<%=p.getPrix()%>"
                                   placeholder="0.00"
                                   required>
                        </div>
                    </div>

                    <!-- Champ Quantité -->
                    <div class="form-group">
                        <label for="quantite">
                            <i class="fas fa-boxes"></i> Quantité:
                        </label>
                        <input type="number" 
                               class="form-control" 
                               id="quantite" 
                               name="quantite" 
                               placeholder="Entrez la quantité"
                               value="<%=p.getQuantite()%>"
                               required>
                    </div>

                    <!-- Boutons d'action -->
                    <div class="form-group text-center">
                        <button type="submit" class="btn btn-primary">
                            <i class="fas fa-save"></i> <%= action %>
                        </button>
                    </div>
                </form>
            </div>
        </div>
    </div>
</div>

<!-- Scripts Bootstrap et dépendances -->
<script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.5.4/dist/umd/popper.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>
</body>
</html>