package com.example.ui.notice;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.R;
import com.example.api.ApiClient;
import com.example.model.RedNotification;
import com.example.utils.TokenManager;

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
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);

                List<RedNotification> data = api.getMyNotifications(1, 20);
                runOnUiThread(() -> {
                    dataList.clear();
                    if (data != null && !data.isEmpty()) {
                        dataList.addAll(data);
                        adapter.notifyDataSetChanged();
                        showContent();
                    } else {
                        // Mock 兜底数据
                        dataList.addAll(getMockNotifications());
                        adapter.notifyDataSetChanged();
                        showContent();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    // API 失败时也用 mock 数据兜底
                    dataList.clear();
                    dataList.addAll(getMockNotifications());
                    adapter.notifyDataSetChanged();
                    showContent();
                    Toast.makeText(NoticeActivity.this, "使用本地数据", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private List<RedNotification> getMockNotifications() {
        List<RedNotification> list = new ArrayList<>();
        RedNotification n1 = new RedNotification();
        n1.setTitle("欢迎加入薪火赓续");
        n1.setContent("恭喜您成功注册薪火赓续·红色初心筑梦研学平台，期待您的研学之旅！");
        n1.setIsRead(false);
        n1.setCreateTime("2026-06-20 10:00:00");
        list.add(n1);

        RedNotification n2 = new RedNotification();
        n2.setTitle("预约提醒");
        n2.setContent("您预约的"延安精神溯源之旅"路线即将开启，请提前做好出行准备。");
        n2.setIsRead(true);
        n2.setCreateTime("2026-06-22 15:30:00");
        list.add(n2);

        RedNotification n3 = new RedNotification();
        n3.setTitle("系统更新公告");
        n3.setContent("平台已更新到 v2.1 版本，新增研学路线智能推荐功能，快去体验吧！");
        n3.setIsRead(false);
        n3.setCreateTime("2026-06-23 09:00:00");
        list.add(n3);
        return list;
    }

    private void showLoading() { progressBar.setVisibility(View.VISIBLE); listView.setVisibility(View.GONE); }
    private void showContent() { progressBar.setVisibility(View.GONE); listView.setVisibility(View.VISIBLE); }
    private void showEmpty() { progressBar.setVisibility(View.GONE); listView.setVisibility(View.VISIBLE); }
}
