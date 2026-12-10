package com.example.sosintervention;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

// Saf7at tafasil l-khbir (Activity Detail) li kat3rad ga3 l-ma3lumat dyal l-intervenant
public class DetailActivity extends AppCompatActivity {

    // Mfati7 dyal Intent extras li kaybdaw b MK_
    public static final String MK_EXPERT_NOM = "MK_EXPERT_NOM";
    public static final String MK_EXPERT_SPECIALITE = "MK_EXPERT_SPECIALITE";
    public static final String MK_EXPERT_TARIF = "MK_EXPERT_TARIF";
    public static final String MK_EXPERT_TEL = "MK_EXPERT_TEL";
    public static final String MK_EXPERT_EMAIL = "MK_EXPERT_EMAIL";
    public static final String MK_EXPERT_LAT = "MK_EXPERT_LAT";
    public static final String MK_EXPERT_LON = "MK_EXPERT_LON";
    public static final String MK_EXPERT_DISPO = "MK_EXPERT_DISPO";
    public static final String MK_EXPERT_ICONE = "MK_EXPERT_ICONE";
    public static final String MK_POSITION = "MK_POSITION";
    public static final String MK_TOTAL = "MK_TOTAL";

    // L-3anasir dyal l-wajiha (Views)
    private TextView tvRankHeader;
    private ImageView ivSpecialtyIcon;
    private TextView tvFullName;
    private TextView tvSpecialty;
    private TextView tvAvailabilityStatus;
    private TextView tvHourlyRate;
    private TextView tvPhoneNumber;
    private TextView tvEmail;

    // L-boutons dyal l-af3al l-ta7taniya
    private MaterialButton btnCall;
    private MaterialButton btnLocate;
    private MaterialButton btnRequestQuote;

    // L-ma3lumat li jbdna men l-Intent
    private String expertNom;
    private String expertSpecialite;
    private String expertTarif;
    private String expertTel;
    private String expertEmail;
    private double expertLat;
    private double expertLon;
    private String expertDispo;
    private int expertIconeResId;
    private int position;
    private int total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Taf3il Edge-to-Edge bach t-tanzim dyal chacha ykoun mzyan
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        // Ta9dim l-padding 3la 7sab l-barrat dyal system (status bar o navigation bar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Rbat l-views m3a l-layout XML
        initViews();

        // Jbad l-ma3lumat men l-Intent extras
        extractIntentExtras();

        // 3ammar l-TextViews o l-ImageView b l-ma3lumat
        populateUi();

