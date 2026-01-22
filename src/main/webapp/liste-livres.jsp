<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<%-- 1. Configuration de la langue (Session-based) --%>
<c:set var="lang" value="${not empty param.lang ? param.lang : (not empty sessionScope.lang ? sessionScope.lang : 'fr')}" scope="session" />
<fmt:setLocale value="${lang}" />
<fmt:setBundle basename="messages" />

<!DOCTYPE html>
<html lang="${lang}">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title><fmt:message key="app.title" /> - <fmt:message key="book.list" /></title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body { background-color: #f4f7f6; }
        .navbar-custom { background-color: #2c3e50; color: white; }
        .table-container { background: white; border-radius: 12px; padding: 25px; box-shadow: 0 10px 25px rgba(0,0,0,0.05); }
        .btn-action { transition: transform 0.2s; }
        .btn-action:hover { transform: scale(1.05); }
    </style>
</head>
<body style="background: linear-gradient(rgba(0,0,0,0.6), rgba(0,0,0,0.6)),
url('${pageContext.request.contextPath}/image/gg.png');
background-size: cover;
background-position: center;
background-attachment: fixed;
min-height: 100vh;">

<nav class="navbar navbar-custom shadow-sm mb-4">
    <div class="container d-flex justify-content-between align-items-center p-2">
        <h4 class="m-0"><fmt:message key="app.title" /></h4>

        <div class="d-flex align-items-center">
            <div class="btn-group btn-group-sm me-4 shadow-sm">
                <a href="?lang=fr" class="btn btn-outline-light ${lang == 'fr' ? 'active' : ''}">FR</a>
                <a href="?lang=en" class="btn btn-outline-light ${lang == 'en' ? 'active' : ''}">EN</a>
            </div>

            <div class="text-end text-white border-start ps-3">
                <span class="me-3 small">
                    <fmt:message key="user.welcome" />, <strong>${sessionScope.utilisateurConnecte.login}</strong>
                    <span class="badge bg-info text-dark ms-1">${sessionScope.utilisateurConnecte.role}</span>
                </span>
                <a href="loginServlet?action=logout" class="btn btn-sm btn-danger px-3"><fmt:message key="auth.logout" /></a>
            </div>
        </div>
    </div>
</nav>

<div class="container">

    <c:if test="${not empty errorMessage}">
        <div class="alert alert-danger alert-dismissible fade show shadow-sm" role="alert">
                ${errorMessage}
            <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
        </div>
    </c:if>

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2 class="fw-bold" style="color: #16C6F7 !important;"><fmt:message key="book.catalog" /></h2>
        <div>
            <c:if test="${sessionScope.utilisateurConnecte.role == 'Admin'}">
                <a href="auteurs?action=list" class="btn btn-outline-primary me-2 fw-semibold shadow-sm">
                    <fmt:message key="nav.manage_authors" />
                </a>
                <a href="livres?action=new" class="btn btn-success fw-semibold shadow-sm px-4">
                    + <fmt:message key="book.add" />
                </a>
            </c:if>
        </div>
    </div>

    <div class="card border-0 shadow-sm mb-4">
        <div class="card-body bg-light rounded shadow-inner">
            <form action="livres" method="get" class="row g-3 align-items-end">
                <input type="hidden" name="action" value="search">
                <div class="col-md-4">
                    <label class="form-label fw-semibold text-muted small"><fmt:message key="field.title" /></label>
                    <input type="text" name="searchTitre" class="form-control" placeholder="..." value="${param.searchTitre}">
                </div>
                <div class="col-md-3">
                    <label class="form-label fw-semibold text-muted small"><fmt:message key="field.author" /></label>
                    <input type="text" name="searchAuteur" class="form-control" placeholder="..." value="${param.searchAuteur}">
                </div>
                <div class="col-md-3">
                    <label class="form-label fw-semibold text-muted small"><fmt:message key="field.date" /></label>
                    <input type="date" name="searchDate" class="form-control" value="${param.searchDate}">
                </div>
                <div class="col-md-2">
                    <button type="submit" class="btn btn-primary w-100 shadow-sm fw-bold">
                        <fmt:message key="btn.filter" />
                    </button>
                </div>
            </form>
        </div>
    </div>

    <div class="table-container shadow-sm mb-5">
        <div class="table-responsive">
            <table class="table table-hover align-middle mb-0">
                <thead class="table-dark">
                <tr>
                    <th class="py-3 px-4"><fmt:message key="field.isbn" /></th>
                    <th class="py-3"><fmt:message key="field.title" /></th>
                    <th class="py-3"><fmt:message key="field.publisher" /></th>
                    <th class="py-3"><fmt:message key="field.date" /></th>
                    <th class="py-3"><fmt:message key="field.author_id" /></th>
                    <th class="py-3 text-center"><fmt:message key="field.actions" /></th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="livre" items="${listLivre}">
                    <tr>
                        <td class="px-4 fw-bold text-primary">${livre.isbn}</td>
                        <td class="fw-semibold">${livre.titre}</td>
                        <td><span class="badge rounded-pill bg-light text-dark border">${livre.editeur}</span></td>
                        <td>${livre.dateEdition}</td>
                        <td><span class="text-muted">${livre.matriculeAuteur}</span></td>
                        <td class="text-center">
                            <c:choose>
                                <c:when test="${sessionScope.utilisateurConnecte.role == 'Admin'}">
                                    <a href="livres?action=edit&id=${livre.isbn}" class="btn btn-sm btn-warning btn-action text-dark">
                                        <fmt:message key="btn.edit" />
                                    </a>
                                    <a href="livres?action=delete&id=${livre.isbn}"
                                       class="btn btn-sm btn-danger btn-action ms-1"
                                       onclick="return confirm('<fmt:message key="msg.confirm_delete" />')">
                                        <fmt:message key="btn.delete" />
                                    </a>
                                </c:when>
                                <c:otherwise>
                                    <span class="badge bg-secondary opacity-75 fw-normal"><fmt:message key="msg.no_action" /></span>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </c:forEach>

                <%-- Affichage si la liste est vide --%>
                <c:if test="${empty listLivre}">
                    <tr>
                        <td colspan="6" class="text-center py-5 text-muted italic">
                            <i class="bi bi-inbox fs-1 d-block mb-2"></i>
                            <fmt:message key="msg.empty_list" />
                        </td>
                    </tr>
                </c:if>
                </tbody>
            </table>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>