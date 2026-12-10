package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

import java.util.Locale;

// Activity dyal tafasil l-expert li ta9ra les extras li t-ba3thou b prefix MK_
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // N-fa33lou edge-to-edge w n-rabtou layout activity_detail.xml
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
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
        TextView tvRankHeader = findViewById(R.id.tvRankHeader);
        ImageView ivSpecialtyIcon = findViewById(R.id.ivSpecialtyIcon);
        TextView tvFullName = findViewById(R.id.tvFullName);
        TextView tvSpecialty = findViewById(R.id.tvSpecialty);
        TextView tvAvailabilityStatus = findViewById(R.id.tvAvailabilityStatus);
        TextView tvHourlyRate = findViewById(R.id.tvHourlyRate);
        TextView tvPhoneNumber = findViewById(R.id.tvPhoneNumber);
        TextView tvEmail = findViewById(R.id.tvEmail);

        // N-jibbou references dyal t-tlatha boutons men XML
        MaterialButton btnCall = findViewById(R.id.btnCall);
        MaterialButton btnLocate = findViewById(R.id.btnLocate);
        MaterialButton btnRequestQuote = findViewById(R.id.btnRequestQuote);

        // N-affichiw l-header b tartib "Intervenant n°X sur Y"
        tvRankHeader.setText(getString(R.string.rank_header_format, position, total));
        ivSpecialtyIcon.setImageResource(iconResId);
        tvFullName.setText(nom);
        tvSpecialty.setText(specialite + " - " + ville);
        tvAvailabilityStatus.setText(disponible ? "Disponible" : "Indisponible");
        tvHourlyRate.setText(String.format(Locale.US, "%.0f DT", tarif));
        tvPhoneNumber.setText(telephone);
        tvEmail.setText(email);

        // Ki y-cliqui 3la "Appeler", n-7adhrou Intent ghir sari7 (implicite) ACTION_DIAL
        btnCall.setOnClickListener(v -> {
            Intent dialIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
            lancerIntentSecurise(dialIntent, R.string.error_action_dial_unavailable);
        });

        // Ki y-cliqui 3la "Localiser", n-7ellou l-maps b i7dathiyet GPS w esm l-expert
        btnLocate.setOnClickListener(v -> {
            Uri geoUri = Uri.parse("geo:" + latitude + "," + longitude
                    + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, geoUri);
            lancerIntentSecurise(mapIntent, R.string.error_action_map_unavailable);
        });

        // Ki y-cliqui 3la "Demander un devis", n-7adhrou email pre-rempli b l-ma3loumat
        btnRequestQuote.setOnClickListener(v -> {
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
            String corpsMessage = "Bonjour " + nom + ",\n\n"
                    + "Je souhaite demander un devis pour une intervention en " + specialite + ".\n\n"
                    + "Cordialement,\nMalek Khaloui";
            emailIntent.putExtra(Intent.EXTRA_TEXT, corpsMessage);
            lancerIntentSecurise(emailIntent, R.string.error_action_email_unavailable);
        });
    }

    // N-thabbtou elli famma application t-najjem t-7ell l-Intent 9bal ma n-ab3thouh
    private void lancerIntentSecurise(Intent intent, @StringRes int errorResId) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, errorResId, Toast.LENGTH_SHORT).show();
        }
    }
}
