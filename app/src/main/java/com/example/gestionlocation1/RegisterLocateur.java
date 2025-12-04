package com.example.gestionlocation1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

public class RegisterLocateur extends AppCompatActivity {
    TextInputEditText nom, prenom, cin, adresse, email, phone, password, confirmPassword;
    TextView loginLink;
    Button registerButton;
    DataBaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register_locateur);

        // Handle window insets for EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize views
        nom = findViewById(R.id.nom);
        prenom = findViewById(R.id.prenom);
        cin = findViewById(R.id.cin);
        adresse = findViewById(R.id.adresse);
        email = findViewById(R.id.email);
        phone = findViewById(R.id.phone);
        password = findViewById(R.id.password);
        confirmPassword = findViewById(R.id.confirmPassword);
        registerButton = findViewById(R.id.registerButton);
        loginLink=findViewById(R.id.loginLink);
        db = new DataBaseHelper(this);

        registerButton.setOnClickListener(v -> {
            String nomTxt = nom.getText() != null ? nom.getText().toString().trim() : "";
            String prenomTxt = prenom.getText() != null ? prenom.getText().toString().trim() : "";
            String cinTxt = cin.getText() != null ? cin.getText().toString().trim() : "";
            String adresseTxt = adresse.getText() != null ? adresse.getText().toString().trim() : "";
            String emailTxt = email.getText() != null ? email.getText().toString().trim() : "";
            String phoneTxt = phone.getText() != null ? phone.getText().toString().trim() : "";
            String passwordTxt = password.getText() != null ? password.getText().toString() : "";
            String confirmPasswordTxt = confirmPassword.getText() != null ? confirmPassword.getText().toString() : "";
            if (nomTxt.isEmpty() || prenomTxt.isEmpty() || cinTxt.isEmpty() ||
                adresseTxt.isEmpty() || emailTxt.isEmpty() || phoneTxt.isEmpty() || passwordTxt.isEmpty()) {
                Toast.makeText(RegisterLocateur.this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
                return;
            }


            if (!passwordTxt.equals(confirmPasswordTxt)) {
                Toast.makeText(RegisterLocateur.this, "Les mots de passe ne correspondent pas", Toast.LENGTH_SHORT).show();
                return;
            }
            long result = db.addLocateur(cinTxt, nomTxt, prenomTxt, phoneTxt, emailTxt, adresseTxt,passwordTxt);

            if (result != -1) {
                Toast.makeText(RegisterLocateur.this, "Inscription réussie", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(RegisterLocateur.this, LoginLocateur.class);
                startActivity(intent);
            } else {
                Toast.makeText(RegisterLocateur.this, "Erreur lors de l'inscription", Toast.LENGTH_SHORT).show();
            }
        });
        loginLink.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterLocateur.this, LoginLocateur.class);
            startActivity(intent);
        });
    }
}