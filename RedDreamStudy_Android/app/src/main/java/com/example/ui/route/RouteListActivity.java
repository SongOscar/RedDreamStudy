package com.example.ui.route;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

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
    private RouteAdapter adapter;
    private List<RedStudyRoute> routeList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_list);

        progressBar = findViewById(R.id.progressBar);
        listView = findViewById(R.id.listView);
        tvEmpty = findViewById(R.id.tvEmpty);

        adapter = new RouteAdapter(this, routeList);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Intent intent = new Intent(this, RouteDetailActivity.class);
            intent.putExtra("routeId", routeList.get(position).getId());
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
                    } else {
                        routeList.addAll(getMockRoutes());
                    }
                    adapter.notifyDataSetChanged();
                    if (routeList.isEmpty()) {
                        showEmpty();
                    } else {
                        showContent();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    routeList.clear();
                    routeList.addAll(getMockRoutes());
                    adapter.notifyDataSetChanged();
                    showContent();
                    Toast.makeText(RouteListActivity.this,
                            "使用离线数据", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private List<RedStudyRoute> getMockRoutes() {
        List<RedStudyRoute> list = new ArrayList<>();

        RedStudyRoute r1 = new RedStudyRoute();
        r1.setId(2001L); r1.setRouteName("延安精神溯源之旅");
        r1.setDescription("从宝塔山到杨家岭，重走革命圣地，感悟延安精神的伟大力量。");
        r1.setDuration("3天2晚"); r1.setSiteCount(6); r1.setDifficulty("中等");
        r1.setSiteArrangement("宝塔山→延安革命纪念馆→杨家岭革命旧址→枣园革命旧址→南泥湾→梁家河");
        list.add(r1);

        RedStudyRoute r2 = new RedStudyRoute();
        r2.setId(2002L); r2.setRouteName("井冈山星火传承之旅");
        r2.setDescription("走进中国革命的摇篮，追溯星星之火如何燎原的峥嵘岁月。");
        r2.setDuration("4天3晚"); r2.setSiteCount(8); r2.setDifficulty("中等");
        r2.setSiteArrangement("井冈山革命博物馆→茨坪革命旧址群→黄洋界→龙江书院→茅坪八角楼→大井毛泽东旧居→小井红军医院→井冈山烈士陵园");
        list.add(r2);

        RedStudyRoute r3 = new RedStudyRoute();
        r3.setId(2003L); r3.setRouteName("遵义转折之路");
        r3.setDescription("探访伟大转折发生地，感受中国共产党在危急关头的英明抉择。");
        r3.setDuration("2天1晚"); r3.setSiteCount(5); r3.setDifficulty("轻松");
        r3.setSiteArrangement("遵义会议会址→红军山烈士陵园→娄山关→苟坝会议会址→四渡赤水纪念馆");
        list.add(r3);

        return list;
    }

    private void showLoading() {
        progressBar.setVisibility(View.VISIBLE);
        listView.setVisibility(View.GONE);
        tvEmpty.setVisibility(View.GONE);
    }

    private void showContent() {
        progressBar.setVisibility(View.GONE);
        listView.setVisibility(View.VISIBLE);
        tvEmpty.setVisibility(View.GONE);
    }

    private void showEmpty() {
        progressBar.setVisibility(View.GONE);
        listView.setVisibility(View.GONE);
        tvEmpty.setVisibility(View.VISIBLE);
    }
}