        // Qad l-listeners dyal l-boutons
        setupActions();
    }

    // Dala li katjib ga3 l-views men activity_detail.xml
    private void initViews() {
        tvRankHeader = findViewById(R.id.tvRankHeader);
        ivSpecialtyIcon = findViewById(R.id.ivSpecialtyIcon);
        tvFullName = findViewById(R.id.tvFullName);
        tvSpecialty = findViewById(R.id.tvSpecialty);
        tvAvailabilityStatus = findViewById(R.id.tvAvailabilityStatus);
        tvHourlyRate = findViewById(R.id.tvHourlyRate);
        tvPhoneNumber = findViewById(R.id.tvPhoneNumber);
        tvEmail = findViewById(R.id.tvEmail);

        btnCall = findViewById(R.id.btnCall);
        btnLocate = findViewById(R.id.btnLocate);
        btnRequestQuote = findViewById(R.id.btnRequestQuote);
    }

    // Dala li katkhrej ga3 l-extras li fihom MK_ men l-Intent
    private void extractIntentExtras() {
        Intent intent = getIntent();
        if (intent == null) {
            return;
        }

        // Smiya o l-ikhtisas o ra9m l-hatif o l-email
        expertNom = getStringExtraSafe(intent, MK_EXPERT_NOM);
        expertSpecialite = getStringExtraSafe(intent, MK_EXPERT_SPECIALITE);
        expertTel = getStringExtraSafe(intent, MK_EXPERT_TEL);
        expertEmail = getStringExtraSafe(intent, MK_EXPERT_EMAIL);

        // Taman b sa3a: n9dro nst9bloh ka String wla ra9m (double / int)
        expertTarif = extractTarif(intent);

        // I7datiyat l-maw9i3 l-joghrafi (Latitude o Longitude)
        expertLat = intent.getDoubleExtra(MK_EXPERT_LAT, 0.0);
        expertLon = intent.getDoubleExtra(MK_EXPERT_LON, 0.0);

        // 7alat l-wujud: n9dro nst9bloha ka Boolean wla String
        expertDispo = extractDispo(intent);

        // L-icon dyal l-ikhtisas (ila makanch, nsta3mlo l-icon l-iftiradi)
        expertIconeResId = intent.getIntExtra(MK_EXPERT_ICONE, R.drawable.ic_expert_specialty);
        if (expertIconeResId == 0) {
            expertIconeResId = R.drawable.ic_expert_specialty;
        }

        // Tartib dyal l-intervenant o l-majmo3
        position = intent.getIntExtra(MK_POSITION, 1);
        total = intent.getIntExtra(MK_TOTAL, 1);
    }

    // Dala li kat3ammar ga3 l-TextViews o l-ImageView b l-9iyam l-mostakhraja
    private void populateUi() {
        // Formatting dyal tartib b chakl: "Intervenant n°" + position + " sur " + total
        String rankText = "Intervenant n°" + position + " sur " + total;
        tvRankHeader.setText(rankText);

        // 7att l-icon dyal l-ikhtisas f ImageView
        ivSpecialtyIcon.setImageResource(expertIconeResId);

        // 3ammar smiya, l-ikhtisas, 7alat l-wujud, taman, tilifun, o l-email
        tvFullName.setText(expertNom);
        tvSpecialty.setText(expertSpecialite);
        tvAvailabilityStatus.setText(expertDispo);
        tvHourlyRate.setText(expertTarif);
        tvPhoneNumber.setText(expertTel);
        tvEmail.setText(expertEmail);
    }

    // Dala li kat7addad chno yw9a3 mli user ycliki 3la l-boutons
    private void setupActions() {
        // Bouton Appeler bach tfta7 tilifun b ra9m l-intervenant
        btnCall.setOnClickListener(v -> {
            if (expertTel == null || expertTel.trim().isEmpty()) {
                return;
            }
            Intent dialIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + expertTel));
            launchIntentSafely(dialIntent);
        });

        // Bouton Localiser bach tfta7 l-kharita f l-i7datiyat dyal l-intervenant
        btnLocate.setOnClickListener(v -> {
            String geoUri = "geo:" + expertLat + "," + expertLon
                    + "?q=" + expertLat + "," + expertLon
                    + "(" + Uri.encode(expertNom) + ")";
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(geoUri));
            launchIntentSafely(mapIntent);
        });

        // Bouton Demander un devis bach tfta7 l-email l l-intervenant
        btnRequestQuote.setOnClickListener(v -> {
            String emailTarget = expertEmail != null ? expertEmail : "";
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + emailTarget));
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + expertSpecialite);
            launchIntentSafely(emailIntent);
        });
    }

    // Dala mosaa3ida bach n7allo ay Intent bla ma t-crashi l-app ila makanch app monasib
    private void launchIntentSafely(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this, R.string.app_name, Toast.LENGTH_SHORT).show();
        }
    }

    // Dala li katjib String extra m3a 9ima iftiradiya ila kan null
    private String getStringExtraSafe(Intent intent, String key, String defaultValue) {
        String value = intent.getStringExtra(key);
        return value != null ? value : defaultValue;
    }

    // Dala li katkhrej taman b sa3a swa kan String wla ra9m
    private String extractTarif(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || !extras.containsKey(MK_EXPERT_TARIF)) {
            return "";
        }
        Object rawTarif = extras.get(MK_EXPERT_TARIF);
        if (rawTarif instanceof String) {
            return (String) rawTarif;
        }
        if (rawTarif instanceof Number) {
            double tarifValue = ((Number) rawTarif).doubleValue();
            if (tarifValue == (long) tarifValue) {
                return ((long) tarifValue) + " DH / h";
            }
            return tarifValue + " DH / h";
        }
        return "";
    }

    // Dala li katkhrej 7alat l-wujud swa kanet Boolean wla String
    private String extractDispo(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || !extras.containsKey(MK_EXPERT_DISPO)) {
            return "";
        }
        Object rawDispo = extras.get(MK_EXPERT_DISPO);
        if (rawDispo instanceof Boolean) {
            return (Boolean) rawDispo ? "Disponible" : "Indisponible";
        }
        if (rawDispo instanceof String) {
            return (String) rawDispo;
        }
        return "";
    }
}
