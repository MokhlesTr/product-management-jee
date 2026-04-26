<%@page import="entities.Produit"%>
<%@page import="java.util.List"%>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste des Produits</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
</head>
<body>
<%@ include file="header.html" %>
<br><br>
<div class="container mt-5">
    <%
        String mc = (String)request.getAttribute("mc");
        if (mc == null) mc = "";
    %>
    
	<p>Result: ${5 + 3}</p>

    <h1 class="text-center mb-4">Liste des Produits</h1>


    <form class="d-flex my-3" method="get" action="search">
        <input name="mc"
               value="<%= mc %>"
               type="text"
               class="form-control mr-2"
               placeholder="Rechercher un produit..." />
        <button type="submit" class="btn btn-primary">
            Rechercher
        </button>
    </form>

    <%
        List<Produit> liste = (List<Produit>) request.getAttribute("listep");

        if (liste == null) {
    %>
        <div class="alert alert-danger">
            <strong>Erreur :</strong> Aucune liste de produits n'a été trouvée.
        </div>
    <%
        } else if (liste.isEmpty()) {
    %>
        <div class="alert alert-warning">
            <strong>Information :</strong> Aucun produit trouvé.
        </div>
    <%
        } else {
    %>

    <table class="table table-bordered table-striped table-hover">
        <thead class="thead-dark">
            <tr>
                <th>ID</th>
                <th>Nom</th>
                <th>Prix</th>
                <th>Quantité</th>
                <th>Action</th>
            </tr>
        </thead>
        <tbody>
            <% for (Produit p : liste) { %>
            <tr>
                <td><%= p.getId() %></td>
                <td><%= p.getNom() %></td>
                <td><%= String.format("%.2f", p.getPrix()) %></td>
                <td><%= p.getQuantite() %></td>
                <td>
                    <a href="delete?id=<%= p.getId() %>" class="btn btn-danger">
                        <span class="fa fa-trash"></span>
                    </a>
                    <a href="edit?id=<%= p.getId() %>" class="btn btn-warning">
                        <span class="fa fa-edit"></span>
                    </a>
                </td>
            </tr>
            <% } %>
        </tbody>
    </table>

    <div class="alert alert-info mt-3">
        Total : <%= liste.size() %> produit(s)
    </div>

    <%
        }
    %>

</div>
</body>
</html>