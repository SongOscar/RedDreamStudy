package com.example.ui.mine;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.R;
import com.example.api.ApiClient;
import com.example.utils.TokenManager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CheckinListActivity extends AppCompatActivity {
    private ProgressBar progressBar;
    private ListView listView;
    private TextView tvEmpty;
    private List<Map<String, Object>> dataList = new ArrayList<>();
    private SimpleAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diary_list);

        progressBar = findViewById(R.id.progressBar);
        listView = findViewById(R.id.list_view);
        tvEmpty = findViewById(R.id.tvEmpty);

        adapter = new SimpleAdapter(this, dataList,
            android.R.layout.simple_list_item_2,
            new String[]{"title", "time"},
            new int[]{android.R.id.text1, android.R.id.text2});
        listView.setAdapter(adapter);
        listView.setEmptyView(tvEmpty);

        loadData();
    }

    private void loadData() {
        showLoading();
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);

                List<Map<String, Object>> records = api.getCheckinRecords();
                runOnUiThread(() -> {
                    dataList.clear();
                    if (records != null && !records.isEmpty()) {
                        for (Map<String, Object> r : records) {
                            Map<String, Object> item = new HashMap<>();
                            Object siteName = r.get("siteName");
                            item.put("title", "打卡场馆：" + (siteName != null ? String.valueOf(siteName) : "未知"));
                            Object time = r.get("checkinTime");
                            item.put("time", "时间：" + (time != null ? String.valueOf(time) : "未知"));
                            dataList.add(item);
                        }
                        adapter.notifyDataSetChanged();
                        showContent();
                    } else {
                        tvEmpty.setText("暂无打卡记录");
                        showEmpty();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    tvEmpty.setText("加载失败");
                    showEmpty();
                    Toast.makeText(CheckinListActivity.this,
                        "加载失败: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private void showLoading() { progressBar.setVisibility(View.VISIBLE); listView.setVisibility(View.GONE); }
    private void showContent() { progressBar.setVisibility(View.GONE); listView.setVisibility(View.VISIBLE); }
    private void showEmpty() { progressBar.setVisibility(View.GONE); listView.setVisibility(View.VISIBLE); }
}
