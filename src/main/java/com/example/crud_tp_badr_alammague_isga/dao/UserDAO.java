package com.example.demo_tp.dao;

import com.example.demo_tp.Model.User;
import java.sql.*;

public class UserDAO {

    // Informations de connexion
    private String url = "jdbc:mysql://localhost:3307/gr1Tp1Db?useSSL=false&serverTimezone=UTC";
    private String userDB = "root";
    private String passwordDB = "12345678";

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(e);
        }
        return DriverManager.getConnection(url, userDB, passwordDB);
    }

    // --- MÉTHODE D'INSCRIPTION MISE À JOUR ---
    // On ajoute le paramètre String role pour enregistrer le choix de l'utilisateur
    public void enregistrerUtilisateur(String login, String password, String role) throws SQLException {
        String sql = "INSERT INTO utilisateur (login, password, role) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, login);
            ps.setString(2, password);
            ps.setString(3, role); // Enregistre 'Admin' ou 'Visiteur'
            ps.executeUpdate();
            System.out.println("DAO DEBUG: Utilisateur inscrit avec le rôle: " + role);
        }
    }

    // --- MÉTHODE DE CONNEXION ---
    public User verifierAuthentification(String login, String password) throws SQLException {
        String sql = "SELECT * FROM utilisateur WHERE login = ? AND password = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, login);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Récupère toutes les infos, y compris le rôle stocké en base
                    return new User(
                            rs.getString("login"),
                            rs.getString("password"),
                            rs.getString("role")
                    );
                }
            }
        }
        return null;
    }
}