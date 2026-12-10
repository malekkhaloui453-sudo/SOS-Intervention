package com.example.sosintervention;

import androidx.annotation.DrawableRes;

// Class Expert: t-mathel kol 7irafi dyal t-tawari2 l-manziliya f Tounes
public class Expert {

    // Esm l-expert w nou3 l-khedma w l-wilaya
    private final String nom;
    private final String specialite;
    private final String ville;

    // 7alet l-woujoud (disponible) w s-soum b d-dinar t-tounsi (DT)
    private final boolean disponible;
    private final double tarif;

    // I7dathiyat GPS f Tounes (latitude w longitude)
    private final double latitude;
    private final double longitude;

    // Ma3loumat l-ittisal (noumrou tilifoun w email) w l-icon
    private final String telephone;
    private final String email;
    @DrawableRes
    private final int iconResId;

    // Constructeur bach n-3amrou kol ma3loumat l-expert marra wa7da
    public Expert(
            String nom,
            String specialite,
            String ville,
            boolean disponible,
            double tarif,
            double latitude,
            double longitude,
            String telephone,
            String email,
            @DrawableRes int iconResId
    ) {
        this.nom = nom;
        this.specialite = specialite;
        this.ville = ville;
        this.disponible = disponible;
        this.tarif = tarif;
        this.latitude = latitude;
        this.longitude = longitude;
        this.telephone = telephone;
        this.email = email;
        this.iconResId = iconResId;
    }

    // Getters bach na9raw ma3loumat l-expert men bara
    public String getNom() {
        return nom;
    }

    public String getSpecialite() {
        return specialite;
    }

    public String getVille() {
        return ville;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public double getTarif() {
        return tarif;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public String getTelephone() {
        return telephone;
    }

    public String getEmail() {
        return email;
    }

    @DrawableRes
    public int getIconResId() {
        return iconResId;
    }
}
