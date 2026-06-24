package com.example.ui;


import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.MainActivity;
import com.example.api.ApiClient;
import com.example.model.ApiResponse;
import com.example.utils.TokenManager;
import com.example.R;

import java.util.Map;

public class LoginActivity extends AppCompatActivity {
    private EditText etUsername, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);

        TokenManager.init(this);
        if (TokenManager.get().isLoggedIn()) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        findViewById(R.id.btnLogin).setOnClickListener(v -> login());
        // Android 端支持手机号验证码注册（文档要求）
        findViewById(R.id.btnRegister).setOnClickListener(v ->
            startActivity(new Intent(this, RegisterActivity.class)));
    }

    private void login() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "请输入用户名和密码", Toast.LENGTH_SHORT).show();
            return;
        }
        new Thread(() -> {
            try {
                ApiResponse<Map<String, Object>> resp = ApiClient.getInstance().login(username, password);
                if (resp.isSuccess() && resp.getData() != null) {
                    Map<String, Object> data = resp.getData();
                    String token = (String) data.get("token");
                    Number userId = (Number) data.get("id");
                    String identity = (String) data.get("identityType");

                    TokenManager.get().saveToken(token);
                    if (userId != null) TokenManager.get().saveUserId(userId.longValue());
                    if (identity != null) TokenManager.get().saveIdentity(identity);

                    ApiClient.getInstance().setToken(token);

                    runOnUiThread(() -> {
                        Toast.makeText(LoginActivity.this, "登录成功", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(LoginActivity.this, MainActivity.class));
                        finish();
                    });
                } else {
                    runOnUiThread(() -> Toast.makeText(LoginActivity.this, resp.getMessage(), Toast.LENGTH_SHORT).show());
                }
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(LoginActivity.this, "网络错误", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
}
