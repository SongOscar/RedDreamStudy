package com.example.ui.notice;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.R;
import com.example.api.ApiClient;
import com.example.model.RedNotification;

import java.util.ArrayList;
import java.util.List;

public class NoticeActivity extends AppCompatActivity {
    private ProgressBar progressBar;
    private ListView listView;
    private TextView tvEmpty;
    private List<RedNotification> dataList = new ArrayList<>();
    private NoticeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notice);
        progressBar = findViewById(R.id.progressBar);
        listView = findViewById(R.id.list_view);
        tvEmpty = findViewById(R.id.tvEmpty);
        adapter = new NoticeAdapter(this, dataList);
        listView.setAdapter(adapter);
        listView.setEmptyView(tvEmpty);
        loadData();
    }

    private void loadData() {
        showLoading();
        new Thread(() -> {
            try {
                List<RedNotification> data = ApiClient.getInstance().getMyNotifications(1, 20);
                runOnUiThread(() -> {
                    dataList.clear();
                    if (data != null && !data.isEmpty()) {
                        dataList.addAll(data);
                        adapter.notifyDataSetChanged();
                        showContent();
                    } else {
                        tvEmpty.setText(R.string.empty_notice);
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
