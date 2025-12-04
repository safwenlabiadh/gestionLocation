package com.example.gestionlocation1;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class reserver_location extends AppCompatActivity {

    private DataBaseHelper dbHelper;

    private TextView tvIdLocation, tvTitreLocation, tvTypeLocation, tvAdresseLocation, tvPrixLocation, tvEtatLocation;

    private EditText etNomClient, etCinClient, etTelephoneClient, etEmailClient, etAdresseClient;

    private EditText editTextDateDebut, editTextDateFin;
    private TextView tvDureeLocation, tvMontantTotal;

    private Button btnConfirmerReservation, btnAnnulerReservation;

    private Location selectedLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reserver_location);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new DataBaseHelper(this);

        tvIdLocation = findViewById(R.id.tvIdLocation);
        tvTitreLocation = findViewById(R.id.tvTitreLocation);
        tvTypeLocation = findViewById(R.id.tvTypeLocation);
        tvAdresseLocation = findViewById(R.id.tvAdresseLocation);
        tvPrixLocation = findViewById(R.id.tvPrixLocation);
        tvEtatLocation = findViewById(R.id.tvEtatLocation);

        etNomClient = findViewById(R.id.etNomClient);
        etCinClient = findViewById(R.id.etCinClient);
        etTelephoneClient = findViewById(R.id.etTelephoneClient);
        etEmailClient = findViewById(R.id.etEmailClient);
        etAdresseClient = findViewById(R.id.etAdresseClient);

        editTextDateDebut = findViewById(R.id.editTextDate2);
        editTextDateFin = findViewById(R.id.editTextDate5);

        tvDureeLocation = findViewById(R.id.tvDureeLocation);
        tvMontantTotal = findViewById(R.id.tvMontantTotal);

        btnConfirmerReservation = findViewById(R.id.btnConfirmerReservation);
        btnAnnulerReservation = findViewById(R.id.btnAnnulerReservation);

        if (getIntent().hasExtra("location")) {
            selectedLocation = (Location) getIntent().getSerializableExtra("location");
        }

        if (selectedLocation != null) {
            tvIdLocation.setText(String.valueOf(selectedLocation.getId_bien()));
            tvTitreLocation.setText(selectedLocation.getTitre());
            tvTypeLocation.setText(selectedLocation.getType());
            tvAdresseLocation.setText(selectedLocation.getAdresse());
            tvPrixLocation.setText(selectedLocation.getPrix_location() + " DT");
            tvEtatLocation.setText(selectedLocation.getEtat());
        }

        setupDatePicker(editTextDateDebut);
        setupDatePicker(editTextDateFin);

        editTextDateDebut.setOnFocusChangeListener((v, hasFocus) -> { if (!hasFocus) calculateDurationAndTotal(); });
        editTextDateFin.setOnFocusChangeListener((v, hasFocus) -> { if (!hasFocus) calculateDurationAndTotal(); });

        btnConfirmerReservation.setOnClickListener(v -> confirmerReservation());
        btnAnnulerReservation.setOnClickListener(v -> finish());
    }

    private void setupDatePicker(EditText editText) {
        editText.setFocusable(false);
        editText.setClickable(true);

        editText.setOnClickListener(v -> {
            final Calendar calendar = Calendar.getInstance();
            DatePickerDialog datePickerDialog = new DatePickerDialog(reserver_location.this,
                    (view, year, month, dayOfMonth) -> {
                        String date = String.format(Locale.getDefault(), "%02d/%02d/%04d", dayOfMonth, month + 1, year);
                        editText.setText(date);
                        calculateDurationAndTotal();
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH));
            datePickerDialog.show();
        });
    }

    private void calculateDurationAndTotal() {
        String dateDebutStr = editTextDateDebut.getText().toString();
        String dateFinStr = editTextDateFin.getText().toString();
        if (!TextUtils.isEmpty(dateDebutStr) && !TextUtils.isEmpty(dateFinStr) && selectedLocation != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            try {
                Date dateDebut = sdf.parse(dateDebutStr);
                Date dateFin = sdf.parse(dateFinStr);

                if (dateDebut != null && dateFin != null) {
                    long diff = dateFin.getTime() - dateDebut.getTime();
                    if (diff > 0) {
                        int months = (int) (diff / (1000L * 60 * 60 * 24 * 30));
                        if (months == 0) months = 1;

                        tvDureeLocation.setText(months + " mois");
                        double total = months * selectedLocation.getPrix_location();
                        tvMontantTotal.setText(String.format(Locale.getDefault(), "%.2f DT", total));
                    } else {
                        tvDureeLocation.setText("0 mois");
                        tvMontantTotal.setText("0 DT");
                    }
                }
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
    }

    private void confirmerReservation() {
        String nom = etNomClient.getText().toString().trim();
        String cin = etCinClient.getText().toString().trim();
        String telephone = etTelephoneClient.getText().toString().trim();
        String email = etEmailClient.getText().toString().trim();
        String adresse = etAdresseClient.getText().toString().trim();
        String dateDebut = editTextDateDebut.getText().toString().trim();
        String dateFin = editTextDateFin.getText().toString().trim();

        if (TextUtils.isEmpty(nom) || TextUtils.isEmpty(cin) || TextUtils.isEmpty(telephone) ||
                TextUtils.isEmpty(email) || TextUtils.isEmpty(adresse) ||
                TextUtils.isEmpty(dateDebut) || TextUtils.isEmpty(dateFin)) {

            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedLocation == null) {
            Toast.makeText(this, "Erreur: Aucune location sélectionnée", Toast.LENGTH_SHORT).show();
            return;
        }

        double montantTotal = 0;
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        try {
            Date debut = sdf.parse(dateDebut);
            Date fin = sdf.parse(dateFin);
            if (debut != null && fin != null) {
                long diff = fin.getTime() - debut.getTime();
                int months = (int) (diff / (1000L * 60 * 60 * 24 * 30));
                if (months == 0) months = 1;
                montantTotal = months * selectedLocation.getPrix_location();
            }
        } catch (ParseException e) {
            Toast.makeText(this, "Erreur de format de date", Toast.LENGTH_SHORT).show();
            return;
        }

        long clientId = dbHelper.addInfoClient(nom, "", cin, telephone, email, adresse);
        if (clientId != -1) {
            long contratId = dbHelper.addContrat(
                    dateDebut,
                    dateFin,
                    montantTotal,
                    clientId,
                    selectedLocation.getId_bien(),
                    selectedLocation.getId_locateur()
            );

            if (contratId != -1) {
                dbHelper.updateLocationStatus(selectedLocation.getId_bien(), "Loué");
                Toast.makeText(this, "Réservation confirmée !", Toast.LENGTH_SHORT).show();

                setResult(RESULT_OK);
                finish();
            } else {
                Toast.makeText(this, "Erreur lors de la réservation", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Erreur lors de l'enregistrement du client", Toast.LENGTH_SHORT).show();
        }
    }
}
