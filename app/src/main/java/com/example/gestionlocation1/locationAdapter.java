package com.example.gestionlocation1;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Arrays;
import java.util.List;

public class locationAdapter extends ArrayAdapter<Location> {

    private Context context;
    private List<Location> locationList;
    private DataBaseHelper db;

    public locationAdapter(@NonNull Context context, @NonNull List<Location> objects) {
        super(context, R.layout.item_location, objects);
        this.context = context;
        this.locationList = objects;
        this.db = new DataBaseHelper(context);
    }

    @NonNull
    @Override
    public View getView(int position, View convertView, @NonNull ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_location, parent, false);
        }

        Location loc = locationList.get(position);

        ImageView imageAnnonce = convertView.findViewById(R.id.imageAnnonce);
        TextView textTitre = convertView.findViewById(R.id.textTitre);
        TextView textAdresse = convertView.findViewById(R.id.textAdresse);
        TextView textDescription = convertView.findViewById(R.id.textDescription);
        TextView textType = convertView.findViewById(R.id.Type);
        TextView textPrix = convertView.findViewById(R.id.textPrix);
        TextView textEtat = convertView.findViewById(R.id.textEtat);
        Button btnSupprimer = convertView.findViewById(R.id.btnSupprimer);
        Button btnModifier = convertView.findViewById(R.id.btnModifier);

        textTitre.setText(loc.getTitre());
        textAdresse.setText(loc.getAdresse());
        textDescription.setText(loc.getDescription());
        textType.setText(loc.getType());
        textPrix.setText(loc.getPrix_location() + " DT");
        
        if ("Loué".equalsIgnoreCase(loc.getEtat())) {
            textEtat.setText("Loué - Voir Contrat");
            textEtat.setTextColor(ContextCompat.getColor(context, android.R.color.holo_red_dark));
            textEtat.setOnClickListener(v -> showContractDetails(loc));
        } else {
            textEtat.setText(loc.getEtat());
            textEtat.setTextColor(ContextCompat.getColor(context, android.R.color.black));
            textEtat.setOnClickListener(null);
        }
        
        imageAnnonce.setImageResource(R.drawable.image_placeholder);
        //supprimer location
        btnSupprimer.setOnClickListener(v -> {
            db.deleteLocation(loc.getId_bien());
            locationList.remove(position);
            notifyDataSetChanged();// Mettre à jour l'adapter avec les nouvelles données
        });
        //modifier location
        btnModifier.setOnClickListener(v -> {

            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            View dialogView = LayoutInflater.from(context)
                    .inflate(R.layout.dialog_modifier_location, null);

            TextInputEditText etIdLocation = dialogView.findViewById(R.id.etIdLocation);
            TextInputEditText etTitreModif = dialogView.findViewById(R.id.etTitreModif);
            TextInputEditText etDescriptionModif = dialogView.findViewById(R.id.etDescriptionModif);
            TextInputEditText etAdresseModif = dialogView.findViewById(R.id.etAdresseModif);
            TextInputEditText etTypeModif = dialogView.findViewById(R.id.etTypeModif);
            TextInputEditText etPrixModif = dialogView.findViewById(R.id.etPrixModif);
            Spinner spinnerEtat = dialogView.findViewById(R.id.spinnerEtat);

            MaterialButton btnAnnulerModif = dialogView.findViewById(R.id.btnAnnulerModif);
            MaterialButton btnEnregistrerModif = dialogView.findViewById(R.id.btnEnregistrerModif);
            builder.setView(dialogView);
            AlertDialog dialog = builder.create();

            etIdLocation.setText(String.valueOf(loc.getId_bien()));
            etTitreModif.setText(loc.getTitre());
            etDescriptionModif.setText(loc.getDescription());
            etAdresseModif.setText(loc.getAdresse());
            etTypeModif.setText(loc.getType());
            etPrixModif.setText(String.valueOf(loc.getPrix_location()));

            ArrayAdapter<String> adapterSpinner = new ArrayAdapter<>(
                    context,
                    android.R.layout.simple_spinner_item,
                    Arrays.asList("Disponible", "Non disponible", "Loué")
            );
            adapterSpinner.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spinnerEtat.setAdapter(adapterSpinner);

            if (loc.getEtat().equalsIgnoreCase("Disponible"))
                spinnerEtat.setSelection(0);
            else if (loc.getEtat().equalsIgnoreCase("Loué"))
                spinnerEtat.setSelection(2);
            else
                spinnerEtat.setSelection(1);
            //sauvgarde location
            btnEnregistrerModif.setOnClickListener(view -> {
                String nouveauTitre = etTitreModif.getText().toString();
                String nouvelleDescription = etDescriptionModif.getText().toString();
                String nouvelleAdresse = etAdresseModif.getText().toString();
                String nouveauType = etTypeModif.getText().toString();
                double nouveauPrix = Double.parseDouble(etPrixModif.getText().toString());
                String nouvelEtat = spinnerEtat.getSelectedItem().toString();

                // Mise à jour DB
                db.updateLocation(
                        loc.getId_bien(),
                        nouveauTitre,
                        nouvelleDescription,
                        nouvelleAdresse,
                        nouveauType,
                        nouveauPrix,
                        nouvelEtat
                );
                loc.setTitre(nouveauTitre);
                loc.setDescription(nouvelleDescription);
                loc.setAdresse(nouvelleAdresse);
                loc.setType(nouveauType);
                loc.setPrix_location(nouveauPrix);
                loc.setEtat(nouvelEtat);

                notifyDataSetChanged();// Mettre à jour l'adapter avec les nouvelles données
                dialog.dismiss();// Fermer le dialog
            });
            btnAnnulerModif.setOnClickListener(v12 -> dialog.dismiss());
            dialog.show();
        });

        return convertView;
    }

    private void showContractDetails(Location loc) {
        Contrat contrat = db.getContratByLocationId(loc.getId_bien());
        if (contrat != null) {
            Cursor clientCursor = db.getClientInfo(contrat.getId_client());
            String clientName = "Inconnu";
            String clientPhone = "";
            if (clientCursor != null && clientCursor.moveToFirst()) {
                int nomIndex = clientCursor.getColumnIndex("nom");
                int phoneIndex = clientCursor.getColumnIndex("telephone");
                if (nomIndex != -1) clientName = clientCursor.getString(nomIndex);
                if (phoneIndex != -1) clientPhone = clientCursor.getString(phoneIndex);
                clientCursor.close();
            }

            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Détails du Contrat");
            String message = "Locataire: " + clientName + "\n" +
                             "Téléphone: " + clientPhone + "\n" +
                             "Date Début: " + contrat.getDate_debut() + "\n" +
                             "Date Fin: " + contrat.getDate_fin() + "\n" +
                             "Montant Total: " + contrat.getMontant() + " DT";
            builder.setMessage(message);
            builder.setPositiveButton("Fermer", (dialog, which) -> dialog.dismiss());
            builder.show();
        } else {
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Information");
            builder.setMessage("Cette location est marquée comme Loué, mais aucun contrat n'a été trouvé.");
            builder.setPositiveButton("OK", null);
            builder.show();
        }
    }
}
