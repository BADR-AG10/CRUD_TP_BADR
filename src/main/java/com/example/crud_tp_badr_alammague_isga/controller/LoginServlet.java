package com.example.demo_tp.controller;

import com.example.demo_tp.dao.UserDAO;
import com.example.demo_tp.Model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/loginServlet")
public class LoginServlet extends HttpServlet {

    private UserDAO userDAO;

    @Override
    public void init() {
        userDAO = new UserDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        String login = request.getParameter("login");
        String password = request.getParameter("password");
        // AJOUT : Récupération du rôle depuis le formulaire select
        String role = request.getParameter("role");

        try {
            if ("register".equals(action)) {
                // INSCRIPTION : On passe maintenant le rôle au DAO
                userDAO.enregistrerUtilisateur(login, password, role);
                request.setAttribute("successMessage", "Compte créé (" + role + ") ! Connectez-vous.");
                request.getRequestDispatcher("login.jsp").forward(request, response);

            } else {
                // CONNEXION
                User user = userDAO.verifierAuthentification(login, password);

                if (user != null) {
                    HttpSession session = request.getSession();
                    // L'objet user contient déjà le rôle s'il est bien récupéré dans verifierAuthentification
                    session.setAttribute("utilisateurConnecte", user);
                    response.sendRedirect("livres?action=list");
                } else {
                    request.setAttribute("errorMessage", "Identifiant ou mot de passe incorrect.");
                    request.getRequestDispatcher("login.jsp").forward(request, response);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            if (e.getMessage() != null && e.getMessage().contains("Duplicate")) {
                request.setAttribute("errorMessage", "Cet identifiant est déjà utilisé.");
                request.getRequestDispatcher("register.jsp").forward(request, response);
            } else {
                request.setAttribute("errorMessage", "Erreur Base de données : " + e.getMessage());
                // Si l'erreur arrive pendant l'inscription, on reste sur register.jsp
                String target = "register".equals(action) ? "register.jsp" : "login.jsp";
                request.getRequestDispatcher(target).forward(request, response);
            }
        }
    }
}