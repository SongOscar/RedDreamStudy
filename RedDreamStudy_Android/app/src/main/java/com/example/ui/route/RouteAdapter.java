package com.example.ui.route;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.R;
import com.example.model.RedStudyRoute;
import java.util.List;

public class RouteAdapter extends BaseAdapter {
    private Context ctx;
    private List<RedStudyRoute> data;

    public RouteAdapter(Context ctx, List<RedStudyRoute> data) { this.ctx = ctx; this.data = data; }

    @Override public int getCount() { return data.size(); }
    @Override public Object getItem(int i) { return data.get(i); }
    @Override public long getItemId(int i) { return data.get(i).getId(); }

    @Override
    public View getView(int i, View v, ViewGroup parent) {
        if (v == null) v = LayoutInflater.from(ctx).inflate(R.layout.item_route, parent, false);
        RedStudyRoute r = data.get(i);
        ((TextView)v.findViewById(R.id.tv_name)).setText(r.getRouteName());
        String meta = (r.getDuration() != null ? r.getDuration() : "") + " | " +
                      (r.getSiteCount() != null ? r.getSiteCount() + "个场馆" : "") + " | " +
                      (r.getDifficulty() != null ? r.getDifficulty() : "");
        ((TextView)v.findViewById(R.id.tv_meta)).setText(meta);
        ((TextView)v.findViewById(R.id.tv_desc)).setText(r.getDescription());
        return v;
    }
}
