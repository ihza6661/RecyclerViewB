package com.ihzahmahendra.recyclerviewb;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MahasiswaAdapter extends RecyclerView.Adapter<MahasiswaViewHolder> {
    private List<MahasiswaModel> mahasiswaList;

    public MahasiswaAdapter(List<MahasiswaModel> mahasiswaList) {
        this.mahasiswaList = mahasiswaList;
    }

    @NonNull
    @Override
    public MahasiswaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_mahasiswa, parent, false);
        return new MahasiswaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MahasiswaViewHolder holder, int position) {
        MahasiswaModel mahasiswa = mahasiswaList.get(position);
        holder.textViewNIM.setText(mahasiswa.getNim());
        holder.textViewNama.setText(mahasiswa.getNama());
        holder.textViewJenisKelamin.setText(mahasiswa.getJenisKelamin());
        holder.textViewJP.setText(mahasiswa.getJp());

        if (mahasiswa.getJenisKelamin().equalsIgnoreCase("Laki-laki") || mahasiswa.getJenisKelamin().equalsIgnoreCase("L")) {
            holder.imageViewMahasiswa.setImageResource(R.drawable.boy);
        } else {
            holder.imageViewMahasiswa.setImageResource(R.drawable.girl);
        }
    }

    @Override
    public int getItemCount() {
        return mahasiswaList.size();
    }
}