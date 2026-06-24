package com.example.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.ui.bulletin.BulletinActivity;
import com.example.ui.home.HistoryActivity;
import com.example.ui.notice.NoticeActivity;

public class MoreActivity extends AppCompatActivity {
    private ListView listView;
    private String[] items = {"历史记录", "消息通知", "系统公告", "意见反馈", "关于我们"};
    private Class<?>[] targets = {HistoryActivity.class, NoticeActivity.class,
        BulletinActivity.class, null, null};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        listView = new ListView(this);
        listView.setPadding(32, 32, 32, 32);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
            android.R.layout.simple_list_item_1, items);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id2) -> {
            if (targets[position] != null) {
                startActivity(new Intent(this, targets[position]));
            } else {
                Toast.makeText(this, "功能开发中", Toast.LENGTH_SHORT).show();
            }
        });

        setContentView(listView);
    }
}
