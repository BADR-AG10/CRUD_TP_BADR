<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Inscription - BiblioPro</title>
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

        .register-card {
            background: white;
            border: none;
            border-radius: 20px;
            box-shadow: 0 15px 35px rgba(0,0,0,0.2);
            width: 100%;
            max-width: 400px;
            padding: 40px;
            transition: transform 0.3s ease;
        }

        .register-header h2 {
            font-weight: 600;
            color: #333;
            margin-bottom: 10px;
        }

        .form-control, .form-select {
            border-radius: 10px;
            padding: 12px 15px;
            border: 1px solid #e1e1e1;
            margin-bottom: 15px;
        }

        .form-control:focus, .form-select:focus {
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.25);
            border-color: #667eea;
        }

        .btn-register {
            background: linear-gradient(to right, #28a745, #218838); /* Vert pour différencier de la connexion */
            border: none;
            border-radius: 10px;
            padding: 12px;
            font-weight: 600;
            color: white;
            width: 100%;
            transition: all 0.3s ease;
            letter-spacing: 1px;
        }

        .btn-register:hover {
            opacity: 0.9;
            transform: scale(1.02);
            color: white;
        }

        .back-link {
            display: block;
            text-align: center;
            margin-top: 20px;
            text-decoration: none;
            color: #667eea;
            font-weight: 600;
            font-size: 14px;
            transition: 0.3s;
        }

        .back-link:hover {
            color: #764ba2;
            text-decoration: underline;
        }

        .alert {
            border-radius: 10px;
            font-size: 14px;
        }
    </style>
</head>
<body>

<div class="register-card">
    <div class="register-header text-center">
        <h2>Inscription</h2>
        <p class="text-muted small">Créez votre compte pour commencer</p>
    </div>

    <% if(request.getAttribute("errorMessage") != null) { %>
    <div class="alert alert-danger py-2 text-center">
        <%= request.getAttribute("errorMessage") %>
    </div>
    <% } %>

    <form action="loginServlet" method="POST">
        <input type="hidden" name="action" value="register">

        <div class="mb-1">
            <label class="form-label small fw-bold text-secondary">Identifiant</label>
            <input type="text" name="login" class="form-control" placeholder="Choisissez un login" required>
        </div>

        <div class="mb-1">
            <label class="form-label small fw-bold text-secondary">Mot de passe</label>
            <input type="password" name="password" class="form-control" placeholder="••••••••" required>
        </div>

        <div class="mb-3">
            <label class="form-label small fw-bold text-secondary">Type de compte</label>
            <select name="role" class="form-select" required>
                <option value="Visiteur">Visiteur (Lecture seule)</option>
                <option value="Admin">Administrateur (Gestion complète)</option>
            </select>
        </div>

        <button type="submit" class="btn btn-register">S'INSCRIRE</button>
    </form>

    <a href="login.jsp" class="back-link">← Retour à la connexion</a>
</div>

</body>
</html>