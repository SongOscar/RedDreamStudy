package com.example.ui.mine;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.R;
import com.example.api.ApiClient;
import com.example.model.User;
import com.example.utils.TokenManager;

import java.util.List;
import java.util.Map;

public class MineFragment extends Fragment {
    private TextView tvNickname;
    private TextView tvPhone;
    private TextView tvStatOrder;
    private TextView tvStatCollect;
    private TextView tvStatCheckin;
    private TextView tvStatCert;
    private ImageView ivAvatar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_mine, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tvNickname = view.findViewById(R.id.tvNickname);
        tvPhone = view.findViewById(R.id.tvPhone);
        tvStatOrder = view.findViewById(R.id.tvStatOrder);
        tvStatCollect = view.findViewById(R.id.tvStatCollect);
        tvStatCheckin = view.findViewById(R.id.tvStatCheckin);
        tvStatCert = view.findViewById(R.id.tvStatCert);
        ivAvatar = view.findViewById(R.id.ivAvatar);

        // 点击头像/昵称区域跳转编辑资料页
        view.findViewById(R.id.layoutProfile).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.EditProfileActivity.class)));

        loadUserInfo();
        loadStatistics();

        // 统计行点击事件
        view.findViewById(R.id.statOrder).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.order.OrderListActivity.class)));
        view.findViewById(R.id.statCollect).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.collect.CollectActivity.class)));
        view.findViewById(R.id.statCheckin).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), CheckinListActivity.class)));
        view.findViewById(R.id.statCert).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.cert.CertificateActivity.class)));

        // ===== 研学服务 =====
        view.findViewById(R.id.btnOrders).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.order.OrderListActivity.class)));
        view.findViewById(R.id.btnCheckin).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), CheckinListActivity.class)));
        view.findViewById(R.id.btnQuiz).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.quiz.QuizActivity.class)));
        view.findViewById(R.id.btnRoutes).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.route.RouteListActivity.class)));

        // ===== 互动社区 =====
        view.findViewById(R.id.btnDiary).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.diary.DiaryListActivity.class)));
        view.findViewById(R.id.btnCollect).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.collect.CollectActivity.class)));
        view.findViewById(R.id.btnCertificate).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.cert.CertificateActivity.class)));

        // ===== 消息与设置 =====
        view.findViewById(R.id.btnNotice).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.notice.NoticeActivity.class)));
        view.findViewById(R.id.btnBulletin).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.bulletin.BulletinActivity.class)));
        view.findViewById(R.id.btnEditProfile).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.EditProfileActivity.class)));

        view.findViewById(R.id.btnLogout).setOnClickListener(v -> {
            TokenManager.get().logout();
            Intent intent = new Intent(getActivity(), com.example.ui.LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            if (getActivity() != null) getActivity().finish();
        });
    }

    private void loadUserInfo() {
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);
                User user = api.getMyInfo();
                if (getActivity() == null) return;
                getActivity().runOnUiThread(() -> {
                    if (user != null) {
                        tvNickname.setText(user.getNickname() != null ? user.getNickname() : user.getUsername());
                        tvPhone.setText(user.getPhone() != null ? user.getPhone() : "未绑定");
                        // 头像处理：非空时尝试显示
                        if (user.getAvatar() != null && !user.getAvatar().isEmpty()) {
                            ivAvatar.setImageResource(android.R.drawable.ic_menu_camera);
                        }
                    }
                });
            } catch (Exception e) {
                if (getActivity() == null) return;
                getActivity().runOnUiThread(() -> {
                    tvNickname.setText("用户");
                    tvPhone.setText("未登录");
                });
            }
        }).start();
    }

    private void loadStatistics() {
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);

                int orderCount = 0, collectCount = 0, checkinCount = 0, certCount = 0;
                try {
                    List<Map<String, Object>> orders = api.getMyOrders(1, 1);
                    if (orders != null) orderCount = orders.size();
                } catch (Exception ignored) {}
                try {
                    List<Map<String, Object>> collects = api.getMyCollects(1, 1);
                    if (collects != null) collectCount = collects.size();
                } catch (Exception ignored) {}
                try {
                    List<Map<String, Object>> checkins = api.getCheckinRecords();
                    if (checkins != null) checkinCount = checkins.size();
                } catch (Exception ignored) {}
                try {
                    certCount = api.getMyCertificates() != null ? api.getMyCertificates().size() : 0;
                } catch (Exception ignored) {}

                final int fOrder = orderCount;
                final int fCollect = collectCount;
                final int fCheckin = checkinCount;
                final int fCert = certCount;

                if (getActivity() == null) return;
                getActivity().runOnUiThread(() -> {
                    tvStatOrder.setText(String.valueOf(fOrder));
                    tvStatCollect.setText(String.valueOf(fCollect));
                    tvStatCheckin.setText(String.valueOf(fCheckin));
                    tvStatCert.setText(String.valueOf(fCert));
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
}
