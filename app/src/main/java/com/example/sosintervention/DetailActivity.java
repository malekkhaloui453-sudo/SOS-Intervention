package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

// Activity dyal tafasil l-expert li ta9ra les extras li t-ba3thou b prefix MK_
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // N-fa33lou edge-to-edge w n-rabtou layout activity_detail.xml
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detailMain), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // N-jibbou l-Intent li 7all had l-Activity
        Intent intent = getIntent();

        // Na9raw kol les extras b nafs l-keys li yabdew b MK_
        String nom = intent.getStringExtra(MainActivity.MK_EXPERT_NOM);
        String specialite = intent.getStringExtra(MainActivity.MK_EXPERT_SPECIALITE);
        String ville = intent.getStringExtra(MainActivity.MK_EXPERT_VILLE);
        boolean disponible = intent.getBooleanExtra(MainActivity.MK_EXPERT_DISPO, false);
        double tarif = intent.getDoubleExtra(MainActivity.MK_EXPERT_TARIF, 0.0);
        double latitude = intent.getDoubleExtra(MainActivity.MK_EXPERT_LAT, 0.0);
        double longitude = intent.getDoubleExtra(MainActivity.MK_EXPERT_LON, 0.0);
        String telephone = intent.getStringExtra(MainActivity.MK_EXPERT_TEL);
        String email = intent.getStringExtra(MainActivity.MK_EXPERT_EMAIL);
        int iconResId = intent.getIntExtra(MainActivity.MK_EXPERT_ICONE, R.drawable.ic_handyman);
        int position = intent.getIntExtra(MainActivity.MK_POSITION, 0);
        int total = intent.getIntExtra(MainActivity.MK_TOTAL, 0);

        // N-3ammrou les vues dyal l-interface b ma3loumat l-expert
        ImageView ivIcon = findViewById(R.id.ivDetailIcon);
        TextView tvNom = findViewById(R.id.tvDetailNom);
        TextView tvSpecialiteVille = findViewById(R.id.tvDetailSpecialiteVille);
        TextView tvPositionTotal = findViewById(R.id.tvDetailPositionTotal);
        TextView tvStatutTarif = findViewById(R.id.tvDetailStatutTarif);
        TextView tvTel = findViewById(R.id.tvDetailTel);
        TextView tvEmail = findViewById(R.id.tvDetailEmail);
        TextView tvGps = findViewById(R.id.tvDetailGps);

        ivIcon.setImageResource(iconResId);
        tvNom.setText(nom);
        tvSpecialiteVille.setText(specialite + " - " + ville);
        tvPositionTotal.setText(String.format(Locale.US, "Expert %d / %d", position, total));
        tvStatutTarif.setText(String.format(
                Locale.US,
                "%s - %.0f DT",
                disponible ? "Disponible" : "Indisponible",
                tarif
        ));
        tvTel.setText("Tel : " + telephone);
        tvEmail.setText("Email : " + email);
        tvGps.setText(String.format(Locale.US, "GPS : %.4f, %.4f", latitude, longitude));
    }
}
