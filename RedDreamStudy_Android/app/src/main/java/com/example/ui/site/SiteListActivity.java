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
                    } else {
                        siteList.addAll(getMockSites());
                    }
                    adapter.setSites(siteList);
                    showContent();
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    siteList.clear();
                    siteList.addAll(getMockSites());
                    adapter.setSites(siteList);
                    showContent();
                    Toast.makeText(SiteListActivity.this,
                            "使用离线数据", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private List<RedSite> getMockSites() {
        List<RedSite> list = new ArrayList<>();

        RedSite s1 = new RedSite();
        s1.setId(1001L); s1.setSiteName("延安革命纪念馆"); s1.setCategory("革命纪念馆");
        s1.setAddress("陕西省延安市宝塔区"); s1.setTicketPrice(0.0); s1.setOpenTime("08:00-18:00");
        s1.setIntro("延安革命纪念馆是新中国成立后最早建立的革命纪念馆之一，展示了中国共产党在延安十三年的光辉历程。");
        s1.setLimitPeople(5000); s1.setRecommendWeight(95); s1.setViewCount(128000);
        list.add(s1);

        RedSite s2 = new RedSite();
        s2.setId(1002L); s2.setSiteName("井冈山革命博物馆"); s2.setCategory("革命博物馆");
        s2.setAddress("江西省井冈山市茨坪镇"); s2.setTicketPrice(0.0); s2.setOpenTime("08:30-17:30");
        s2.setIntro("井冈山革命博物馆是中国遗址性革命史类博物馆，全面展示了井冈山革命斗争的历史。");
        s2.setLimitPeople(4000); s2.setRecommendWeight(92); s2.setViewCount(115000);
        list.add(s2);

        RedSite s3 = new RedSite();
        s3.setId(1003L); s3.setSiteName("遵义会议会址"); s3.setCategory("会议旧址");
        s3.setAddress("贵州省遵义市红花岗区"); s3.setTicketPrice(0.0); s3.setOpenTime("08:30-17:00");
        s3.setIntro("遵义会议会址是1935年遵义会议召开的地点，这次会议是中国共产党历史上一个生死攸关的转折点。");
        s3.setLimitPeople(3000); s3.setRecommendWeight(90); s3.setViewCount(102000);
        list.add(s3);

        RedSite s4 = new RedSite();
        s4.setId(1004L); s4.setSiteName("西柏坡纪念馆"); s4.setCategory("革命纪念馆");
        s4.setAddress("河北省石家庄市平山县"); s4.setTicketPrice(0.0); s4.setOpenTime("09:00-17:00");
        s4.setIntro("西柏坡是解放战争时期中共中央所在地，被誉为'新中国从这里走来'。");
        s4.setLimitPeople(4000); s4.setRecommendWeight(88); s4.setViewCount(98000);
        list.add(s4);

        RedSite s5 = new RedSite();
        s5.setId(1005L); s5.setSiteName("中国人民抗日战争纪念馆"); s5.setCategory("专题纪念馆");
        s5.setAddress("北京市丰台区"); s5.setTicketPrice(0.0); s5.setOpenTime("09:00-16:30");
        s5.setIntro("中国人民抗日战争纪念馆是全国唯一一座全面反映中国人民抗日战争历史的大型综合性专题纪念馆。");
        s5.setLimitPeople(6000); s5.setRecommendWeight(87); s5.setViewCount(145000);
        list.add(s5);

        return list;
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
}
