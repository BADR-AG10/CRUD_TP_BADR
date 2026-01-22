package com.example.demo_tp.Model; // CORRECTION : "model" en minuscules

public class Auteur {
    private int matricule;
    private String nom;
    private String prenom;
    private String genre; // Masculin ou Féminin

    // 1. Constructeur vide (Obligatoire pour les frameworks Java EE)
    public Auteur() {}

    // 2. Constructeur complet
    public Auteur(int matricule, String nom, String prenom, String genre) {
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.genre = genre;
    }

    // 3. Getters et Setters
    public int getMatricule() {
        return matricule;
    }

    public void setMatricule(int matricule) {
        this.matricule = matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }
}