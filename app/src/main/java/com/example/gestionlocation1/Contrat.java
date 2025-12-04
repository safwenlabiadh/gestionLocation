package com.example.gestionlocation1;

public class Contrat {
    private int id_contrat;
    private String date_debut;
    private String date_fin;
    private double montant;
    private int id_client;
    private int id_bien;
    private int id_locateur;

    public Contrat() {
    }

    public Contrat(int id_contrat, String date_debut, String date_fin, double montant, int id_client, int id_bien, int id_locateur) {
        this.id_contrat = id_contrat;
        this.date_debut = date_debut;
        this.date_fin = date_fin;
        this.montant = montant;
        this.id_client = id_client;
        this.id_bien = id_bien;
        this.id_locateur = id_locateur;
    }

    public int getId_contrat() {
        return id_contrat;
    }

    public void setId_contrat(int id_contrat) {
        this.id_contrat = id_contrat;
    }

    public String getDate_debut() {
        return date_debut;
    }

    public void setDate_debut(String date_debut) {
        this.date_debut = date_debut;
    }

    public String getDate_fin() {
        return date_fin;
    }

    public void setDate_fin(String date_fin) {
        this.date_fin = date_fin;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public int getId_client() {
        return id_client;
    }

    public void setId_client(int id_client) {
        this.id_client = id_client;
    }

    public int getId_bien() {
        return id_bien;
    }

    public void setId_bien(int id_bien) {
        this.id_bien = id_bien;
    }

    public int getId_locateur() {
        return id_locateur;
    }

    public void setId_locateur(int id_locateur) {
        this.id_locateur = id_locateur;
    }
}
