package com.example.ui.mine;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.R;
import com.example.api.ApiClient;
import com.example.model.User;
import com.example.utils.TokenManager;

public class MineFragment extends Fragment {
    private TextView tvNickname;
    private TextView tvPhone;
    private TextView tvStatOrder;
    private TextView tvStatCollect;
    private TextView tvStatCheckin;
    private TextView tvStatCert;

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

        // 点击头像/昵称区域跳转编辑资料页
        view.findViewById(R.id.layoutProfile).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.EditProfileActivity.class)));

        loadUserInfo();

        // 统计行点击事件
        view.findViewById(R.id.statOrder).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.order.OrderListActivity.class)));
        view.findViewById(R.id.statCollect).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.collect.CollectActivity.class)));
        view.findViewById(R.id.statCheckin).setOnClickListener(v ->
            Toast.makeText(getActivity(), "功能开发中", Toast.LENGTH_SHORT).show());
        view.findViewById(R.id.statCert).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.cert.CertificateActivity.class)));

        // ===== 研学服务 =====
        view.findViewById(R.id.btnOrders).setOnClickListener(v ->
            startActivity(new Intent(getActivity(), com.example.ui.order.OrderListActivity.class)));
        view.findViewById(R.id.btnCheckin).setOnClickListener(v ->
            Toast.makeText(getActivity(), "功能开发中", Toast.LENGTH_SHORT).show());
        view.findViewById(R.id.btnQuiz).setOnClickListener(v ->
            Toast.makeText(getActivity(), "功能开发中", Toast.LENGTH_SHORT).show());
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
}
