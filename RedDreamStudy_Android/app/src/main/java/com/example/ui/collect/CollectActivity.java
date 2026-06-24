package com.example.ui.collect;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.R;
import com.example.api.ApiClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CollectActivity extends AppCompatActivity {
    private ProgressBar progressBar;
    private ListView listView;
    private TextView tvEmpty;
    private List<Map<String, Object>> dataList = new ArrayList<>();
    private CollectAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_collect);
        progressBar = findViewById(R.id.progressBar);
        listView = findViewById(R.id.list_view);
        tvEmpty = findViewById(R.id.tvEmpty);
        adapter = new CollectAdapter(this, dataList);
        listView.setAdapter(adapter);
        listView.setEmptyView(tvEmpty);

        listView.setOnItemClickListener((p, v, i, id) -> {
            Map<String, Object> item = dataList.get(i);
            Object siteId = item.get("siteId");
            if (siteId != null) {
                long sid = siteId instanceof Number ? ((Number) siteId).longValue() : 0L;
                startActivity(new Intent(this, com.example.ui.site.SiteDetailActivity.class)
                    .putExtra("siteId", sid));
            }
        });

        loadData();
    }

    private void loadData() {
        showLoading();
        new Thread(() -> {
            try {
                List<Map<String, Object>> data = ApiClient.getInstance().getMyCollects(1, 20);
                runOnUiThread(() -> {
                    dataList.clear();
                    if (data != null && !data.isEmpty()) {
                        dataList.addAll(data);
                        adapter.notifyDataSetChanged();
                        showContent();
                    } else {
                        tvEmpty.setText(R.string.empty_collect);
                        showEmpty();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    tvEmpty.setText(R.string.load_failed);
                    showEmpty();
                });
            }
        }).start();
    }

    private void showLoading() { progressBar.setVisibility(View.VISIBLE); listView.setVisibility(View.GONE); }
    private void showContent() { progressBar.setVisibility(View.GONE); listView.setVisibility(View.VISIBLE); }
    private void showEmpty() { progressBar.setVisibility(View.GONE); listView.setVisibility(View.VISIBLE); }
}
