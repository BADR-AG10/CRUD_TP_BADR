package com.example.demo_tp.dao;

import com.example.demo_tp.Model.Livre;
import com.example.demo_tp.Model.Auteur;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LivreDAO {
    private String url = "jdbc:mysql://localhost:3307/gr1Tp1Db?useSSL=false&serverTimezone=UTC";
    private String user = "root";
    private String password = "12345678";

    protected Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(e);
        }
        return DriverManager.getConnection(url, user, password);
    }

    public List<Auteur> listerTousLesAuteurs() throws SQLException {
        List<Auteur> auteurs = new ArrayList<>();
        String sql = "SELECT * FROM AUTEUR ORDER BY nom ASC";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Auteur a = new Auteur();
                a.setMatricule(rs.getInt("matricule"));
                a.setNom(rs.getString("nom"));
                a.setPrenom(rs.getString("prenom"));
                auteurs.add(a);
            }
        }
        return auteurs;
    }

    // 1. AJOUTER avec LOGS
    public void ajouterLivre(Livre livre) throws SQLException {
        String sql = "INSERT INTO LIVRE (ISBN, titre, description, date_edition, editeur, matricule) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, livre.getIsbn());
            ps.setString(2, livre.getTitre());
            ps.setString(3, livre.getDescription());
            ps.setDate(4, livre.getDateEdition());
            ps.setString(5, livre.getEditeur());
            ps.setInt(6, livre.getMatriculeAuteur());

            int rows = ps.executeUpdate();
            System.out.println("DAO DEBUG: Livre inséré avec succès. Lignes affectées: " + rows);
        } catch (SQLException e) {
            System.err.println("DAO ERROR (Ajout): " + e.getMessage());
            throw e;
        }
    }

    // 2. MODIFIER avec LOGS
    public void modifierLivre(Livre livre) throws SQLException {
        String sql = "UPDATE LIVRE SET titre=?, description=?, date_edition=?, editeur=?, matricule=? WHERE ISBN=?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, livre.getTitre());
            ps.setString(2, livre.getDescription());
            ps.setDate(3, livre.getDateEdition());
            ps.setString(4, livre.getEditeur());
            ps.setInt(5, livre.getMatriculeAuteur());
            ps.setInt(6, livre.getIsbn());

            int rows = ps.executeUpdate();
            System.out.println("DAO DEBUG: Livre mis à jour. Lignes affectées: " + rows);
        } catch (SQLException e) {
            System.err.println("DAO ERROR (Modif): " + e.getMessage());
            throw e;
        }
    }

    public Livre getLivreByIsbn(int isbn) throws SQLException {
        Livre livre = null;
        String sql = "SELECT * FROM LIVRE WHERE ISBN = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, isbn);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    livre = new Livre();
                    livre.setIsbn(rs.getInt("ISBN"));
                    livre.setTitre(rs.getString("titre"));
                    livre.setDescription(rs.getString("description"));
                    livre.setDateEdition(rs.getDate("date_edition"));
                    livre.setEditeur(rs.getString("editeur"));
                    livre.setMatriculeAuteur(rs.getInt("matricule"));
                }
            }
        }
        return livre;
    }

    public void supprimerLivre(int isbn) throws SQLException {
        String sql = "DELETE FROM LIVRE WHERE ISBN = ?";
        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, isbn);
            ps.executeUpdate();
        }
    }

    public List<Livre> chercherLivres(String titre, String nomAuteur, String date) throws SQLException {
        List<Livre> livres = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT l.* FROM LIVRE l JOIN AUTEUR a ON l.matricule = a.matricule WHERE 1=1");

        if (titre != null && !titre.isEmpty()) sql.append(" AND l.titre LIKE ?");
        if (nomAuteur != null && !nomAuteur.isEmpty()) sql.append(" AND a.nom LIKE ?");
        if (date != null && !date.isEmpty()) sql.append(" AND l.date_edition = ?");

        try (Connection conn = getConnection(); PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            int i = 1;
            if (titre != null && !titre.isEmpty()) ps.setString(i++, "%" + titre + "%");
            if (nomAuteur != null && !nomAuteur.isEmpty()) ps.setString(i++, "%" + nomAuteur + "%");
            if (date != null && !date.isEmpty()) ps.setString(i++, date);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Livre l = new Livre();
                    l.setIsbn(rs.getInt("ISBN"));
                    l.setTitre(rs.getString("titre"));
                    l.setDescription(rs.getString("description"));
                    l.setDateEdition(rs.getDate("date_edition"));
                    l.setEditeur(rs.getString("editeur"));
                    l.setMatriculeAuteur(rs.getInt("matricule"));
                    livres.add(l);
                }
            }
        }
        return livres;
    }
}