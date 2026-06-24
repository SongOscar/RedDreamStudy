package com.example.ui.bulletin;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.R;
import com.example.api.ApiClient;
import com.example.utils.TokenManager;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class BulletinActivity extends AppCompatActivity {
    private ProgressBar progressBar;
    private ListView listView;
    private TextView tvEmpty;
    private List<Map<String, Object>> dataList = new ArrayList<>();
    private BulletinAdapter adapter;
    private Set<Long> readIds = new HashSet<>();
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bulletin);
        progressBar = findViewById(R.id.progressBar);
        listView = findViewById(R.id.list_view);
        tvEmpty = findViewById(R.id.tvEmpty);

        prefs = getSharedPreferences("bulletin_read", Context.MODE_PRIVATE);
        loadReadIds();

        adapter = new BulletinAdapter(this, dataList, readIds);
        listView.setAdapter(adapter);
        listView.setEmptyView(tvEmpty);

        // 点击查看详情
        listView.setOnItemClickListener((parent, view, position, id2) -> {
            Map<String, Object> item = dataList.get(position);
            showDetailDialog(item, position);
        });

        loadData();
    }

    private void loadReadIds() {
        readIds.clear();
        Set<String> set = prefs.getStringSet("read_ids", new HashSet<>());
        for (String s : set) {
            try { readIds.add(Long.parseLong(s)); } catch (Exception ignored) {}
        }
    }

    private void markAsRead(long bulletinId) {
        readIds.add(bulletinId);
        Set<String> set = new HashSet<>();
        for (Long id : readIds) set.add(String.valueOf(id));
        prefs.edit().putStringSet("read_ids", set).apply();
        adapter.notifyDataSetChanged();
    }

    private void showDetailDialog(Map<String, Object> item, int position) {
        long id = 0;
        Object idObj = item.get("id");
        if (idObj instanceof Number) {
            id = ((Number) idObj).longValue();
        }

        String title = String.valueOf(item.getOrDefault("title", "无标题"));
        String content = String.valueOf(item.getOrDefault("content", "暂无内容"));
        String time = String.valueOf(item.getOrDefault("createTime", ""));
        if (time.length() > 16) time = time.substring(0, 16);

        // 标记已读
        if (!readIds.contains(id)) {
            markAsRead(id);
        }

        new AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(content + "

发布时间：" + time)
            .setPositiveButton("确定", null)
            .show();
    }

    private void loadData() {
        showLoading();
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);

                List<Map<String, Object>> list = api.getBulletins(1, 20);
                runOnUiThread(() -> {
                    dataList.clear();
                    if (list != null && !list.isEmpty()) {
                        dataList.addAll(list);
                        adapter.notifyDataSetChanged();
                        showContent();
                    } else {
                        tvEmpty.setText(R.string.empty_bulletin);
                        showEmpty();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    tvEmpty.setText(R.string.load_failed);
                    showEmpty();
                    Toast.makeText(BulletinActivity.this, "加载失败: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private void showLoading() { progressBar.setVisibility(View.VISIBLE); listView.setVisibility(View.GONE); }
    private void showContent() { progressBar.setVisibility(View.GONE); listView.setVisibility(View.VISIBLE); }
    private void showEmpty() { progressBar.setVisibility(View.GONE); listView.setVisibility(View.VISIBLE); }
}
