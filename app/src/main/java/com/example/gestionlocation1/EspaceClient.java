package com.example.gestionlocation1;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class EspaceClient extends AppCompatActivity {

    private ListView listViewLocationsClient;
    private TextInputEditText etRecherche;
    private DataBaseHelper db;
    private LocationClientAdapter adapter;
    private List<Location> allLocations;
    private List<Location> filteredLocations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_espace_client);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        listViewLocationsClient = findViewById(R.id.listViewLocationsClient);
        etRecherche = findViewById(R.id.etRecherche);
        db = new DataBaseHelper(this);

        loadLocations();

        etRecherche.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void afterTextChanged(Editable s) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterLocations(s.toString());
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadLocations();
    }

    private void loadLocations() {
        allLocations = db.getAllLocations();
        filteredLocations = new ArrayList<>();

        if (allLocations != null) {//permet de ne pas afficher les locations louées
            // Filtrer les locations non louées

            for (Location loc : allLocations) {
                if (!"Loué".equalsIgnoreCase(loc.getEtat())) {
                    filteredLocations.add(loc);
                }
            }

            adapter = new LocationClientAdapter(this, filteredLocations);
            listViewLocationsClient.setAdapter(adapter);

        } else {
            Toast.makeText(this, "Aucune location disponible", Toast.LENGTH_SHORT).show();
        }
    }

    private void filterLocations(String query) {
        if (allLocations == null) return;

        filteredLocations.clear();

        for (Location loc : allLocations) {

            if ("Loué".equalsIgnoreCase(loc.getEtat())) continue;//permettre de ne pas afficher les locations louées


            if (query.isEmpty() ||
                    loc.getTitre().toLowerCase().contains(query.toLowerCase()) ||
                    loc.getAdresse().toLowerCase().contains(query.toLowerCase()) ||
                    loc.getType().toLowerCase().contains(query.toLowerCase())) {

                filteredLocations.add(loc);
            }
        }

        adapter.notifyDataSetChanged();
    }
}
