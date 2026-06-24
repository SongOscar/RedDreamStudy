package com.example.ui.cert;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.R;
import com.example.model.RedCertificate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CertAdapter extends BaseAdapter {
    private Context ctx;
    private List<RedCertificate> data;
    private Map<String, String> typeMap = new HashMap<>();
    { typeMap.put("STUDY", "研学证书"); typeMap.put("PARTY", "党建证书"); typeMap.put("VISIT", "参观证书"); }

    public CertAdapter(Context ctx, List<RedCertificate> data) { this.ctx = ctx; this.data = data; }
    @Override public int getCount() { return data.size(); }
    @Override public Object getItem(int i) { return data.get(i); }
    @Override public long getItemId(int i) { return data.get(i).getId(); }

    @Override
    public View getView(int i, View v, ViewGroup p) {
        if (v == null) v = LayoutInflater.from(ctx).inflate(R.layout.item_cert, p, false);
        RedCertificate c = data.get(i);
        ((TextView)v.findViewById(R.id.tv_type)).setText(
            typeMap.getOrDefault(c.getCertType(), c.getCertType()));
        ((TextView)v.findViewById(R.id.tv_no)).setText("编号：" + (c.getCertNo() != null ? c.getCertNo() : "--"));
        ((TextView)v.findViewById(R.id.tv_time)).setText(
            "获得时间：" + (c.getCreateTime() != null ? c.getCreateTime().substring(0, 16) : "--"));
        return v;
    }
}
