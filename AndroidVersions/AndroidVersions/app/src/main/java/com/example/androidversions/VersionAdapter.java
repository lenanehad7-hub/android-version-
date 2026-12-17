package com.example.androidversions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class VersionAdapter extends RecyclerView.Adapter<VersionAdapter.VersionViewHolder> {

    private List<AndroidVersion> versionList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(AndroidVersion version);
    }

    public VersionAdapter(List<AndroidVersion> versionList, OnItemClickListener listener) {
        this.versionList = versionList;
        this.listener = listener;
    }

    public void updateList(List<AndroidVersion> newList) {
        this.versionList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_version, parent, false);
        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion version = versionList.get(position);
        holder.ivLogo.setImageResource(version.getImageResId());
        holder.tvCodeName.setText(version.getCodeName());
        holder.tvVersion.setText(version.getVersion());

        // Alternating row colors (Even vs Odd positions)
        if (position % 2 == 0) {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#F3F4F6")); // Light grey/blue for even
        } else {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#FFFFFF")); // White for odd
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(version);
            }
        });
    }

    @Override
    public int getItemCount() {
        return versionList != null ? versionList.size() : 0;
    }

    public static class VersionViewHolder extends RecyclerView.ViewHolder {
        ImageView ivLogo;
        TextView tvCodeName;
        TextView tvVersion;
        MaterialCardView cardView;

        public VersionViewHolder(@NonNull View itemView) {
            super(itemView);
            ivLogo = itemView.findViewById(R.id.ivLogo);
            tvCodeName = itemView.findViewById(R.id.tvCodeName);
            tvVersion = itemView.findViewById(R.id.tvVersion);
            cardView = itemView.findViewById(R.id.cardViewItem);
        }
    }
}
