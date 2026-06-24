package com.example.ui.diary;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.R;
import com.example.api.ApiClient;
import com.example.model.RedDiary;

import java.util.ArrayList;
import java.util.List;

public class DiaryListActivity extends AppCompatActivity {
    private ProgressBar progressBar;
    private ListView listView;
    private TextView tvEmpty;
    private DiaryAdapter adapter;
    private List<RedDiary> diaryList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diary_list);

        progressBar = findViewById(R.id.progressBar);
        listView = findViewById(R.id.listView);
        tvEmpty = findViewById(R.id.tvEmpty);

        findViewById(R.id.btnWrite).setOnClickListener(v -> {
            Intent intent = new Intent(this, DiaryWriteActivity.class);
            startActivityForResult(intent, 100);
        });

        adapter = new DiaryAdapter(this, diaryList);
        listView.setAdapter(adapter);

        loadData();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == RESULT_OK) {
            loadData();
        }
    }

    private void loadData() {
        showLoading();
        new Thread(() -> {
            try {
                List<RedDiary> data = ApiClient.getInstance().getDiaries(1, 20);
                runOnUiThread(() -> {
                    diaryList.clear();
                    if (data != null && !data.isEmpty()) {
                        diaryList.addAll(data);
                    } else {
                        diaryList.addAll(getMockDiaries());
                    }
                    adapter.notifyDataSetChanged();
                    if (diaryList.isEmpty()) {
                        showEmpty();
                    } else {
                        showContent();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    diaryList.clear();
                    diaryList.addAll(getMockDiaries());
                    adapter.notifyDataSetChanged();
                    showContent();
                    Toast.makeText(DiaryListActivity.this,
                            "使用离线数据", Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private List<RedDiary> getMockDiaries() {
        List<RedDiary> list = new ArrayList<>();

        RedDiary d1 = new RedDiary();
        try {
            java.lang.reflect.Field fId = RedDiary.class.getDeclaredField("id");
            fId.setAccessible(true); fId.set(d1, 4001L);
            java.lang.reflect.Field fNick = RedDiary.class.getDeclaredField("nickname");
            fNick.setAccessible(true); fNick.set(d1, "红色研学人");
            java.lang.reflect.Field fContent = RedDiary.class.getDeclaredField("content");
            fContent.setAccessible(true); fContent.set(d1, "今天参观了延安革命纪念馆，深受震撼。革命先辈们在如此艰苦的条件下坚持奋斗，这种精神值得我们永远铭记和学习。");
            java.lang.reflect.Field fLike = RedDiary.class.getDeclaredField("likeCount");
            fLike.setAccessible(true); fLike.set(d1, 128);
            java.lang.reflect.Field fTime = RedDiary.class.getDeclaredField("createTime");
            fTime.setAccessible(true); fTime.set(d1, "2024-06-20 14:30:00");
        } catch (Exception e) { e.printStackTrace(); }
        list.add(d1);

        RedDiary d2 = new RedDiary();
        try {
            java.lang.reflect.Field fId = RedDiary.class.getDeclaredField("id");
            fId.setAccessible(true); fId.set(d2, 4002L);
            java.lang.reflect.Field fNick = RedDiary.class.getDeclaredField("nickname");
            fNick.setAccessible(true); fNick.set(d2, "初心不忘");
            java.lang.reflect.Field fContent = RedDiary.class.getDeclaredField("content");
            fContent.setAccessible(true); fContent.set(d2, "井冈山之行让我深刻理解了'星星之火，可以燎原'的真谛。每一个革命故事背后都是信仰的力量。");
            java.lang.reflect.Field fLike = RedDiary.class.getDeclaredField("likeCount");
            fLike.setAccessible(true); fLike.set(d2, 96);
            java.lang.reflect.Field fTime = RedDiary.class.getDeclaredField("createTime");
            fTime.setAccessible(true); fTime.set(d2, "2024-06-18 09:15:00");
        } catch (Exception e) { e.printStackTrace(); }
        list.add(d2);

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
