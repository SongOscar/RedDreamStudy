package com.example.ui.bulletin;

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

public class BulletinActivity extends AppCompatActivity {
    private ProgressBar progressBar;
    private ListView listView;
    private TextView tvEmpty;
    private List<Map<String, Object>> dataList = new ArrayList<>();
    private BulletinAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bulletin);
        progressBar = findViewById(R.id.progressBar);
        listView = findViewById(R.id.list_view);
        tvEmpty = findViewById(R.id.tvEmpty);
        adapter = new BulletinAdapter(this, dataList);
        listView.setAdapter(adapter);
        listView.setEmptyView(tvEmpty);
        loadData();
    }

    private void loadData() {
        showLoading();
        new Thread(() -> {
            try {
                List<Map<String, Object>> list = ApiClient.getInstance().getBulletins(1, 20);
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
                });
            }
        }).start();
    }

    private void showLoading() { progressBar.setVisibility(View.VISIBLE); listView.setVisibility(View.GONE); }
    private void showContent() { progressBar.setVisibility(View.GONE); listView.setVisibility(View.VISIBLE); }
    private void showEmpty() { progressBar.setVisibility(View.GONE); listView.setVisibility(View.VISIBLE); }
}
