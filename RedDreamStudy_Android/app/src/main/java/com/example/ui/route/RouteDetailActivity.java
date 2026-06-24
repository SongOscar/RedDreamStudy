package com.example.ui.route;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.R;
import com.example.api.ApiClient;
import com.example.model.RedStudyRoute;

public class RouteDetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_detail);
        setTitle("路线详情");

        long routeId = getIntent().getLongExtra("routeId", 0);
        TextView tvName = findViewById(R.id.tv_name);
        TextView tvMeta = findViewById(R.id.tv_meta);
        TextView tvDesc = findViewById(R.id.tv_desc);
        TextView tvArrangement = findViewById(R.id.tv_arrangement);

        new Thread(() -> {
            try {
                RedStudyRoute r = ApiClient.getInstance().getRouteDetail(routeId);
                runOnUiThread(() -> {
                    if (r != null) {
                        tvName.setText(r.getRouteName());
                        tvMeta.setText((r.getDuration() != null ? r.getDuration() : "") + " | " +
                            (r.getSiteCount() != null ? r.getSiteCount() + "个场馆" : "") + " | " +
                            (r.getDifficulty() != null ? "难度:" + r.getDifficulty() : ""));
                        tvDesc.setText(r.getDescription());
                        tvArrangement.setText(r.getSiteArrangement() != null ? r.getSiteArrangement() : "暂无详细安排");
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "加载失败", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
}
