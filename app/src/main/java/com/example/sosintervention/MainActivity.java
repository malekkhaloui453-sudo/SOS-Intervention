package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.materialswitch.MaterialSwitch;

import java.util.ArrayList;

// Activity ra2isiya dyal ta6bi9 SOS Intervention
public class MainActivity extends AppCompatActivity {

    // Cles dyal Intent.putExtra kollhom yabdew b MK_
    public static final String MK_EXPERT_NOM = "MK_EXPERT_NOM";
    public static final String MK_EXPERT_SPECIALITE = "MK_EXPERT_SPECIALITE";
    public static final String MK_EXPERT_VILLE = "MK_EXPERT_VILLE";
    public static final String MK_EXPERT_DISPO = "MK_EXPERT_DISPO";
    public static final String MK_EXPERT_TARIF = "MK_EXPERT_TARIF";
    public static final String MK_EXPERT_LAT = "MK_EXPERT_LAT";
    public static final String MK_EXPERT_LON = "MK_EXPERT_LON";
    public static final String MK_EXPERT_TEL = "MK_EXPERT_TEL";
    public static final String MK_EXPERT_EMAIL = "MK_EXPERT_EMAIL";
    public static final String MK_EXPERT_ICONE = "MK_EXPERT_ICONE";
    public static final String MK_POSITION = "MK_POSITION";
    public static final String MK_TOTAL = "MK_TOTAL";

    // Les listes w l-adapter li bech n-khaddmou bihom f l-Activity
    private ArrayList<Expert> allExperts;
    private ArrayList<Expert> displayedExperts;
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // N-fa33lou edge-to-edge w n-rabtou layout activity_main.xml
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // N-jibbou references dyal s-switch w l-ListView men XML
        MaterialSwitch switchDisponibles = findViewById(R.id.switchDisponibles);
        ListView listViewInterventions = findViewById(R.id.listViewInterventions);

        // N-3amrou lista fiha 14 experts mta3 tawari2 manziliya f Tounes
        allExperts = chargerExpertsTunisie();

        // N-7adhrou lista li t-tbadel w n-sna3ou instance wa7da barka men ExpertAdapter
        displayedExperts = new ArrayList<>(allExperts);
        adapter = new ExpertAdapter(this, displayedExperts);
        listViewInterventions.setAdapter(adapter);

