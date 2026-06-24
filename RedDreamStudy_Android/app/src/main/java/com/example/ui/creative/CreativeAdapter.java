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
    private Context context;
    private List<RedCreative> list;

    public CreativeAdapter(Context context, List<RedCreative> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() { return list != null ? list.size() : 0; }

    @Override
    public Object getItem(int position) { return list != null ? list.get(position) : null; }

    @Override
    public long getItemId(int position) { return position; }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_creative, parent, false);
        }
        RedCreative c = list.get(position);
        ((TextView) convertView.findViewById(R.id.tv_title)).setText(c.getTitle());
        ((TextView) convertView.findViewById(R.id.tv_desc)).setText(c.getDescription());
        ((TextView) convertView.findViewById(R.id.tv_author)).setText("作者：" + (c.getAuthor() != null && !c.getAuthor().isEmpty() ? c.getAuthor() : "佚名"));
        String time = c.getCreateTime();
        if (time != null && time.length() > 10) time = time.substring(0, 10);
        ((TextView) convertView.findViewById(R.id.tv_time)).setText(time != null ? time : "");

        return convertView;
    }

    public void setList(List<RedCreative> list) {
        this.list = list;
        notifyDataSetChanged();
    }
}
