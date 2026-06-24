package com.example.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.R;
import com.example.api.ApiClient;
import com.example.model.User;
import com.example.utils.TokenManager;

public class EditProfileActivity extends AppCompatActivity {
    private EditText etNickname;
    private EditText etPhone;
    private Button btnSave;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        etNickname = findViewById(R.id.etNickname);
        etPhone = findViewById(R.id.etPhone);
        btnSave = findViewById(R.id.btnSave);

        loadUserInfo();

        btnSave.setOnClickListener(v -> saveProfile());
    }

    private void loadUserInfo() {
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);
                User user = api.getMyInfo();
                runOnUiThread(() -> {
                    if (user != null) {
                        etNickname.setText(user.getNickname() != null ? user.getNickname() : "");
                        etPhone.setText(user.getPhone() != null ? user.getPhone() : "");
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() ->
                    Toast.makeText(EditProfileActivity.this, "加载用户信息失败", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    private void saveProfile() {
        String nickname = etNickname.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();

        if (nickname.isEmpty()) {
            Toast.makeText(this, "请输入昵称", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);
                api.updateMyInfo(nickname, phone);
                runOnUiThread(() -> {
                    Toast.makeText(EditProfileActivity.this, "保存成功", Toast.LENGTH_SHORT).show();
                    finish();
                });
            } catch (Exception e) {
                runOnUiThread(() ->
                    Toast.makeText(EditProfileActivity.this, "保存失败: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
    }
}
