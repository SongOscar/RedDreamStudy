package com.example.ui.order;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.example.R;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderListAdapter extends BaseAdapter {
    private Context ctx;
    private List<Map<String, Object>> data;
    private Map<String, String> statusMap = new HashMap<>();
    { statusMap.put("PENDING", "待支付"); statusMap.put("PAID", "已支付");
      statusMap.put("CANCELLED", "已取消"); statusMap.put("FINISHED", "已完成"); }

    public OrderListAdapter(Context ctx, List<Map<String, Object>> data) { this.ctx = ctx; this.data = data; }
    @Override public int getCount() { return data.size(); }
    @Override public Object getItem(int i) { return data.get(i); }
    @Override public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View v, ViewGroup p) {
        if (v == null) v = LayoutInflater.from(ctx).inflate(R.layout.item_order_list, p, false);
        Map<String, Object> m = data.get(i);
        String site = m.containsKey("siteName") ? String.valueOf(m.get("siteName")) : "场馆#" + m.get("siteId");
        ((TextView)v.findViewById(R.id.tv_site)).setText(site);
        String type = "个人参观";
        if ("GROUP".equals(m.get("orderType"))) type = "团队参观";
        ((TextView)v.findViewById(R.id.tv_type)).setText(type);
        String status = statusMap.getOrDefault(String.valueOf(m.get("status")), String.valueOf(m.get("status")));
        ((TextView)v.findViewById(R.id.tv_status)).setText(status);
        String date = String.valueOf(m.getOrDefault("visitDate", ""));
        String time = String.valueOf(m.getOrDefault("createTime", ""));
        ((TextView)v.findViewById(R.id.tv_date)).setText("到访：" + date + "  预约：" + (time.length() > 16 ? time.substring(0, 16) : time));
        return v;
    }
}
