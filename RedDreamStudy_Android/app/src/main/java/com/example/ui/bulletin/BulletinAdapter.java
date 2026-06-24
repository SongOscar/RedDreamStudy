package com.example.ui.bulletin;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.R;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class BulletinAdapter extends BaseAdapter {
    private Context ctx;
    private List<Map<String, Object>> data;
    private Set<Long> readIds;

    public BulletinAdapter(Context ctx, List<Map<String, Object>> data, Set<Long> readIds) {
        this.ctx = ctx;
        this.data = data;
        this.readIds = readIds;
    }

    @Override public int getCount() { return data.size(); }
    @Override public Object getItem(int i) { return data.get(i); }
    @Override public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View v, ViewGroup p) {
        if (v == null) v = LayoutInflater.from(ctx).inflate(R.layout.item_bulletin, p, false);
        Map<String, Object> m = data.get(i);

        // 判断已读状态
        long id = 0;
        Object idObj = m.get("id");
        if (idObj instanceof Number) {
            id = ((Number) idObj).longValue();
        }
        boolean isRead = readIds != null && readIds.contains(id);

        TextView tvTitle = v.findViewById(R.id.tv_title);
        tvTitle.setText(String.valueOf(m.getOrDefault("title", "")));
        // 已读普通字体，未读粗体
        tvTitle.setTypeface(null, isRead ? Typeface.NORMAL : Typeface.BOLD);

        ((TextView)v.findViewById(R.id.tv_content)).setText(String.valueOf(m.getOrDefault("content", "")));
        String time = String.valueOf(m.getOrDefault("createTime", ""));
        ((TextView)v.findViewById(R.id.tv_time)).setText(time.length() > 16 ? time.substring(0, 16) : time);
        return v;
    }
}
