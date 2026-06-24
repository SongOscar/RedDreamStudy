package com.example.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BannerAdapter extends RecyclerView.Adapter<BannerAdapter.ViewHolder> {
    private List<Map<String, Object>> banners = new ArrayList<>();
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onClick(Map<String, Object> banner);
    }

    public void setOnItemClickListener(OnItemClickListener listener) { this.listener = listener; }

    public void setBanners(List<Map<String, Object>> banners) {
        this.banners = banners != null ? banners : new ArrayList<>();
        notifyDataSetChanged();
    }

    public int getRealCount() { return banners.size(); }

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext())
            .inflate(R.layout.item_banner, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        int realPos = position % banners.size();
        Map<String, Object> banner = banners.get(realPos);
        String imageUrl = (String) banner.get("imageUrl");
        if (imageUrl != null && !imageUrl.isEmpty()) {
            imageUrl = imageUrl.replace("localhost", "10.0.2.2");
            Glide.with(holder.imageView.getContext())
                .load(imageUrl)
                .placeholder(R.drawable.banner_placeholder)
                .error(R.drawable.banner_placeholder)
                .into(holder.imageView);
        }
        holder.imageView.setOnClickListener(v -> {
            if (listener != null) listener.onClick(banner);
        });
    }

    @Override
    public int getItemCount() { return banners.isEmpty() ? 0 : Integer.MAX_VALUE; }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        ViewHolder(View v) {
            super(v);
            imageView = v.findViewById(R.id.ivBanner);
        }
    }
}
