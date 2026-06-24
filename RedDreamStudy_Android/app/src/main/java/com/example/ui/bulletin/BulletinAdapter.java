package com.example.ui.bulletin;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.R;
import java.util.List;
import java.util.Map;

public class BulletinAdapter extends BaseAdapter {
    private Context ctx;
    private List<Map<String, Object>> data;
    public BulletinAdapter(Context ctx, List<Map<String, Object>> data) { this.ctx = ctx; this.data = data; }
    @Override public int getCount() { return data.size(); }
    @Override public Object getItem(int i) { return data.get(i); }
    @Override public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View v, ViewGroup p) {
        if (v == null) v = LayoutInflater.from(ctx).inflate(R.layout.item_bulletin, p, false);
        Map<String, Object> m = data.get(i);
        ((TextView)v.findViewById(R.id.tv_title)).setText(String.valueOf(m.getOrDefault("title", "")));
        ((TextView)v.findViewById(R.id.tv_content)).setText(String.valueOf(m.getOrDefault("content", "")));
        String time = String.valueOf(m.getOrDefault("createTime", ""));
        ((TextView)v.findViewById(R.id.tv_time)).setText(time.length() > 16 ? time.substring(0, 16) : time);
        return v;
    }
}
