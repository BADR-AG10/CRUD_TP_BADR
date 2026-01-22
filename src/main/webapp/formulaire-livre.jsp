<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <title>${livre != null ? "Modifier" : "Ajouter"} - Gestion Livres</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.0/font/bootstrap-icons.css">

    <style>
        body {
            font-family: 'Inter', sans-serif;
            /* Utilisation de l'image locale avec le filtre sombre */
            background: linear-gradient(rgba(0,0,0,0.6), rgba(0,0,0,0.6)),
            url('${pageContext.request.contextPath}/images/background.jpg');
            background-size: cover;
            background-position: center;
            background-attachment: fixed;
            min-height: 100vh;
            color: #f8f9fa;
        }

        .card {
            background: rgba(255, 255, 255, 0.95);
            border: none;
            border-radius: 20px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.3);
            color: #334155;
            backdrop-filter: blur(5px);
        }

        .card-header {
            border-radius: 20px 20px 0 0 !important;
            padding: 20px;
            font-weight: 700;
            text-transform: uppercase;
            letter-spacing: 1px;
        }

        .form-label {
            font-weight: 600;
            font-size: 0.9rem;
            color: #475569;
        }

        .form-control, .form-select {
            border-radius: 10px;
            padding: 10px 15px;
            border: 1px solid #e2e8f0;
            background-color: #f8fafc;
        }

        .form-control:focus, .form-select:focus {
            box-shadow: 0 0 0 3px rgba(79, 70, 229, 0.2);
            border-color: #4f46e5;
        }

        .btn-submit {
            padding: 12px 30px;
            border-radius: 10px;
            font-weight: 600;
            transition: all 0.3s ease;
        }

        .btn-submit:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(0,0,0,0.2);
        }

        /* Style spécifique pour le titre rouge comme demandé précédemment */
        .title-red {
            color: #ff4d4d !important;
            text-shadow: 1px 1px 2px rgba(0,0,0,0.1);
        }
    </style>
</head>
<body class="py-5">

<div class="container">
    <div class="row justify-content-center">
        <div class="col-md-8">
            <div class="card overflow-hidden">
                <div class="card-header ${livre != null ? 'bg-warning' : 'bg-primary'} text-white d-flex align-items-center">
                    <i class="bi ${livre != null ? 'bi-pencil-square' : 'bi-plus-circle'} me-2 fs-4"></i>
                    <h3 class="mb-0 fs-5">${livre != null ? "Modifier le Livre" : "Ajouter un nouveau Livre"}</h3>
                </div>

                <div class="card-body p-4 p-md-5">
                    <form action="livres" method="post">
                        <input type="hidden" name="action" value="${livre != null ? 'update' : 'add'}">

                        <div class="row">
                            <div class="col-md-4 mb-3">
                                <label class="form-label">ISBN (Identifiant unique)</label>
                                <input type="number" name="isbn" class="form-control fw-bold text-primary"
                                       value="${livre.isbn}" ${livre != null ? 'readonly' : ''} required>
                            </div>
                            <div class="col-md-8 mb-3">
                                <label class="form-label">Titre du Livre</label>
                                <input type="text" name="titre" class="form-control"
                                       placeholder="Entrez le titre complet" value="${livre.titre}" required>
                            </div>
                        </div>

                        <div class="mb-3">
                            <label class="form-label">Description / Résumé</label>
                            <textarea name="description" class="form-control" rows="3"
                                      placeholder="Bref résumé du livre...">${livre.description}</textarea>
                        </div>

                        <div class="row mb-3">
                            <div class="col-md-6">
                                <label class="form-label">Date d'édition</label>
                                <div class="input-group">
                                    <span class="input-group-text bg-white"><i class="bi bi-calendar-event"></i></span>
                                    <input type="date" name="date_edition" class="form-control"
                                           value="${livre.dateEdition}" required>
                                </div>
                            </div>
                            <div class="col-md-6">
                                <label class="form-label">Éditeur</label>
                                <select name="editeur" class="form-select">
                                    <option value="ENI" ${livre.editeur == 'ENI' ? 'selected' : ''}>ENI Editions</option>
                                    <option value="DUNOD" ${livre.editeur == 'DUNOD' ? 'selected' : ''}>DUNOD</option>
                                    <option value="EYROLLES" ${livre.editeur == 'EYROLLES' ? 'selected' : ''}>EYROLLES</option>
                                </select>
                            </div>
                        </div>

                        <div class="mb-4">
                            <label class="form-label title-red">Auteur du livre</label>
                            <div class="input-group">
                                <span class="input-group-text bg-white"><i class="bi bi-person-badge"></i></span>
                                <select name="matricule" class="form-select border-start-0" required>
                                    <option value="">-- Sélectionner l'auteur --</option>
                                    <c:forEach var="aut" items="${listeAuteurs}">
                                        <option value="${aut.matricule}" ${livre.matriculeAuteur == aut.matricule ? 'selected' : ''}>
                                                ${aut.nom} ${aut.prenom}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            <c:if test="${empty listeAuteurs}">
                                <div class="text-danger mt-2 small">
                                    <i class="bi bi-exclamation-triangle-fill"></i> Aucun auteur n'est enregistré.
                                </div>
                            </c:if>
                        </div>

                        <hr class="my-4 text-muted">

                        <div class="d-flex justify-content-between align-items-center">
                            <a href="livres?action=list" class="btn btn-light text-secondary fw-bold px-4">
                                <i class="bi bi-arrow-left me-1"></i> Annuler
                            </a>
                            <button type="submit" class="btn ${livre != null ? 'btn-warning' : 'btn-primary'} btn-submit px-5 shadow">
                                <i class="bi bi-check2-circle me-1"></i>
                                ${livre != null ? "Mettre à jour" : "Enregistrer le livre"}
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>