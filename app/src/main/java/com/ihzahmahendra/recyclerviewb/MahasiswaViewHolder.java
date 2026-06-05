package com.ihzahmahendra.recyclerviewb;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MahasiswaViewHolder extends RecyclerView.ViewHolder {
    public ImageView imageViewMahasiswa;
    public TextView textViewNIM, textViewNama, textViewJenisKelamin, textViewJP;

    public MahasiswaViewHolder(@NonNull View itemView) {
        super(itemView);
        imageViewMahasiswa = itemView.findViewById(R.id.imageViewMahasiswa);
        textViewNIM = itemView.findViewById(R.id.textViewNIM);
        textViewNama = itemView.findViewById(R.id.textViewNama);
        textViewJenisKelamin = itemView.findViewById(R.id.textViewJenisKelamin);
        textViewJP = itemView.findViewById(R.id.textViewJP);
    }
}