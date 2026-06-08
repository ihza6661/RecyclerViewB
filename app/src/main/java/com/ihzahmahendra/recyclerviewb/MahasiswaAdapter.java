package com.ihzahmahendra.recyclerviewb;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MahasiswaAdapter extends RecyclerView.Adapter<MahasiswaViewHolder> {
    private List<MahasiswaModel> mahasiswaList;
    private List<MahasiswaModel> mahasiswaListFull;
    private OnDeleteClickListener onDeleteClickListener;

    public interface OnDeleteClickListener {
        void onDeleteClick(MahasiswaModel mahasiswa);
    }

    public void setOnDeleteClickListener(OnDeleteClickListener listener) {
        this.onDeleteClickListener = listener;
    }

    public MahasiswaAdapter(List<MahasiswaModel> mahasiswaList) {
        this.mahasiswaList = mahasiswaList;
        this.mahasiswaListFull = new ArrayList<>(mahasiswaList);
    }

    public void updateData(List<MahasiswaModel> newList) {
        this.mahasiswaList = newList;
        this.mahasiswaListFull = new ArrayList<>(newList);
        notifyDataSetChanged();
    }

    public void filter(String text) {
        mahasiswaList = new ArrayList<>();
        if (text.isEmpty()) {
            mahasiswaList.addAll(mahasiswaListFull);
        } else {
            text = text.toLowerCase();
            for (MahasiswaModel item : mahasiswaListFull) {
                if (item.getNama().toLowerCase().contains(text) || item.getNim().toLowerCase().contains(text)) {
                    mahasiswaList.add(item);
                }
            }
        }
        notifyDataSetChanged();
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
        
        // Setup JP Badge
        holder.textViewJPBadge.setText(mahasiswa.getJp());
        GradientDrawable badgeBackground = (GradientDrawable) holder.textViewJPBadge.getBackground();
        if (mahasiswa.getJp().equalsIgnoreCase("TI")) {
            badgeBackground.setColor(Color.parseColor("#2196F3")); // Blue for TI
        } else if (mahasiswa.getJp().equalsIgnoreCase("SI")) {
            badgeBackground.setColor(Color.parseColor("#4CAF50")); // Green for SI
        } else {
            badgeBackground.setColor(Color.parseColor("#9E9E9E")); // Gray for others
        }

        if (mahasiswa.getJenisKelamin().equalsIgnoreCase("Laki-laki") || mahasiswa.getJenisKelamin().equalsIgnoreCase("L")) {
            holder.imageViewMahasiswa.setImageResource(R.drawable.boy);
        } else {
            holder.imageViewMahasiswa.setImageResource(R.drawable.girl);
        }

        holder.buttonHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (onDeleteClickListener != null) {
                    onDeleteClickListener.onDeleteClick(mahasiswa);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mahasiswaList.size();
    }
}