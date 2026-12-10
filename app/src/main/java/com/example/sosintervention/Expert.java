package com.example.sosintervention;

// Classe temthal l-5abir (Expert) elli ya3mel tada5ol 3ajel f tatbi9 SOS Intervention
public class Expert {

    // Esm l-5abir l-kamel
    private String nom;

    // L-5tisas mta3 l-5abir (plombier, serrurier, telecom, tassli7 makinat 9ahwa...)
    private String specialite;

    // L-kelfa b sa3a b dinar tounisi (DT)
    private double tarifHoraire;

    // Noumrou t-tilifoun mta3 l-5abir
    private String telephone;

    // L-3onwan l-iliktrouni (email) mta3 l-5abir
    private String email;

    // I7dathiyat l-maw9e3 (latitude) 3al 5arita
    private double latitude;

    // I7dathiyat l-maw9e3 (longitude) 3al 5arita
    private double longitude;

    // Tbayen ken l-5abir mawjoud (true) walla machghoul (false)
    private boolean estDisponible;

    // L-mo3aref mta3 r-rasma (drawable) elli tmathel l-5tisas
    private int iconeResId;

    // Constructeur kamel bech na3tiw jami3 l-ma3loumat mta3 l-5abir wa9t l-incha2
    public Expert(
            String nom,
            String specialite,
            double tarifHoraire,
            String telephone,
            String email,
            double latitude,
            double longitude,
            boolean estDisponible,
            int iconeResId
    ) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    // Tarja3 esm l-5abir
    public String getNom() {
        return nom;
    }

    // Tarja3 l-5tisas mta3 l-5abir
    public String getSpecialite() {
        return specialite;
    }

    // Tarja3 soum s-sa3a b DT
    public double getTarifHoraire() {
        return tarifHoraire;
    }

    // Tarja3 noumrou t-tilifoun
    public String getTelephone() {
        return telephone;
    }

    // Tarja3 l-email mta3 l-5abir
    public String getEmail() {
        return email;
    }

    // Tarja3 l-latitude mta3 l-maw9e3
    public double getLatitude() {
        return latitude;
    }

    // Tarja3 l-longitude mta3 l-maw9e3
    public double getLongitude() {
        return longitude;
    }

    // Tarja3 ken l-5abir disponible walla la
    public boolean isEstDisponible() {
        return estDisponible;
    }

    // Tarja3 l-ID mta3 l-icon f res/drawable
    public int getIconeResId() {
        return iconeResId;
    }
}
