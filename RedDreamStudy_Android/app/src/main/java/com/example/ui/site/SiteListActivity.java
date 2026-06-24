package com.example.ui.site;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.R;
import com.example.adapter.SiteAdapter;
import com.example.api.ApiClient;
import com.example.model.RedSite;
import com.example.utils.TokenManager;

import java.util.ArrayList;
import java.util.List;

public class SiteListActivity extends AppCompatActivity {
    private ProgressBar progressBar;
    private RecyclerView recyclerView;
    private TextView tvEmpty;
    private TextView tvError;
    private SiteAdapter adapter;
    private List<RedSite> siteList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_site_list);

        progressBar = findViewById(R.id.progressBar);
        recyclerView = findViewById(R.id.recyclerView);
        tvEmpty = findViewById(R.id.tvEmpty);
        tvError = findViewById(R.id.tvError);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SiteAdapter();
        adapter.setOnItemClickListener(site -> {
            Intent intent = new Intent(this, SiteDetailActivity.class);
            intent.putExtra("siteId", site.getId() != null ? site.getId().longValue() : 0L);
            startActivity(intent);
        });
        recyclerView.setAdapter(adapter);

        loadSites();
    }

    private void loadSites() {
        showLoading();
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);

                List<RedSite> data = api.getRecommendSites(null, 0, 0);
                runOnUiThread(() -> {
                    siteList.clear();
                    if (data != null && !data.isEmpty()) {
                        siteList.addAll(data);
                        adapter.setSites(siteList);
                        showContent();
                    } else {
                        showEmpty();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    showError();
                    Toast.makeText(SiteListActivity.this,
                            "加载失败: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private void showLoading() {
        progressBar.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);
        tvEmpty.setVisibility(View.GONE);
        tvError.setVisibility(View.GONE);
    }

    private void showContent() {
        progressBar.setVisibility(View.GONE);
        recyclerView.setVisibility(View.VISIBLE);
        tvEmpty.setVisibility(View.GONE);
        tvError.setVisibility(View.GONE);
    }

    private void showEmpty() {
        progressBar.setVisibility(View.GONE);
        recyclerView.setVisibility(View.GONE);
        tvEmpty.setVisibility(View.VISIBLE);
        tvError.setVisibility(View.GONE);
    }

    private void showError() {
        progressBar.setVisibility(View.GONE);
        recyclerView.setVisibility(View.GONE);
        tvEmpty.setVisibility(View.GONE);
        tvError.setVisibility(View.VISIBLE);
    }
}
