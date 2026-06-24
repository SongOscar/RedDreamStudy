package com.example.ui.collect;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.R;
import java.util.List;
import java.util.Map;

public class CollectAdapter extends BaseAdapter {
    private Context ctx;
    private List<Map<String, Object>> data;
    public CollectAdapter(Context ctx, List<Map<String, Object>> data) { this.ctx = ctx; this.data = data; }
    @Override public int getCount() { return data.size(); }
    @Override public Object getItem(int i) { return data.get(i); }
    @Override public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View v, ViewGroup p) {
        if (v == null) v = LayoutInflater.from(ctx).inflate(R.layout.item_collect, p, false);
        Map<String, Object> m = data.get(i);
        String name = m.containsKey("siteName") ? String.valueOf(m.get("siteName")) : "场馆#" + m.get("siteId");
        ((TextView)v.findViewById(R.id.tv_name)).setText(name);
        String time = m.containsKey("createTime") ? String.valueOf(m.get("createTime")) : "";
        ((TextView)v.findViewById(R.id.tv_time)).setText(time.length() > 16 ? time.substring(0, 16) : time);
        return v;
    }
}
