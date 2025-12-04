package com.example.gestionlocation1;


import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    LinearLayout btnClient,btnProp;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        btnProp = findViewById(R.id.btnProp);
        btnClient = findViewById(R.id.btnClient);
        btnClient.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this,EspaceClient.class));
        });
        btnProp.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this,LoginLocateur.class));
        });

    }

}