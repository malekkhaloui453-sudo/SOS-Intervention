package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;

import java.util.List;

// Adapter mta3 ListView bech na3rdhou lista mta3 l-5ubara2 b layout item_expert.xml
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // Constructeur ya5ou l-context w lista mta3 l-5ubara2
    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        final View rowView;
        final ViewHolder holder;

        // Ken l-view ma t3amletch men 9bal, nsawwrouha men item_expert.xml w nkhaznou l-views f ViewHolder
        if (convertView == null) {
            rowView = LayoutInflater.from(getContext()).inflate(R.layout.item_expert, parent, false);
            holder = new ViewHolder(rowView);
            rowView.setTag(holder);
        } else {
            // Nsta3mlou l-ViewHolder l-9dim wa9t l-recycling mta3 ListView
            rowView = convertView;
            holder = (ViewHolder) rowView.getTag();
        }

        // Njibou l-5abir l-mawjoud f hal position
        Expert expert = getItem(position);
        if (expert == null) {
            return rowView;
        }

        // N3abbiw l-icon mta3 l-5tisas, l-esm, w l-5tisas
        holder.ivSpecialiteIcon.setImageResource(expert.getIconeResId());
        holder.tvNomExpert.setText(expert.getNom());
        holder.tvSpecialite.setText(expert.getSpecialite());

        // Nsawwgou s-soum b DT/h (bela fawassel zayda ken 3adad s7i7)
        double tarif = expert.getTarifHoraire();
        String tarifText = (tarif == (long) tarif)
                ? ((long) tarif + " DT/h")
                : (tarif + " DT/h");
        holder.tvTarifHoraire.setText(tarifText);

        // Nbadlou d-dwayra l-5adhra walla l-7amra 7asb ken l-5abir disponible walla la
        if (expert.isEstDisponible()) {
            holder.ivDisponibiliteDot.setImageResource(R.drawable.dot_green);
        } else {
            holder.ivDisponibiliteDot.setImageResource(R.drawable.dot_red);
        }

        // 9a3ida mta3 t-tazyin: ken mouch disponible w soumou akther men 50 DT/h
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            // Nbadlou khalfiyet s-saff l-rmadi (LTGRAY) w s-soum l-a7mar mchatteb
            if (rowView instanceof CardView) {
                ((CardView) rowView).setCardBackgroundColor(Color.LTGRAY);
            } else {
                rowView.setBackgroundColor(Color.LTGRAY);
            }
            holder.tvTarifHoraire.setTextColor(Color.RED);
            holder.tvTarifHoraire.setPaintFlags(holder.tvTarifHoraire.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // Nraj3ou l-khalfiya (TRANSPARENT), loun s-soum l-asli, w nna7iw t-tachtib bech l-recycling ma yfassedch l-3anasir l-o5rin
            if (rowView instanceof CardView) {
                ((CardView) rowView).setCardBackgroundColor(Color.TRANSPARENT);
            } else {
                rowView.setBackgroundColor(Color.TRANSPARENT);
            }
            holder.tvTarifHoraire.setTextColor(holder.defaultTarifColor);
            holder.tvTarifHoraire.setPaintFlags(holder.tvTarifHoraire.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }

        return rowView;
    }

    // Classe da5iliya tchedd l-references mta3 l-views bech n7assnou s-sor3a mta3 ListView
    private static class ViewHolder {
        final ImageView ivSpecialiteIcon;
        final TextView tvNomExpert;
        final TextView tvSpecialite;
        final TextView tvTarifHoraire;
        final ImageView ivDisponibiliteDot;
        final int defaultTarifColor;

        ViewHolder(@NonNull View itemView) {
            ivSpecialiteIcon = itemView.findViewById(R.id.ivSpecialiteIcon);
            tvNomExpert = itemView.findViewById(R.id.tvNomExpert);
            tvSpecialite = itemView.findViewById(R.id.tvSpecialite);
            tvTarifHoraire = itemView.findViewById(R.id.tvTarifHoraire);
            ivDisponibiliteDot = itemView.findViewById(R.id.ivDisponibiliteDot);
            // Nkhaznou loun s-soum l-asli men item_expert.xml bech nraj3ouh f else
            defaultTarifColor = tvTarifHoraire.getCurrentTextColor();
        }
    }
}
