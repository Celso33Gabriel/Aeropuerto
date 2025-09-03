package com.example.aeropuerto2;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        MaterialCardView registroCard = findViewById(R.id.registroCard);
        MaterialCardView consultaCard = findViewById(R.id.consultaCard);

        registroCard.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegistroHuellaActivity.class);
            startActivity(intent);
        });

        consultaCard.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ConsultaRegistrosActivity.class);
            startActivity(intent);
        });
    }
}