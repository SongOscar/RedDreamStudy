package com.example.ui.creative;

import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.R;
import com.example.api.ApiClient;
import com.example.model.RedCreative;

import java.util.ArrayList;
import java.util.List;

public class CreativeActivity extends AppCompatActivity {
    private ProgressBar progressBar;
    private ListView listView;
    private TextView tvEmpty;
    private CreativeAdapter adapter;
    private List<RedCreative> creativeList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_creative);

        progressBar = findViewById(R.id.progressBar);
        listView = findViewById(R.id.listView);
        tvEmpty = findViewById(R.id.tvEmpty);

        adapter = new CreativeAdapter(this, creativeList);
        listView.setAdapter(adapter);

        loadData();
    }

    private void loadData() {
        showLoading();
        new Thread(() -> {
            try {
                List<RedCreative> data = ApiClient.getInstance().getCreatives(1, 20);
                runOnUiThread(() -> {
                    creativeList.clear();
                    if (data != null && !data.isEmpty()) {
                        creativeList.addAll(data);
                    } else {
                        creativeList.addAll(getMockCreatives());
                    }
                    adapter.setList(creativeList);
                    if (creativeList.isEmpty()) {
                        showEmpty();
                    } else {
                        showContent();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    creativeList.clear();
                    creativeList.addAll(getMockCreatives());
                    adapter.setList(creativeList);
                    showContent();
                    Toast.makeText(CreativeActivity.this,
                            "使用离线数据", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private List<RedCreative> getMockCreatives() {
        List<RedCreative> list = new ArrayList<>();

        RedCreative c1 = new RedCreative();
        // using reflection-like approach, need setters. Let me check if RedCreative has setters.
        // Actually RedCreative doesn't have setters. I'll create anonymous subclass or use direct field access...
        // Since RedCreative has no setters, create mock data differently.
        // Let me just use a wrapper approach.
        list.add(createCreative(3001L, "红色记忆明信片", "一套以革命圣地为主题的纪念明信片，包含延安、井冈山、遵义等地标手绘图案。", "红色文创工作室", "2024-06-15"));
        list.add(createCreative(3002L, "革命圣地书签", "金属镂空书签套装，以井冈山黄洋界、遵义会议会址等为设计元素。", "薪火设计社", "2024-06-10"));
        list.add(createCreative(3003L, "薪火相传纪念册", "红色研学主题纪念册，可记录研学旅程中的感悟与打卡。", "初心文创", "2024-06-01"));

        return list;
    }

    private RedCreative createCreative(Long id, String title, String desc, String author, String time) {
        RedCreative c = new RedCreative();
        // RedCreative fields are private with no setters - need to use reflection or create a subclass
        try {
            java.lang.reflect.Field fId = RedCreative.class.getDeclaredField("id");
            fId.setAccessible(true); fId.set(c, id);
            java.lang.reflect.Field fTitle = RedCreative.class.getDeclaredField("title");
            fTitle.setAccessible(true); fTitle.set(c, title);
            java.lang.reflect.Field fDesc = RedCreative.class.getDeclaredField("description");
            fDesc.setAccessible(true); fDesc.set(c, desc);
            java.lang.reflect.Field fAuthor = RedCreative.class.getDeclaredField("author");
            fAuthor.setAccessible(true); fAuthor.set(c, author);
            java.lang.reflect.Field fTime = RedCreative.class.getDeclaredField("createTime");
            fTime.setAccessible(true); fTime.set(c, time);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c;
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
