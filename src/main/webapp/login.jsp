<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Connexion - BiblioPro</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
            margin: 0;
        }

        .login-card {
            background: white;
            border: none;
            border-radius: 20px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.2);
            width: 100%;
            max-width: 400px;
            padding: 40px;
            transition: transform 0.3s ease;
        }

        .login-header h2 {
            font-weight: 600;
            color: #333;
            margin-bottom: 10px;
        }

        .form-control {
            border-radius: 10px;
            padding: 12px 15px;
            border: 1px solid #e1e1e1;
            margin-bottom: 15px;
        }

        .btn-login {
            background: linear-gradient(to right, #667eea, #764ba2);
            border: none;
            border-radius: 10px;
            padding: 12px;
            font-weight: 600;
            color: white;
            width: 100%;
            transition: all 0.3s ease;
        }

        .btn-login:hover {
            opacity: 0.9;
            transform: scale(1.02);
            color: white;
        }

        /* Style du bouton Créer un compte pour qu'il ressemble à un bouton Bootstrap */
        .btn-register {
            background-color: white;
            border: 2px solid #28a745;
            color: #28a745 !important;
            border-radius: 10px;
            padding: 12px;
            text-decoration: none;
            display: block;
            text-align: center;
            font-weight: 600;
            width: 100%;
            transition: all 0.3s ease;
        }

        .btn-register:hover {
            background-color: #28a745;
            color: white !important;
        }

        .divider {
            position: relative;
            text-align: center;
            margin: 25px 0;
        }

        .divider::before {
            content: "";
            position: absolute;
            top: 50%;
            left: 0;
            right: 0;
            height: 1px;
            background: #eee;
            z-index: 1;
        }

        .divider span {
            background: white;
            padding: 0 15px;
            position: relative;
            z-index: 2;
            color: #aaa;
            font-size: 11px;
            letter-spacing: 1px;
        }
    </style>
</head>
<body>

<div class="login-card">
    <div class="login-header text-center">
        <h2>Bienvenue</h2>
        <p class="text-muted small">Accédez à votre espace de gestion</p>
    </div>

    <%-- Affichage des messages dynamiques --%>
    <% if(request.getAttribute("errorMessage") != null) { %>
    <div class="alert alert-danger py-2 text-center small">
        <%= request.getAttribute("errorMessage") %>
    </div>
    <% } %>

    <% if(request.getAttribute("successMessage") != null) { %>
    <div class="alert alert-success py-2 text-center small">
        <%= request.getAttribute("successMessage") %>
    </div>
    <% } %>

    <form action="loginServlet" method="POST">
        <input type="hidden" name="action" value="login">

        <div class="mb-2">
            <label class="form-label small fw-bold text-secondary">Identifiant</label>
            <input type="text" name="login" class="form-control" placeholder="votre@email.com" required>
        </div>

        <div class="mb-3">
            <label class="form-label small fw-bold text-secondary">Mot de passe</label>
            <input type="password" name="password" class="form-control" placeholder="••••••••" required>
        </div>

        <button type="submit" class="btn btn-login">SE CONNECTER</button>
    </form>

    <div class="divider">
        <span>PAS ENCORE DE COMPTE ?</span>
    </div>

    <a href="register.jsp" class="btn-register">CRÉER UN COMPTE</a>
</div>

</body>
</html>