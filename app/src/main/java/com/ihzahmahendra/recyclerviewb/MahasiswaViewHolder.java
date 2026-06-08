package com.ihzahmahendra.recyclerviewb;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MahasiswaViewHolder extends RecyclerView.ViewHolder {
    public ImageView imageViewMahasiswa;
    public TextView textViewNIM, textViewNama, textViewJenisKelamin, textViewJPBadge;
    public ImageButton buttonHapus;

    public MahasiswaViewHolder(@NonNull View itemView) {
        super(itemView);
        imageViewMahasiswa = itemView.findViewById(R.id.imageViewMahasiswa);
        textViewNIM = itemView.findViewById(R.id.textViewNIM);
        textViewNama = itemView.findViewById(R.id.textViewNama);
        textViewJenisKelamin = itemView.findViewById(R.id.textViewJenisKelamin);
        textViewJPBadge = itemView.findViewById(R.id.textViewJPBadge);
        buttonHapus = itemView.findViewById(R.id.buttonHapus);
    }
}