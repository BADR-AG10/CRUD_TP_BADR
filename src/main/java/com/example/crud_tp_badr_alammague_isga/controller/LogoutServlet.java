package com.example.demo_tp.controller;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        // 1. Récupérer la session actuelle sans en créer une nouvelle
        HttpSession session = request.getSession(false);

        if (session != null) {
            // 2. Supprimer toutes les données de la session (l'utilisateur est déconnecté)
            session.invalidate();
        }

        // 3. Rediriger vers la page de login
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        // Rediriger vers le doGet au cas où le bouton de déconnexion est dans un formulaire
        doGet(request, response);
    }
}