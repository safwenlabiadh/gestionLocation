package com.example.gestionlocation1;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public class LocationClientAdapter extends ArrayAdapter<Location> {

    private Context context;
    private List<Location> locations;

    public LocationClientAdapter(@NonNull Context context, @NonNull List<Location> locations) {
        super(context, R.layout.item_location_client, locations);
        this.context = context;
        this.locations = locations;
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_location_client, parent, false);
        }

        Location loc = locations.get(position);// Récupérer la location en cours


        ImageView imageAnnonce = convertView.findViewById(R.id.imageAnnonce);
        TextView textTitre = convertView.findViewById(R.id.textTitre);
        TextView textAdresse = convertView.findViewById(R.id.textAdresse);
        TextView textPrix = convertView.findViewById(R.id.textPrix);
        TextView type=convertView.findViewById(R.id.Type);
        TextView textDescription=convertView.findViewById(R.id.textDescription);
        Button btnReserver = convertView.findViewById(R.id.btnReserver);

        textTitre.setText(loc.getTitre());
        textAdresse.setText(loc.getAdresse());
        textDescription.setText(loc.getDescription());
        type.setText(loc.getType());

        textPrix.setText(loc.getPrix_location() + " DT/Mois");

        imageAnnonce.setImageResource(R.drawable.image_placeholder);
        btnReserver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, reserver_location.class);
                intent.putExtra("location", loc);
                context.startActivity(intent);
            }
        });


        return convertView;
    }
}
