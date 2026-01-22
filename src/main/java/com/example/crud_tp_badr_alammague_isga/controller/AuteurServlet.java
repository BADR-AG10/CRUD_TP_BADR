package com.example.demo_tp.controller;

import com.example.demo_tp.dao.AuteurDAO;
import com.example.demo_tp.Model.Auteur;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/auteurs")
public class AuteurServlet extends HttpServlet {

    private AuteurDAO auteurDAO;

    @Override
    public void init() {
        auteurDAO = new AuteurDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "list":
                    listerAuteurs(request, response);
                    break;
                case "showEditForm":
                    showEditForm(request, response);
                    break;
                case "delete":
                    deleteAuteur(request, response);
                    break;
                default:
                    listerAuteurs(request, response);
                    break;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new ServletException("Erreur lors de la récupération des données", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");

        try {
            // Récupération et nettoyage des données (trim pour éviter les erreurs de taille)
            int matricule = Integer.parseInt(request.getParameter("matricule").trim());
            String nom = request.getParameter("nom").trim();
            String prenom = request.getParameter("prenom").trim();
            String genre = request.getParameter("genre").trim();

            Auteur auteur = new Auteur(matricule, nom, prenom, genre);

            if ("update".equals(action)) {
                auteurDAO.modifierAuteur(auteur);
            } else {
                // Par défaut, si l'action n'est pas "update", c'est un ajout ("add")
                auteurDAO.ajouterAuteur(auteur);
            }

            // Redirection vers la liste pour voir les changements
            response.sendRedirect("auteurs?action=list");

        } catch (SQLException e) {
            e.printStackTrace();
            // C'est ici que l'erreur "Data truncated" sera détaillée dans la console
            throw new ServletException("Erreur SQL lors de l'enregistrement : " + e.getMessage(), e);
        } catch (NumberFormatException e) {
            throw new ServletException("Format de matricule invalide", e);
        }
    }

    private void listerAuteurs(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        List<Auteur> liste = auteurDAO.listerTous();
        request.setAttribute("listeAuteurs", liste);
        request.getRequestDispatcher("gerer-auteurs.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {
        int matricule = Integer.parseInt(request.getParameter("matricule"));
        Auteur auteurExistant = auteurDAO.getAuteurByMatricule(matricule);

        // On envoie l'objet auteur à modifier ET la liste complète pour l'affichage en dessous
        request.setAttribute("auteur", auteurExistant);
        request.setAttribute("listeAuteurs", auteurDAO.listerTous());

        request.getRequestDispatcher("gerer-auteurs.jsp").forward(request, response);
    }

    private void deleteAuteur(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {
        int matricule = Integer.parseInt(request.getParameter("matricule"));
        auteurDAO.supprimerAuteur(matricule);
        response.sendRedirect("auteurs?action=list");
    }
}