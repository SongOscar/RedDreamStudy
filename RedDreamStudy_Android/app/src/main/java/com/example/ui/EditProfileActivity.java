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
    private EditText etProfession;
    private EditText etOrganization;
    private EditText etAddress;
    private EditText etWechatId;
    private EditText etQqNumber;
    private EditText etEmail;
    private Button btnSave;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        etNickname = findViewById(R.id.etNickname);
        etPhone = findViewById(R.id.etPhone);
        etProfession = findViewById(R.id.etProfession);
        etOrganization = findViewById(R.id.etOrganization);
        etAddress = findViewById(R.id.etAddress);
        etWechatId = findViewById(R.id.etWechatId);
        etQqNumber = findViewById(R.id.etQqNumber);
        etEmail = findViewById(R.id.etEmail);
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
                        etProfession.setText(user.getProfession() != null ? user.getProfession() : "");
                        etOrganization.setText(user.getOrganization() != null ? user.getOrganization() : "");
                        etAddress.setText(user.getAddress() != null ? user.getAddress() : "");
                        etWechatId.setText(user.getWechatId() != null ? user.getWechatId() : "");
                        etQqNumber.setText(user.getQqNumber() != null ? user.getQqNumber() : "");
                        etEmail.setText(user.getEmail() != null ? user.getEmail() : "");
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
        String profession = etProfession.getText().toString().trim();
        String organization = etOrganization.getText().toString().trim();
        String address = etAddress.getText().toString().trim();
        String wechatId = etWechatId.getText().toString().trim();
        String qqNumber = etQqNumber.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (nickname.isEmpty()) {
            Toast.makeText(this, "请输入昵称", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);
                api.updateMyInfoFull(nickname, phone, profession, organization, address, wechatId, qqNumber, email);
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
