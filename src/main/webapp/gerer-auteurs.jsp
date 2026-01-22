<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des Auteurs - BiblioPro</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">

    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/css/auteurs.css">
</head>
<body class="container mt-4">

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2>Gestion des Auteurs</h2>
    <a href="livres?action=list" class="btn btn-secondary">Retour aux Livres</a>
</div>

<div class="card mb-4 shadow-sm">
    <div class="card-header ${auteur != null ? 'bg-warning' : 'bg-success'} text-white">
        <h5 class="m-0">${auteur != null ? "Modifier l'Auteur" : "Ajouter un nouvel Auteur"}</h5>
        </div>
        <div class="card-body">
        <form action="auteurs" method="post" class="row g-3">
        <input type="hidden" name="action" value="${auteur != null ? 'update' : 'add'}">

        <div class="col-md-2">
        <label class="form-label">Matricule</label>
        <input type="number" name="matricule" class="form-control" value="${auteur.matricule}" ${auteur != null ? 'readonly' : ''} required>
        </div>
        <div class="col-md-3">
        <label class="form-label">Nom</label>
        <input type="text" name="nom" class="form-control" value="${auteur.nom}" required>
                </div>
                <div class="col-md-3">
                        <label class="form-label">Prénom</label>
                <input type="text" name="prenom" class="form-control" value="${auteur.prenom}" required>
                </div>
                <div class="col-md-2">
                <label class="form-label">Genre</label>
                <select name="genre" class="form-select">
                <option value="Masculin" ${auteur.genre == 'Masculin' ? 'selected' : ''}>Masculin</option>
        <option value="Féminin" ${auteur.genre == 'Féminin' ? 'selected' : ''}>Féminin</option>
        </select>
        </div>
        <div class="col-md-2 d-flex align-items-end">
        <button type="submit" class="btn ${auteur != null ? 'btn-warning' : 'btn-success'} w-100">
        ${auteur != null ? "Mettre à jour" : "Enregistrer"}
                </button>
        </div>
        </form>
        <c:if test="${auteur != null}">
        <div class="mt-2">
        <a href="auteurs?action=list" class="text-decoration-none">Annuler la modification</a>
        </div>
        </c:if>
        </div>
        </div>

        <div class="table-responsive">
        <table class="table table-bordered table-hover">
        <thead class="table-dark">
        <tr>
        <th>Matricule</th>
                <th>Nom</th>
        <th>Prénom</th>
        <th>Genre</th>
        <th>Actions</th>
        </tr>
                </thead>
                <tbody>
        <c:forEach var="a" items="${listeAuteurs}">
        <tr>
        <td>${a.matricule}</td>
        <td>${a.nom}</td>
        <td>${a.prenom}</td>
        <td>${a.genre}</td>
        <td>
        <a href="auteurs?action=showEditForm&matricule=${a.matricule}" class="btn btn-sm btn-outline-warning">Modifier</a>
        <a href="auteurs?action=delete&matricule=${a.matricule}" class="btn btn-sm btn-outline-danger" onclick="return confirm('Supprimer cet auteur ?')">Supprimer</a>
        </td>
        </tr>
        </c:forEach>
        </tbody>
        </table>
        </div>
        </body>
        </html>