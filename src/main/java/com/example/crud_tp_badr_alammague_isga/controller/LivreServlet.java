package com.example.demo_tp.controller;

import com.example.demo_tp.dao.LivreDAO;
import com.example.demo_tp.Model.Livre;
import com.example.demo_tp.Model.Auteur;
import com.example.demo_tp.Model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/livres")
public class LivreServlet extends HttpServlet {
    private LivreDAO livreDAO;

    @Override
    public void init() {
        livreDAO = new LivreDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("utilisateurConnecte");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String action = request.getParameter("action");
        if (action == null) action = "list";

        try {
            switch (action) {
                case "new":
                    if (!"Admin".equals(user.getRole())) {
                        accessDenied(request, response);
                    } else {
                        request.setAttribute("listeAuteurs", livreDAO.listerTousLesAuteurs());
                        request.getRequestDispatcher("formulaire-livre.jsp").forward(request, response);
                    }
                    break;
                case "edit":
                    if (!"Admin".equals(user.getRole())) {
                        accessDenied(request, response);
                    } else {
                        showEditForm(request, response);
                    }
                    break;
                case "delete":
                    if (!"Admin".equals(user.getRole())) {
                        accessDenied(request, response);
                    } else {
                        int isbn = Integer.parseInt(request.getParameter("id"));
                        livreDAO.supprimerLivre(isbn);
                        response.sendRedirect("livres?action=list");
                    }
                    break;
                case "list":
                default:
                    listLivres(request, response);
                    break;
            }
        } catch (SQLException ex) {
            throw new ServletException(ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("utilisateurConnecte");

        if (user == null || !"Admin".equals(user.getRole())) {
            response.sendRedirect("login.jsp");
            return;
        }

        String action = request.getParameter("action");

        try {
            // --- RÉCUPÉRATION DES PARAMÈTRES (NOMS SYNCHRONISÉS AVEC LA JSP) ---
            int isbn = Integer.parseInt(request.getParameter("isbn"));
            String titre = request.getParameter("titre");
            String description = request.getParameter("description");

            // CORRECTION : Correspond à name="date_edition" dans la JSP
            String dateStr = request.getParameter("date_edition");

            String editeur = request.getParameter("editeur");

            // CORRECTION : Correspond à name="matricule" dans la JSP
            String matriculeStr = request.getParameter("matricule");

            // Validation des données critiques
            if (dateStr == null || dateStr.isEmpty() || matriculeStr == null || matriculeStr.isEmpty()) {
                throw new IllegalArgumentException("La date d'édition ou l'auteur est manquant.");
            }

            // Conversion des types
            Date dateEdition = Date.valueOf(dateStr);
            int matriculeAuteur = Integer.parseInt(matriculeStr);

            // Création de l'objet métier
            Livre livre = new Livre(isbn, titre, description, dateEdition, editeur, matriculeAuteur);

            // Choix de l'opération DAO
            if ("update".equals(action)) {
                livreDAO.modifierLivre(livre);
                session.setAttribute("successMessage", "Livre mis à jour avec succès !");
            } else {
                livreDAO.ajouterLivre(livre);
                session.setAttribute("successMessage", "Nouveau livre ajouté au catalogue !");
            }

            response.sendRedirect("livres?action=list");

        } catch (Exception ex) {
            ex.printStackTrace();
            try {
                // En cas d'erreur, on recharge les auteurs pour le formulaire
                request.setAttribute("listeAuteurs", livreDAO.listerTousLesAuteurs());
                request.setAttribute("errorMessage", "Erreur d'enregistrement : " + ex.getMessage());
                request.getRequestDispatcher("formulaire-livre.jsp").forward(request, response);
            } catch (SQLException e) {
                throw new ServletException(e);
            }
        }
    }

    private void listLivres(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
        String titre = request.getParameter("searchTitre");
        String auteur = request.getParameter("searchAuteur");
        String date = request.getParameter("searchDate");

        List<Livre> listLivre = livreDAO.chercherLivres(titre, auteur, date);
        request.setAttribute("listLivre", listLivre);
        request.getRequestDispatcher("liste-livres.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response) throws SQLException, ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam != null) {
            int isbn = Integer.parseInt(idParam);
            Livre existingLivre = livreDAO.getLivreByIsbn(isbn);
            request.setAttribute("listeAuteurs", livreDAO.listerTousLesAuteurs());
            request.setAttribute("livre", existingLivre);
            request.getRequestDispatcher("formulaire-livre.jsp").forward(request, response);
        }
    }

    private void accessDenied(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("errorMessage", "Accès refusé : Action réservée aux administrateurs !");
        try {
            listLivres(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}