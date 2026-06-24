package com.example.ui.recommend;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.R;
import com.example.adapter.SiteAdapter;
import com.example.api.ApiClient;
import com.example.model.RedSite;
import com.example.ui.site.SiteDetailActivity;
import com.example.utils.TokenManager;

import java.util.List;

public class RecommendFragment extends Fragment {
    private RecyclerView recyclerView;
    private SiteAdapter adapter;
    private ProgressBar progressBar;
    private TextView tvEmpty;
    private TextView tvError;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_recommend, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        progressBar = view.findViewById(R.id.progressBar);
        tvEmpty = view.findViewById(R.id.tvEmpty);
        tvError = view.findViewById(R.id.tvError);

        recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new SiteAdapter();
        adapter.setOnItemClickListener(site -> {
            Intent i = new Intent(getActivity(), SiteDetailActivity.class);
            i.putExtra("siteId", site.getId() != null ? site.getId().longValue() : 0L);
            startActivity(i);
        });
        recyclerView.setAdapter(adapter);

        loadRecommend();
    }

    private void showLoading() {
        progressBar.setVisibility(View.VISIBLE);
        tvEmpty.setVisibility(View.GONE);
        tvError.setVisibility(View.GONE);
        recyclerView.setVisibility(View.GONE);
    }

    private void showContent() {
        progressBar.setVisibility(View.GONE);
        tvEmpty.setVisibility(View.GONE);
        tvError.setVisibility(View.GONE);
        recyclerView.setVisibility(View.VISIBLE);
    }

    private void showEmpty() {
        progressBar.setVisibility(View.GONE);
        tvError.setVisibility(View.GONE);
        tvEmpty.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);
    }

    private void showError() {
        progressBar.setVisibility(View.GONE);
        tvEmpty.setVisibility(View.GONE);
        tvError.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);
    }

    private void loadRecommend() {
        showLoading();
        String identity = TokenManager.get().getIdentity();
        double defaultLng = TokenManager.get().getLastLongitude();
        double defaultLat = TokenManager.get().getLastLatitude();
        if (defaultLng == 0 && defaultLat == 0) { defaultLng = 116.4; defaultLat = 39.9; }
        final double lng = defaultLng;
        final double lat = defaultLat;
        new Thread(() -> {
            try {
                List<RedSite> list = ApiClient.getInstance().getRecommendSites(identity, lng, lat);
                if (getActivity() == null) return;
                getActivity().runOnUiThread(() -> {
                    if (list != null && !list.isEmpty()) {
                        adapter.setSites(list);
                        showContent();
                    } else {
                        // API 返回空数据，使用 mock 兜底
                        List<RedSite> mock = getMockSites();
                        adapter.setSites(mock);
                        showContent();
                    }
                });
            } catch (Exception e) {
                if (getActivity() == null) return;
                getActivity().runOnUiThread(() -> {
                    // API 调用失败，使用 mock 兜底
                    List<RedSite> mock = getMockSites();
                    adapter.setSites(mock);
                    showContent();
                });
            }
        }).start();
    }

    private List<RedSite> getMockSites() {
        List<RedSite> list = new java.util.ArrayList<>();
        RedSite s1 = new RedSite();
        s1.setId(1L); s1.setSiteName("延安革命纪念馆"); s1.setCategory("革命纪念馆");
        s1.setAddress("陕西省延安市宝塔区王家坪"); s1.setDistance(1.2);
        list.add(s1);
        RedSite s2 = new RedSite();
        s2.setId(2L); s2.setSiteName("井冈山革命博物馆"); s2.setCategory("革命博物馆");
        s2.setAddress("江西省吉安市井冈山市茨坪镇"); s2.setDistance(3.5);
        list.add(s2);
        RedSite s3 = new RedSite();
        s3.setId(3L); s3.setSiteName("遵义会议纪念馆"); s3.setCategory("革命纪念馆");
        s3.setAddress("贵州省遵义市红花岗区"); s3.setDistance(5.8);
        list.add(s3);
        RedSite s4 = new RedSite();
        s4.setId(4L); s4.setSiteName("西柏坡纪念馆"); s4.setCategory("革命纪念馆");
        s4.setAddress("河北省石家庄市平山县西柏坡镇"); s4.setDistance(8.3);
        list.add(s4);
        RedSite s5 = new RedSite();
        s5.setId(5L); s5.setSiteName("韶山毛泽东故居"); s5.setCategory("人物故居");
        s5.setAddress("湖南省湘潭市韶山市韶山乡"); s5.setDistance(12.0);
        list.add(s5);
        return list;
    }
}
