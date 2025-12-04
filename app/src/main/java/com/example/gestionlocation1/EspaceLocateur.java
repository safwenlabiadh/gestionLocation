package com.example.gestionlocation1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class EspaceLocateur extends AppCompatActivity {

    ListView listViewLocations;
    MaterialButton btnAddLocation;
    DataBaseHelper db;
    locationAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_espace_locateur);

        listViewLocations = findViewById(R.id.listViewLocations);
        btnAddLocation = findViewById(R.id.btnAddLocation);
        db = new DataBaseHelper(this);

        loadLocations();

        btnAddLocation.setOnClickListener(v -> {
            Intent intent = new Intent(EspaceLocateur.this, addLocation.class);
            startActivity(intent);
        });
    }

    private void loadLocations() {
        List<Location> locationList = db.getAllLocations();
        if (locationList != null && !locationList.isEmpty()) {
            adapter = new locationAdapter(this, locationList);
            adapter.notifyDataSetChanged();
            listViewLocations.setAdapter(adapter);
        } else {
            Toast.makeText(this, "Aucune location disponible", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            List<Location> locationList = db.getAllLocations();
            adapter.clear();
            adapter.addAll(locationList);
            adapter.notifyDataSetChanged();
        } else {
            loadLocations();
        }
    }
}
