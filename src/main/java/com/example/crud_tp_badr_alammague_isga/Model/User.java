package com.example.demo_tp.Model;

/**
 * Classe représentant l'entité Utilisateur
 */
public class User {
    private String login;
    private String password;
    private String role;

    // 1. Constructeur vide (Obligatoire)
    public User() {
    }

    // 2. Constructeur avec paramètres (utilisé par le DAO)
    public User(String login, String password, String role) {
        this.login = login;
        this.password = password;
        this.role = role;
    }

    // 3. Getters et Setters
    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}