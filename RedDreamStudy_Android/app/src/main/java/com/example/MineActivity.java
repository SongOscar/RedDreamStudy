package com.example;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.api.ApiClient;
import com.example.model.User;
import com.example.ui.bulletin.BulletinActivity;
import com.example.ui.cert.CertificateActivity;
import com.example.ui.collect.CollectActivity;
import com.example.ui.diary.DiaryListActivity;
import com.example.ui.notice.NoticeActivity;
import com.example.ui.order.OrderListActivity;
import com.example.ui.route.RouteListActivity;
import com.example.ui.EditProfileActivity;
import com.example.utils.TokenManager;

public class MineActivity extends AppCompatActivity {
    private TextView tvNickname;
    private TextView tvPhone;
    private View layoutProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mine);

        tvNickname = findViewById(R.id.tvNickname);
        tvPhone = findViewById(R.id.tvPhone);
        layoutProfile = findViewById(R.id.layoutProfile);

        // 点击头像/昵称区域跳转编辑资料页
        layoutProfile.setOnClickListener(v ->
            startActivity(new Intent(this, EditProfileActivity.class)));

        View btnOrders = findViewById(R.id.btnOrders);
        View btnCheckin = findViewById(R.id.btnCheckin);
        View btnQuiz = findViewById(R.id.btnQuiz);
        View btnRoutes = findViewById(R.id.btnRoutes);
        View btnDiary = findViewById(R.id.btnDiary);
        View btnCollect = findViewById(R.id.btnCollect);
        View btnCertificate = findViewById(R.id.btnCertificate);
        View btnNotice = findViewById(R.id.btnNotice);
        View btnBulletin = findViewById(R.id.btnBulletin);
        View btnEditProfile = findViewById(R.id.btnEditProfile);
        View btnLogout = findViewById(R.id.btnLogout);

        loadUserInfo();

        btnOrders.setOnClickListener(v -> startActivity(new Intent(this, OrderListActivity.class)));
        btnCheckin.setOnClickListener(v -> Toast.makeText(this, "红色打卡功能开发中", Toast.LENGTH_SHORT).show());
        btnQuiz.setOnClickListener(v -> Toast.makeText(this, "党史答题功能开发中", Toast.LENGTH_SHORT).show());
        btnRoutes.setOnClickListener(v -> startActivity(new Intent(this, RouteListActivity.class)));
        btnDiary.setOnClickListener(v -> startActivity(new Intent(this, DiaryListActivity.class)));
        btnCollect.setOnClickListener(v -> startActivity(new Intent(this, CollectActivity.class)));
        btnCertificate.setOnClickListener(v -> startActivity(new Intent(this, CertificateActivity.class)));
        btnNotice.setOnClickListener(v -> startActivity(new Intent(this, NoticeActivity.class)));
        btnBulletin.setOnClickListener(v -> startActivity(new Intent(this, BulletinActivity.class)));
        btnEditProfile.setOnClickListener(v -> startActivity(new Intent(this, EditProfileActivity.class)));

        btnLogout.setOnClickListener(v -> {
            TokenManager.get().logout();
            Intent intent = new Intent(this, com.example.ui.LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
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
                        tvNickname.setText(user.getNickname());
                        tvPhone.setText(user.getPhone() != null ? user.getPhone() : "未绑定");
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    tvNickname.setText("用户");
                    tvPhone.setText("未登录");
                });
            }
        }).start();
    }
}
