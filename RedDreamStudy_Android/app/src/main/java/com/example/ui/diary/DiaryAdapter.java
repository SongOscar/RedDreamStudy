package com.example.ui.diary;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.R;
import com.example.model.RedDiary;
import java.util.List;

public class DiaryAdapter extends BaseAdapter {
    private Context ctx;
    private List<RedDiary> data;
    public DiaryAdapter(Context ctx, List<RedDiary> data) { this.ctx = ctx; this.data = data; }
    @Override public int getCount() { return data.size(); }
    @Override public Object getItem(int i) { return data.get(i); }
    @Override public long getItemId(int i) { return data.get(i).getId(); }

    @Override
    public View getView(int i, View v, ViewGroup p) {
        if (v == null) v = LayoutInflater.from(ctx).inflate(R.layout.item_diary, p, false);
        RedDiary d = data.get(i);
        ((TextView)v.findViewById(R.id.tv_nickname)).setText(d.getNickname() != null ? d.getNickname() : "研学伙伴");
        ((TextView)v.findViewById(R.id.tv_content)).setText(d.getContent());
        String meta = (d.getLikeCount() != null ? d.getLikeCount() + " 赞" : "") + " | " +
                      (d.getCreateTime() != null ? d.getCreateTime().substring(0, 16) : "");
        ((TextView)v.findViewById(R.id.tv_meta)).setText(meta);
        return v;
    }
}
