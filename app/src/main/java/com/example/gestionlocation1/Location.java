package com.example.gestionlocation1;

import java.io.Serializable;

public class Location implements Serializable {
    private int id_bien;
    private String titre;
    private String description;
    private String adresse;
    private String type;
    private double prix_location;
    private String etat;
    private int id_locateur;

    public Location() {
    }

    public Location(int id_bien, String titre, String description, String adresse, String type,
                    double prix_location, String etat, int id_category, int id_locateur) {
        this.id_bien = id_bien;
        this.titre = titre;
        this.description = description;
        this.adresse = adresse;
        this.type = type;
        this.prix_location = prix_location;
        this.etat = etat;

        this.id_locateur = id_locateur;
    }
    public int getId_bien() {
        return id_bien;
    }

    public void setId_bien(int id_bien) {
        this.id_bien = id_bien;
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        this.titre = titre;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPrix_location() {
        return prix_location;
    }

    public void setPrix_location(double prix_location) {
        this.prix_location = prix_location;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }



    public int getId_locateur() {
        return id_locateur;
    }

    public void setId_locateur(int id_locateur) {
        this.id_locateur = id_locateur;
    }

    // Méthode toString pour le débogage
    @Override
    public String toString() {
        return "Location{" +
                "id_bien=" + id_bien +
                ", titre='" + titre + '\'' +
                ", description='" + description + '\'' +
                ", adresse='" + adresse + '\'' +
                ", type='" + type + '\'' +
                ", prix_location=" + prix_location +
                ", etat='" + etat + '\'' +
                ", id_locateur=" + id_locateur +
                '}';
    }

    // Méthode pour obtenir le nom d'affichage
    public String getDisplayName() {
        return titre + " - " + adresse;
    }

    // Méthode pour formater le prix
    public String getFormattedPrice() {
        return String.format("%.2f €", prix_location);
    }
}
