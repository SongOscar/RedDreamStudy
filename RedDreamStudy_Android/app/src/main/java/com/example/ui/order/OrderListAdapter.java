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

    private Map<String, String> orderTypeMap = new HashMap<>();
    { orderTypeMap.put("TICKET", "门票预约"); orderTypeMap.put("VISIT", "参观预约");
      orderTypeMap.put("GROUP", "团队参观"); }

    private Map<String, String> payMethodMap = new HashMap<>();
    { payMethodMap.put("WECHAT", "微信"); payMethodMap.put("ALIPAY", "支付宝"); }

    public OrderListAdapter(Context ctx, List<Map<String, Object>> data) { this.ctx = ctx; this.data = data; }
    @Override public int getCount() { return data.size(); }
    @Override public Object getItem(int i) { return data.get(i); }
    @Override public long getItemId(int i) { return i; }

    @Override
    public View getView(int i, View v, ViewGroup p) {
        if (v == null) v = LayoutInflater.from(ctx).inflate(R.layout.item_order_list, p, false);
        Map<String, Object> m = data.get(i);

        // siteId 格式化
        long sid = 0L;
        Object sidObj = m.get("siteId");
        if (sidObj instanceof Number) {
            sid = ((Number) sidObj).longValue();
        }
        String site = m.containsKey("siteName") && m.get("siteName") != null
                ? String.valueOf(m.get("siteName"))
                : "场馆 #" + sid;
        ((TextView)v.findViewById(R.id.tv_site)).setText(site);

        // orderType 中文映射
        Object ot = m.get("orderType");
        String typeStr = ot != null ? String.valueOf(ot) : "";
        String type = orderTypeMap.containsKey(typeStr) ? orderTypeMap.get(typeStr) : (typeStr.isEmpty() ? "门票预约" : typeStr);
        ((TextView)v.findViewById(R.id.tv_type)).setText(type);

        // status 处理
        String statusKey = m.get("status") != null ? String.valueOf(m.get("status")) : "";
        String status = statusMap.containsKey(statusKey) ? statusMap.get(statusKey) : (statusKey.isEmpty() ? "未知状态" : statusKey);
        ((TextView)v.findViewById(R.id.tv_status)).setText(status);

        // visitDate 处理
        Object vd = m.get("visitDate");
        String date = (vd != null && !String.valueOf(vd).isEmpty()) ? String.valueOf(vd) : "日期待定";

        // createTime 处理
        String time = String.valueOf(m.getOrDefault("createTime", ""));
        String displayTime = time.length() > 16 ? time.substring(0, 16) : (time.isEmpty() ? "未知" : time);

        // payMethod 处理
        Object pm = m.get("payMethod");
        String payMethod = pm != null ? String.valueOf(pm) : "";
        String payDisplay = payMethodMap.containsKey(payMethod) ? " | 支付: " + payMethodMap.get(payMethod) : "";

        ((TextView)v.findViewById(R.id.tv_date)).setText("到访：" + date + "  预约：" + displayTime + payDisplay);
        return v;
    }
}
