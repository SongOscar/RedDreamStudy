package com.example.ui.notice;

import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.R;
import com.example.model.RedNotification;
import java.util.List;

public class NoticeAdapter extends BaseAdapter {
    private Context ctx;
    private List<RedNotification> data;
    public NoticeAdapter(Context ctx, List<RedNotification> data) { this.ctx = ctx; this.data = data; }
    @Override public int getCount() { return data.size(); }
    @Override public Object getItem(int i) { return data.get(i); }
    @Override public long getItemId(int i) { return data.get(i).getId(); }

    @Override
    public View getView(int i, View v, ViewGroup p) {
        if (v == null) v = LayoutInflater.from(ctx).inflate(R.layout.item_notice, p, false);
        RedNotification n = data.get(i);
        TextView tvTitle = v.findViewById(R.id.tv_title);
        tvTitle.setText(n.getTitle());
        if (n.getIsRead() != null && !n.getIsRead()) {
            tvTitle.setTypeface(null, Typeface.BOLD);
        }
        ((TextView)v.findViewById(R.id.tv_time)).setText(n.getCreateTime() != null ? n.getCreateTime().substring(0, 16) : "");
        ((TextView)v.findViewById(R.id.tv_content)).setText(n.getContent());
        return v;
    }
}
