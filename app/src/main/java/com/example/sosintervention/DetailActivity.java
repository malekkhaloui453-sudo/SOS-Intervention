package com.example.sosintervention;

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
    private String expertNom = "";
    private String expertSpecialite = "";
    private String expertTarif = "";
    private String expertTel = "";
    private String expertEmail = "";
    private double expertLat;
    private double expertLon;
    private String expertDispo = "";
    private int expertIconeResId = R.drawable.ic_expert_specialty;
    private int position = 1;
    private int total = 1;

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

        // Qad l-listeners dyal l-boutons b l-Intents l-mo2ammina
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

    // Dala li kat7addad l-af3al dyal 3 boutons b l-Intents l-mo2ammina
    private void setupActions() {
        // 1) Bouton "Appeler": Intent.ACTION_DIAL m3a Uri "tel:" + telephone
        btnCall.setOnClickListener(v -> {
            if (expertTel.trim().isEmpty()) {
                Toast.makeText(this, R.string.error_action_dial_unavailable, Toast.LENGTH_LONG).show();
                return;
            }
            Intent dialIntent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + expertTel));
            startImplicitIntentSafely(dialIntent, R.string.error_action_dial_unavailable);
        });

        // 2) Bouton "Localiser": Intent.ACTION_VIEW m3a Uri geo:lat,lon?q=lat,lon(nom)
        btnLocate.setOnClickListener(v -> {
            Uri geoUri = Uri.parse("geo:" + expertLat + "," + expertLon
                    + "?q=" + expertLat + "," + expertLon
                    + "(" + Uri.encode(expertNom) + ")");
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, geoUri);
            startImplicitIntentSafely(mapIntent, R.string.error_action_map_unavailable);
        });

        // 3) Bouton "Demander un devis": Intent.ACTION_SENDTO m3a mailto: o l-mawdo3 o nass m3amar
        btnRequestQuote.setOnClickListener(v -> {
            if (expertEmail.trim().isEmpty()) {
                Toast.makeText(this, R.string.error_action_email_unavailable, Toast.LENGTH_LONG).show();
                return;
            }
            Intent emailIntent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + expertEmail));
            // Ta3mar EXTRA_SUBJECT o EXTRA_TEXT b smiya o l-ikhtisas o l-imda2 Malek Khaloui
            String subject = "Demande de devis - " + expertSpecialite + " (" + expertNom + ")";
            String body = "Bonjour " + expertNom + ",\n\n"
                    + "Je souhaite demander un devis pour une intervention en " + expertSpecialite + ".\n"
                    + "Merci de me communiquer vos tarifs et disponibilités.\n\n"
                    + "Cordialement,\n"
                    + "Malek Khaloui";
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, subject);
            emailIntent.putExtra(Intent.EXTRA_TEXT, body);
            startImplicitIntentSafely(emailIntent, R.string.error_action_email_unavailable);
        });
    }

    // Dala dyal l-aman: katf7as resolveActivity(getPackageManager()) != null 9bel ay startActivity
    private void startImplicitIntentSafely(Intent intent, int errorMsgResId) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            // Ila makanch app li t9dar t3alaj had l-action, nbayno Toast wad7a l l-user
            Toast.makeText(this, errorMsgResId, Toast.LENGTH_LONG).show();
        }
    }

    // Dala li katjib String extra m3a 9ima farigha ila kan null
    private String getStringExtraSafe(Intent intent, String key) {
        String value = intent.getStringExtra(key);
        return value != null ? value : "";
    }

    // Dala li katkhrej taman b sa3a swa kan String, double wla int
    private String extractTarif(Intent intent) {
        if (!intent.hasExtra(MK_EXPERT_TARIF)) {
            return "";
        }
        String stringTarif = intent.getStringExtra(MK_EXPERT_TARIF);
        if (stringTarif != null) {
            return stringTarif;
        }
        double doubleTarif = intent.getDoubleExtra(MK_EXPERT_TARIF, Double.NaN);
        if (!Double.isNaN(doubleTarif)) {
            if (doubleTarif == (long) doubleTarif) {
                return ((long) doubleTarif) + " DH / h";
            }
            return doubleTarif + " DH / h";
        }
        int intTarif = intent.getIntExtra(MK_EXPERT_TARIF, Integer.MIN_VALUE);
        if (intTarif != Integer.MIN_VALUE) {
            return intTarif + " DH / h";
        }
        return "";
    }

    // Dala li katkhrej 7alat l-wujud swa kanet String wla Boolean
    private String extractDispo(Intent intent) {
        if (!intent.hasExtra(MK_EXPERT_DISPO)) {
            return "";
        }
        String stringDispo = intent.getStringExtra(MK_EXPERT_DISPO);
        if (stringDispo != null) {
            return stringDispo;
        }
        boolean boolDispo = intent.getBooleanExtra(MK_EXPERT_DISPO, false);
        return boolDispo ? "Disponible" : "Indisponible";
    }
}