        // Ki y-tbadel s-switch, n-baddlou el lista f nafs l-adapter w n-3aytou notifyDataSetChanged()
        switchDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> filtrerExperts(isChecked));

        // Ki y-cliqui l-utilisateur 3la ay expert f l-ListView, n-7ellou DetailActivity b Intent sari7
        listViewInterventions.setOnItemClickListener((parent, view, position, id) -> {
            // N-jibbou l-expert li t-cliqua men l-lista l-ma3rouda 7aliyan
            Expert expertClique = displayedExperts.get(position);

            // N-7adhrou Intent sari7 (explicite) l DetailActivity
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            // N-ba3thou kol les champs dyal l-expert b prefix MK_
            intent.putExtra(MK_EXPERT_NOM, expertClique.getNom());
            intent.putExtra(MK_EXPERT_SPECIALITE, expertClique.getSpecialite());
            intent.putExtra(MK_EXPERT_VILLE, expertClique.getVille());
            intent.putExtra(MK_EXPERT_DISPO, expertClique.isDisponible());
            intent.putExtra(MK_EXPERT_TARIF, expertClique.getTarif());
            intent.putExtra(MK_EXPERT_LAT, expertClique.getLatitude());
            intent.putExtra(MK_EXPERT_LON, expertClique.getLongitude());
            intent.putExtra(MK_EXPERT_TEL, expertClique.getTelephone());
            intent.putExtra(MK_EXPERT_EMAIL, expertClique.getEmail());
            intent.putExtra(MK_EXPERT_ICONE, expertClique.getIconResId());

            // N-ba3thou l-position (1-based) w 3adad l-3anasir l-ma3rouda f l-lista
            intent.putExtra(MK_POSITION, position + 1);
            intent.putExtra(MK_TOTAL, displayedExperts.size());

            // N-baddiw DetailActivity
            startActivity(intent);
        });
    }

    // Fonction t-3abbi ArrayList<Expert> b 14 experts f modon Tounes b kol anwa3hom
    private ArrayList<Expert> chargerExpertsTunisie() {
        ArrayList<Expert> experts = new ArrayList<>();

        // 1. Experts disponibles (mowajjidin)
        experts.add(new Expert(
                "Youssef Trabelsi",
                "Plombier",
                "Tunis",
                true,
                45.0,
                36.8065,
                10.1815,
                "+216 22 415 890",
                "youssef.trabelsi@sos-tn.com",
                R.drawable.ic_plumbing
        ));
        experts.add(new Expert(
                "Amira Ben Ali",
                "Electricienne",
                "Ariana",
                true,
                50.0,
                36.8625,
                10.1956,
                "+216 55 312 741",
                "amira.benali@sos-tn.com",
                R.drawable.ic_electrical
        ));
        experts.add(new Expert(
                "Mehdi Gharbi",
                "Serrurier",
                "La Marsa",
                true,
                60.0,
                36.8782,
                10.3247,
                "+216 98 654 321",
                "mehdi.gharbi@sos-tn.com",
                R.drawable.ic_locksmith
        ));
        experts.add(new Expert(
                "Sami Bouazizi",
                "Climatisation",
                "Sousse",
                true,
                70.0,
                35.8256,
                10.6369,
                "+216 24 876 543",
                "sami.bouazizi@sos-tn.com",
                R.drawable.ic_hvac
        ));
        experts.add(new Expert(
                "Nizar Khelifi",
                "Vitrier",
                "Sfax",
                true,
                40.0,
                34.7406,
                10.7603,
                "+216 50 119 228",
                "nizar.khelifi@sos-tn.com",
                R.drawable.ic_glass
        ));
        experts.add(new Expert(
                "Rami Jaziri",
                "Bricoleur Multi-services",
                "Nabeul",
                true,
                35.0,
                36.4561,
                10.7376,
                "+216 29 774 330",
                "rami.jaziri@sos-tn.com",
                R.drawable.ic_handyman
        ));

        // 2. Experts indisponibles b tarif <= 50 DT
        experts.add(new Expert(
                "Karim Mansouri",
                "Plombier",
                "Ben Arous",
                false,
                35.0,
                36.7531,
                10.2189,
                "+216 21 903 412",
                "karim.mansouri@sos-tn.com",
                R.drawable.ic_plumbing
        ));
        experts.add(new Expert(
                "Hatem Ayari",
                "Electricien",
                "Bizerte",
                false,
                45.0,
                37.2744,
                9.8739,
                "+216 53 608 194",
                "hatem.ayari@sos-tn.com",
                R.drawable.ic_electrical
        ));
        experts.add(new Expert(
                "Wael Cherni",
                "Serrurier",
                "Kairouan",
                false,
                50.0,
                35.6781,
                10.0963,
                "+216 97 231 845",
                "wael.cherni@sos-tn.com",
                R.drawable.ic_locksmith
        ));
        experts.add(new Expert(
                "Anis Hammami",
                "Bricoleur Multi-services",
                "Gabes",
                false,
                40.0,
                33.8815,
                10.0982,
                "+216 26 447 920",
                "anis.hammami@sos-tn.com",
                R.drawable.ic_handyman
        ));

        // 3. Experts indisponibles b tarif > 50 DT
        experts.add(new Expert(
                "Bilel Masmoudi",
                "Chauffagiste",
                "Hammamet",
                false,
                75.0,
                36.4000,
                10.6167,
                "+216 58 330 612",
                "bilel.masmoudi@sos-tn.com",
                R.drawable.ic_hvac
        ));
        experts.add(new Expert(
                "Tarek Jebali",
                "Serrurier",
                "Monastir",
                false,
                65.0,
                35.7643,
                10.8113,
                "+216 92 814 509",
                "tarek.jebali@sos-tn.com",
                R.drawable.ic_locksmith
        ));
        experts.add(new Expert(
                "Fares Dridi",
                "Vitrier",
                "Gafsa",
                false,
                85.0,
                34.4250,
                8.7842,
                "+216 25 591 047",
                "fares.dridi@sos-tn.com",
                R.drawable.ic_glass
        ));
        experts.add(new Expert(
                "Walid Ben Salem",
                "Climatisation",
                "Djerba",
                false,
                110.0,
                33.8750,
                10.8575,
                "+216 99 702 186",
                "walid.bensalem@sos-tn.com",
                R.drawable.ic_hvac
        ));

        return experts;
    }

    // T-filtri l-lista men ghir ma t-khla9 ExpertAdapter jdid
    private void filtrerExperts(boolean uniquementDisponibles) {
        // N-farrghou lista l-7aliya dyal l-adapter
        displayedExperts.clear();

        if (uniquementDisponibles) {
            // N-zidou ghir les experts li disponibles
            for (Expert expert : allExperts) {
                if (expert.isDisponible()) {
                    displayedExperts.add(expert);
                }
            }
        } else {
            // N-rajj3ou kol les experts f l-lista
            displayedExperts.addAll(allExperts);
        }

        // N-3almou nafs l-adapter belli l-donnees t-baddlou
        adapter.notifyDataSetChanged();
    }
}
