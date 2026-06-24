package com.example.ui.creative;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.R;
import com.example.model.RedCreative;
import java.util.List;

public class CreativeAdapter extends BaseAdapter {
    private Context ctx;
    private List<RedCreative> data;
    public CreativeAdapter(Context ctx, List<RedCreative> data) { this.ctx = ctx; this.data = data; }
    @Override public int getCount() { return data.size(); }
    @Override public Object getItem(int i) { return data.get(i); }
    @Override public long getItemId(int i) { return data.get(i).getId(); }

    @Override
    public View getView(int i, View v, ViewGroup p) {
        if (v == null) v = LayoutInflater.from(ctx).inflate(R.layout.item_creative, p, false);
        RedCreative c = data.get(i);
        ((TextView)v.findViewById(R.id.tv_title)).setText(c.getTitle());
        ((TextView)v.findViewById(R.id.tv_author)).setText("作者：" + (c.getAuthor() != null ? c.getAuthor() : "--"));
        ((TextView)v.findViewById(R.id.tv_desc)).setText(c.getDescription());
        return v;
    }
}
