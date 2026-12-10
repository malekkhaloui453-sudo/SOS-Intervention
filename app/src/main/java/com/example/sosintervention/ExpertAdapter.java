package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Locale;

// Adapter wa7ed li yarbot lista dyal les experts m3a l-ListView
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // Constructeur yekhou el context w el ArrayList eli bech n-affichiwha
    public ExpertAdapter(@NonNull Context context, @NonNull ArrayList<Expert> experts) {
        super(context, 0, experts);
    }

    // ViewHolder bach n-sarr3ou l-affichage w ma n-3awdouch findViewById kol marra
    private static class ViewHolder {
        ImageView ivIcon;
        TextView tvNom;
        TextView tvSpecialiteVille;
        TextView tvContact;
        TextView tvGps;
        TextView tvTarif;
        TextView tvStatut;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;

        // Idha el view jdida, n-inflatiha men item_expert.xml w n-khabbiw les vues f ViewHolder
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_expert, parent, false);
            holder = new ViewHolder();
            holder.ivIcon = convertView.findViewById(R.id.ivExpertIcon);
            holder.tvNom = convertView.findViewById(R.id.tvExpertNom);
            holder.tvSpecialiteVille = convertView.findViewById(R.id.tvExpertSpecialiteVille);
            holder.tvContact = convertView.findViewById(R.id.tvExpertContact);
            holder.tvGps = convertView.findViewById(R.id.tvExpertGps);
            holder.tvTarif = convertView.findViewById(R.id.tvExpertTarif);
            holder.tvStatut = convertView.findViewById(R.id.tvExpertStatut);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        // Njibou l-expert li f had el position w n-3ammrou bih el UI
        Expert expert = getItem(position);
        if (expert != null) {
            holder.ivIcon.setImageResource(expert.getIconResId());
            holder.tvNom.setText(expert.getNom());
            holder.tvSpecialiteVille.setText(expert.getSpecialite() + " - " + expert.getVille());
            holder.tvContact.setText(expert.getTelephone() + " | " + expert.getEmail());
            holder.tvGps.setText(String.format(
                    Locale.US,
                    "GPS: %.4f, %.4f",
                    expert.getLatitude(),
                    expert.getLongitude()
            ));
            holder.tvTarif.setText(String.format(Locale.US, "%.0f DT", expert.getTarif()));

            // N-baddlou l-loun w n-nass 7asb 7alet l-woujoud (disponible wala le)
            if (expert.isDisponible()) {
                holder.tvStatut.setText("Disponible");
                holder.tvStatut.setTextColor(Color.parseColor("#2E7D32"));
            } else {
                holder.tvStatut.setText("Indisponible");
                holder.tvStatut.setTextColor(Color.parseColor("#C62828"));
            }
        }

        return convertView;
    }
}
