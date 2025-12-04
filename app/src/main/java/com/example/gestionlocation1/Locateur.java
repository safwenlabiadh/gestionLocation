package com.example.gestionlocation1;

public class Locateur {
    private int idLocateur;
    private int cin;
    private String nom;
    private String prenom;
    private String telephone;
    private String email;
    private String adresse;
    private String password;

    public Locateur() {
    }

    public Locateur(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // Constructeur sans l'ID (pour l'insertion, car l'ID est auto-incrémenté)
    public Locateur(int cin, String nom, String prenom, String telephone, String email, String adresse) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.email = email;
        this.adresse = adresse;
    }

    // Constructeur complet avec ID
    public Locateur(int idLocateur, int cin, String nom, String prenom, String telephone, String email, String adresse) {
        this.idLocateur = idLocateur;
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.email = email;
        this.adresse = adresse;
    }

    public int getIdLocateur() {
        return idLocateur;
    }

    public void setIdLocateur(int idLocateur) {
        this.idLocateur = idLocateur;
    }

    public int getCin() {
        return cin;
    }

    public void setCin(int cin) {
        this.cin = cin;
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

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Méthode toString pour l'affichage
    @Override
    public String toString() {
        return "Locateur{" +
                "idLocateur=" + idLocateur +
                ", cin=" + cin +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", telephone='" + telephone + '\'' +
                ", email='" + email + '\'' +
                ", adresse='" + adresse + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
