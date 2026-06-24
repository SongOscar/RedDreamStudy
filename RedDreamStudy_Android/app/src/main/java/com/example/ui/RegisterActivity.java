package com.example.ui;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.api.ApiClient;
import com.example.model.ApiResponse;
import com.example.R;

import java.util.Map;

public class RegisterActivity extends AppCompatActivity {
    private EditText etUsername, etPassword, etPhone, etNickname, etCode;
    private Spinner spinnerIdentity;
    private Button btnSendCode, btnRegister;
    private int smsCountdown = 0;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etPhone = findViewById(R.id.etPhone);
        etNickname = findViewById(R.id.etNickname);
        etCode = findViewById(R.id.etCode);
        spinnerIdentity = findViewById(R.id.spinnerIdentity);
        btnSendCode = findViewById(R.id.btnSendCode);
        btnRegister = findViewById(R.id.btnRegister);

        // Identity type options
        String[] identities = {"个人游客", "学生团体", "企事业单位", "党政机关"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, identities);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerIdentity.setAdapter(adapter);

        btnSendCode.setOnClickListener(v -> sendSmsCode());
        btnRegister.setOnClickListener(v -> register());
    }

    private void sendSmsCode() {
        String phone = etPhone.getText().toString().trim();
        if (TextUtils.isEmpty(phone)) {
            Toast.makeText(this, "请先输入手机号", Toast.LENGTH_SHORT).show();
            return;
        }
        if (!phone.matches("\\d{11}")) {
            Toast.makeText(this, "请输入正确的11位手机号", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            try {
                ApiResponse<?> resp = ApiClient.getInstance().sendRegisterSms(phone);
                runOnUiThread(() -> {
                    if (resp.isSuccess()) {
                        Toast.makeText(RegisterActivity.this, "验证码已发送", Toast.LENGTH_SHORT).show();
                        startCountdown();
                    } else {
                        String msg = resp.getMessage();
                        Toast.makeText(RegisterActivity.this, msg != null ? msg : "发送失败", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(RegisterActivity.this, "发送失败，请稍后重试", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    private void startCountdown() {
        smsCountdown = 60;
        btnSendCode.setEnabled(false);
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                if (smsCountdown > 0) {
                    btnSendCode.setText(smsCountdown + "s后重发");
                    smsCountdown--;
                    handler.postDelayed(this, 1000);
                } else {
                    btnSendCode.setEnabled(true);
                    btnSendCode.setText("获取验证码");
                }
            }
        }, 1000);
    }

    private void register() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String nickname = etNickname.getText().toString().trim();
        String smsCode = etCode.getText().toString().trim();
        String identityType = mapIdentity(spinnerIdentity.getSelectedItemPosition());

        if (TextUtils.isEmpty(username) || TextUtils.isEmpty(password)
                || TextUtils.isEmpty(phone) || TextUtils.isEmpty(smsCode)) {
            Toast.makeText(this, "请填写所有必填项", Toast.LENGTH_SHORT).show();
            return;
        }
        if (username.length() < 3 || username.length() > 20) {
            Toast.makeText(this, "用户名需3-20个字符", Toast.LENGTH_SHORT).show();
            return;
        }
        if (password.length() < 6) {
            Toast.makeText(this, "密码至少6位", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            try {
                String nick = TextUtils.isEmpty(nickname) ? username : nickname;
                ApiResponse<Map<String, Object>> resp = ApiClient.getInstance()
                        .register(username, password, phone, smsCode, nick, identityType);
                runOnUiThread(() -> {
                    if (resp.isSuccess()) {
                        Toast.makeText(RegisterActivity.this, "注册成功，请登录", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(RegisterActivity.this, resp.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                String err = e.getMessage();
                if (TextUtils.isEmpty(err)) err = e.getClass().getSimpleName();
                String finalErr = err;
                runOnUiThread(() -> Toast.makeText(RegisterActivity.this, "网络错误: " + finalErr, Toast.LENGTH_LONG).show());
            }
        }).start();
    }

    private String mapIdentity(int pos) {
        switch (pos) {
            case 1: return "STUDENT";
            case 2: return "COMPANY";
            case 3: return "GOVERNMENT";
            default: return "PERSONAL";
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
