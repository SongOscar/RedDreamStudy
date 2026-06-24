package com.example.ui.diary;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.R;
import com.example.api.ApiClient;
import com.example.model.ApiResponse;

public class DiaryWriteActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diary_write);
        setTitle("发布感悟");

        EditText etContent = findViewById(R.id.et_content);
        Button btnSubmit = findViewById(R.id.btn_submit);

        btnSubmit.setOnClickListener(v -> {
            String content = etContent.getText().toString().trim();
            if (content.isEmpty()) {
                Toast.makeText(this, "请输入感悟内容", Toast.LENGTH_SHORT).show();
                return;
            }
            new Thread(() -> {
                try {
                    ApiResponse<?> resp = ApiClient.getInstance().createDiary(content, null);
                    runOnUiThread(() -> {
                        if (resp.isSuccess()) {
                            Toast.makeText(this, "发布成功", Toast.LENGTH_SHORT).show();
                            finish();
                        } else {
                            Toast.makeText(this, "发布失败: " + resp.getMessage(), Toast.LENGTH_SHORT).show();
                        }
                    });
                } catch (Exception e) {
                    runOnUiThread(() -> Toast.makeText(this, "网络错误: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                }
            }).start();
        });
    }
}
