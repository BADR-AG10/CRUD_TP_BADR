package com.example.demo_tp.dao;

import com.example.demo_tp.Model.Auteur; // CORRECTION : package en minuscules
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuteurDAO {
    // Vérifiez bien le port (3307 ou 3306) et le mot de passe selon votre config locale
    private String url = "jdbc:mysql://localhost:3307/gr1Tp1Db?useSSL=false&serverTimezone=UTC";
    private String user = "root";
    private String password = "12345678";

    protected Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL introuvable !", e);
        }
        return DriverManager.getConnection(url, user, password);
    }

    // 1. LISTER TOUS LES AUTEURS
    public List<Auteur> listerTous() throws SQLException {
        List<Auteur> auteurs = new ArrayList<>();
        String sql = "SELECT * FROM auteur";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Auteur a = new Auteur();
                a.setMatricule(rs.getInt("matricule"));
                a.setNom(rs.getString("nom"));
                a.setPrenom(rs.getString("prenom"));
                a.setGenre(rs.getString("genre"));
                auteurs.add(a);
            }
        }
        return auteurs;
    }

    // 2. AJOUTER UN AUTEUR
    public void ajouterAuteur(Auteur a) throws SQLException {
        String sql = "INSERT INTO auteur (matricule, nom, prenom, genre) VALUES (?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getMatricule());
            ps.setString(2, a.getNom());
            ps.setString(3, a.getPrenom());
            ps.setString(4, a.getGenre());
            ps.executeUpdate();
        }
    }

    // 3. MODIFIER UN AUTEUR
    public void modifierAuteur(Auteur a) throws SQLException {
        String sql = "UPDATE auteur SET nom=?, prenom=?, genre=? WHERE matricule=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getNom());
            ps.setString(2, a.getPrenom());
            ps.setString(3, a.getGenre());
            ps.setInt(4, a.getMatricule());
            ps.executeUpdate();
        }
    }

    // 4. RÉCUPÉRER UN AUTEUR PAR SON MATRICULE (pour le formulaire de modification)
    public Auteur getAuteurByMatricule(int matricule) throws SQLException {
        String sql = "SELECT * FROM auteur WHERE matricule = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, matricule);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Auteur(
                            rs.getInt("matricule"),
                            rs.getString("nom"),
                            rs.getString("prenom"),
                            rs.getString("genre")
                    );
                }
            }
        }
        return null;
    }

    // 5. SUPPRIMER UN AUTEUR
    public void supprimerAuteur(int matricule) throws SQLException {
        String sql = "DELETE FROM auteur WHERE matricule = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, matricule);
            ps.executeUpdate();
        }
    }
}