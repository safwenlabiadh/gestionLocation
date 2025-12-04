package com.example.gestionlocation1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.textfield.TextInputEditText;

public class addLocation extends AppCompatActivity {

    private TextInputEditText etTitre, etDescription, etAdresse, etType, etPrix, etEtat;
    private Button btnAjouter, btnAnnuler;
    private DataBaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_location);
        etTitre = findViewById(R.id.etTitre);
        etDescription = findViewById(R.id.etDescription);
        etAdresse = findViewById(R.id.etAdresse);
        etType = findViewById(R.id.etType);
        etPrix = findViewById(R.id.etPrix);
        etEtat = findViewById(R.id.etEtat);

        btnAjouter = findViewById(R.id.btnAjouter);
        btnAnnuler = findViewById(R.id.btnAnnuler);

        // Initialisation DB
        db = new DataBaseHelper(this);

        btnAjouter.setOnClickListener(v -> ajouterLocation());
        btnAnnuler.setOnClickListener(v -> finish());
    }

    private void ajouterLocation() {

        String titre = etTitre.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String adresse = etAdresse.getText().toString().trim();
        String type = etType.getText().toString().trim();
        String prixStr = etPrix.getText().toString().trim();
        String etat = etEtat.getText().toString().trim();
        if (titre.isEmpty() || description.isEmpty() || adresse.isEmpty()
                || type.isEmpty() || prixStr.isEmpty() || etat.isEmpty()) {

            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }
        double prix;
        try {
            prix = Double.parseDouble(prixStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Prix invalide", Toast.LENGTH_SHORT).show();
            return;
        }
        long result = db.addLocation(titre, description, adresse, type, prix, etat, 1);

        if (result != -1) {
            Toast.makeText(this, "Location ajoutée avec succès", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Erreur lors de l'ajout", Toast.LENGTH_SHORT).show();
        }
    }
}
