package com.example.ui.home;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager2.widget.ViewPager2;

import com.example.OrderActivity;
import com.example.R;
import com.example.adapter.BannerAdapter;
import com.example.adapter.SiteAdapter;
import com.example.api.ApiClient;
import com.example.model.RedSite;
import com.example.ui.cert.CertificateActivity;
import com.example.ui.collect.CollectActivity;
import com.example.ui.creative.CreativeActivity;
import com.example.ui.diary.DiaryListActivity;
import com.example.ui.quiz.QuizActivity;
import com.example.ui.route.RouteListActivity;
import com.example.ui.site.SiteDetailActivity;
import com.example.ui.site.SiteListActivity;
import com.example.utils.TokenManager;

import java.util.List;
import java.util.Map;

public class HomeFragment extends Fragment {
    private RecyclerView recyclerView;
    private SwipeRefreshLayout swipeRefresh;
    private NestedScrollView nestedScrollView;
    private SiteAdapter siteAdapter;
    private ViewPager2 viewPager;
    private BannerAdapter bannerAdapter;
    private LinearLayout dotsLayout;
    private ProgressBar progressBar;
    private TextView tvEmpty;
    private TextView tvError;
    private Handler autoScrollHandler;
    private int currentBannerPage = 0;

    private final Runnable autoScrollRunnable = new Runnable() {
        @Override
        public void run() {
            if (bannerAdapter != null && bannerAdapter.getRealCount() > 1) {
                currentBannerPage = (currentBannerPage + 1) % bannerAdapter.getRealCount();
                viewPager.setCurrentItem(currentBannerPage, true);
                autoScrollHandler.postDelayed(this, 3000);
            }
        }
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        autoScrollHandler = new Handler(Looper.getMainLooper());

        progressBar = view.findViewById(R.id.progressBar);
        tvEmpty = view.findViewById(R.id.tvEmpty);
        tvError = view.findViewById(R.id.tvError);
        viewPager = view.findViewById(R.id.viewPagerBanner);
        dotsLayout = view.findViewById(R.id.indicatorContainer);

        bannerAdapter = new BannerAdapter();
        bannerAdapter.setOnItemClickListener(banner -> {
            String linkUrl = (String) banner.get("linkUrl");
            if (linkUrl != null && !linkUrl.isEmpty()) {
                Toast.makeText(getContext(), "链接: " + linkUrl, Toast.LENGTH_SHORT).show();
            }
        });
        viewPager.setAdapter(bannerAdapter);
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                int realPos = position % Math.max(bannerAdapter.getRealCount(), 1);
                currentBannerPage = realPos;
                updateDots(realPos);
            }
        });

        recyclerView = view.findViewById(R.id.recyclerView);
        swipeRefresh = view.findViewById(R.id.swipeRefresh);
        nestedScrollView = view.findViewById(R.id.nestedScrollView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        siteAdapter = new SiteAdapter();
        siteAdapter.setOnItemClickListener(site -> {
            Intent intent = new Intent(getActivity(), SiteDetailActivity.class);
            intent.putExtra("siteId", site.getId() != null ? site.getId().longValue() : 0L);
            startActivity(intent);
        });
        recyclerView.setAdapter(siteAdapter);

        swipeRefresh.setOnRefreshListener(this::loadData);

        view.findViewById(R.id.fabCheckin).setOnClickListener(v ->
            Toast.makeText(getContext(), "请先到场馆打卡点完成定位打卡", Toast.LENGTH_SHORT).show());

        // 九宫格快捷功能入口
        setupShortcutGrid(view);

        loadData();
    }

    private void setupShortcutGrid(View view) {
        // 1. 红色场馆
        view.findViewById(R.id.grid_red_site).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), SiteListActivity.class)));

        // 2. 精彩路线
        view.findViewById(R.id.grid_route).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), RouteListActivity.class)));

        // 3. 红色文创
        view.findViewById(R.id.grid_creative).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), CreativeActivity.class)));

        // 4. 研学感悟
        view.findViewById(R.id.grid_diary).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), DiaryListActivity.class)));

        // 5. 研学答题
        view.findViewById(R.id.grid_quiz).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), QuizActivity.class)));

        // 6. 立即预约
        view.findViewById(R.id.grid_order).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), OrderActivity.class)));

        // 7. 我的证书
        view.findViewById(R.id.grid_certificate).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), CertificateActivity.class)));

        // 8. 我的收藏
        view.findViewById(R.id.grid_collect).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), CollectActivity.class)));

        // 9. 更多
        view.findViewById(R.id.grid_more).setOnClickListener(v ->
            Toast.makeText(getContext(), "更多功能开发中", Toast.LENGTH_SHORT).show());
    }

    private void showLoading() {
        progressBar.setVisibility(View.VISIBLE);
        tvEmpty.setVisibility(View.GONE);
        tvError.setVisibility(View.GONE);
    }

    private void showContent() {
        progressBar.setVisibility(View.GONE);
        tvEmpty.setVisibility(View.GONE);
        tvError.setVisibility(View.GONE);
        recyclerView.setVisibility(View.VISIBLE);
        swipeRefresh.setVisibility(View.VISIBLE);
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

    private void updateDots(int selectedPos) {
        dotsLayout.removeAllViews();
        int count = bannerAdapter.getRealCount();
        if (count <= 1) return;
        float density = getResources().getDisplayMetrics().density;
        for (int i = 0; i < count; i++) {
            View dot = new View(getContext());
            int dotSize = (int) (8 * density);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(dotSize, dotSize);
            params.setMargins(4, 0, 4, 0);
            params.gravity = Gravity.CENTER_VERTICAL;
            dot.setLayoutParams(params);
            dot.setBackgroundColor(i == selectedPos ? Color.WHITE : Color.parseColor("#80FFFFFF"));
            dotsLayout.addView(dot);
        }
    }

    private void startAutoScroll() {
        autoScrollHandler.removeCallbacks(autoScrollRunnable);
        if (bannerAdapter.getRealCount() > 1) {
            autoScrollHandler.postDelayed(autoScrollRunnable, 3000);
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        if (autoScrollHandler != null) {
            autoScrollHandler.removeCallbacks(autoScrollRunnable);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        startAutoScroll();
    }

    private void loadData() {
        showLoading();
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);

                List<RedSite> sites = api.getHotSites(10);
                List<Map<String, Object>> banners = api.getBanners();
                if (getActivity() == null) return;
                getActivity().runOnUiThread(() -> {
                    swipeRefresh.setRefreshing(false);
                    siteAdapter.setSites(sites);

                    if (banners != null && !banners.isEmpty()) {
                        bannerAdapter.setBanners(banners);
                        viewPager.setCurrentItem(0, false);
                        updateDots(0);
                        viewPager.setVisibility(View.VISIBLE);
                        dotsLayout.setVisibility(View.VISIBLE);
                        startAutoScroll();
                    } else {
                        viewPager.setVisibility(View.GONE);
                        dotsLayout.setVisibility(View.GONE);
                    }

                    if (sites != null && !sites.isEmpty()) {
                        showContent();
                    } else {
                        showEmpty();
                    }
                });
            } catch (Exception e) {
                if (getActivity() == null) return;
                getActivity().runOnUiThread(() -> {
                    swipeRefresh.setRefreshing(false);
                    showError();
                });
            }
        }).start();
    }
}
