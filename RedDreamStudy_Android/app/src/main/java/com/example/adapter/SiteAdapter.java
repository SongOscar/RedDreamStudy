package com.example.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.R;
import com.example.model.RedSite;

import java.util.ArrayList;
import java.util.List;

public class SiteAdapter extends RecyclerView.Adapter<SiteAdapter.ViewHolder> {
    private List<RedSite> sites = new ArrayList<>();
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onClick(RedSite site);
    }

    public void setOnItemClickListener(OnItemClickListener listener) { this.listener = listener; }

    public void setSites(List<RedSite> sites) {
        this.sites = sites != null ? sites : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_site, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int pos) {
        RedSite site = sites.get(pos);
        holder.tvName.setText(site.getSiteName());
        holder.tvCategory.setText(site.getCategory());
        holder.tvAddress.setText(site.getAddress());
        if (site.getDistance() != null) {
            holder.tvDistance.setText(String.format("%.1f km", site.getDistance()));
        }
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onClick(site);
        });
    }

    @Override
    public int getItemCount() { return sites.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvCategory, tvAddress, tvDistance;
        ViewHolder(View v) {
            super(v);
            tvName = v.findViewById(R.id.tvSiteName);
            tvCategory = v.findViewById(R.id.tvCategory);
            tvAddress = v.findViewById(R.id.tvAddress);
            tvDistance = v.findViewById(R.id.tvDistance);
        }
    }
}
