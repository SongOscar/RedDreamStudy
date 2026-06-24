package com.example.ui.diary;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.R;
import com.example.api.ApiClient;
import com.example.model.ApiResponse;
import com.example.utils.TokenManager;

public class DiaryWriteActivity extends AppCompatActivity {
    private EditText etContent;
    private Button btnPublish;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_diary_write);

        etContent = findViewById(R.id.etContent);
        btnPublish = findViewById(R.id.btnPublish);

        btnPublish.setOnClickListener(v -> publishDiary());
    }

    private void publishDiary() {
        String content = etContent.getText().toString().trim();
        if (content.isEmpty()) {
            Toast.makeText(this, "请输入感悟内容", Toast.LENGTH_SHORT).show();
            return;
        }

        btnPublish.setEnabled(false);
        btnPublish.setText("发布中...");
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);

                ApiResponse<?> r = api.createDiary(content, null);
                runOnUiThread(() -> {
                    btnPublish.setEnabled(true);
                    btnPublish.setText("发布");
                    if (r.isSuccess()) {
                        Toast.makeText(DiaryWriteActivity.this, "发布成功！", Toast.LENGTH_SHORT).show();
                        setResult(RESULT_OK);
                        finish();
                    } else {
                        Toast.makeText(DiaryWriteActivity.this,
                                r.getMessage() != null ? r.getMessage() : "发布失败", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    btnPublish.setEnabled(true);
                    btnPublish.setText("发布");
                    Toast.makeText(DiaryWriteActivity.this,
                            "网络错误: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }
}
