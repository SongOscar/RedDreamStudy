package com.example.ui.route;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.R;
import com.example.api.ApiClient;
import com.example.model.RedStudyRoute;

import java.util.ArrayList;
import java.util.List;

public class RouteListActivity extends AppCompatActivity {
    private ProgressBar progressBar;
    private ListView listView;
    private TextView tvEmpty;
    private List<RedStudyRoute> routeList = new ArrayList<>();
    private RouteAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_list);
        progressBar = findViewById(R.id.progressBar);
        listView = findViewById(R.id.list_view);
        tvEmpty = findViewById(R.id.tvEmpty);
        adapter = new RouteAdapter(this, routeList);
        listView.setAdapter(adapter);
        listView.setEmptyView(tvEmpty);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            RedStudyRoute route = routeList.get(position);
            Intent intent = new Intent(this, RouteDetailActivity.class);
            intent.putExtra("routeId", route.getId());
            startActivity(intent);
        });

        loadRoutes();
    }

    private void loadRoutes() {
        showLoading();
        new Thread(() -> {
            try {
                List<RedStudyRoute> data = ApiClient.getInstance().getRoutes();
                runOnUiThread(() -> {
                    routeList.clear();
                    if (data != null && !data.isEmpty()) {
                        routeList.addAll(data);
                        adapter.notifyDataSetChanged();
                        showContent();
                    } else {
                        tvEmpty.setText(R.string.empty_route);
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
