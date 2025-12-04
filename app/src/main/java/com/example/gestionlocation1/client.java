package com.example.gestionlocation1;

public class client {
    private int id_client;
    private String nom;
    private String prenom;
    private String cin;
    private String telephone;
    private String email;
    private String adresse;

    public client() {}

    public client(int id_client, String nom, String prenom, String cin, String telephone, String email, String adresse) {
        this.id_client = id_client;
        this.nom = nom;
        this.prenom = prenom;
        this.cin = cin;
        this.telephone = telephone;
        this.email = email;
        this.adresse = adresse;
    }

    // getters / setters
    public int getId_client() { return id_client; }
    public void setId_client(int id_client) { this.id_client = id_client; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
}
