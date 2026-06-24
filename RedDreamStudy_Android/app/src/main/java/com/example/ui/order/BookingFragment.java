package com.example.ui.order;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.R;
import com.example.api.ApiClient;
import com.example.model.RedSite;
import com.example.utils.TokenManager;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class BookingFragment extends Fragment {
    private Spinner spinnerSite;
    private EditText etDate;
    private EditText etPeople;
    private EditText etPhone;
    private Button btnSubmit;
    private List<RedSite> siteList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.activity_order, container, false);
        spinnerSite = view.findViewById(R.id.spinnerSite);
        etDate = view.findViewById(R.id.etDate);
        etPeople = view.findViewById(R.id.etPeople);
        etPhone = view.findViewById(R.id.etPhone);
        btnSubmit = view.findViewById(R.id.btnSubmit);

        // 日期选择器
        etDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(requireContext(),
                (dialog, year, month, dayOfMonth) -> {
                    String dateStr = String.format("%d-%02d-%02d", year, month + 1, dayOfMonth);
                    etDate.setText(dateStr);
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        loadSites();

        btnSubmit.setOnClickListener(v -> {
            int pos = spinnerSite.getSelectedItemPosition();
            String date = etDate.getText().toString().trim();
            String people = etPeople.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (pos < 0 || pos >= siteList.size() || date.isEmpty() || people.isEmpty() || phone.isEmpty()) {
                Toast.makeText(getContext(), "请填写完整信息", Toast.LENGTH_SHORT).show();
                return;
            }

            Long siteId = siteList.get(pos).getId();
            new Thread(() -> {
                try {
                    ApiClient api = ApiClient.getInstance();
                    String token = TokenManager.get().getToken();
                    if (token != null) api.setToken(token);
                    api.createOrder(siteId, "VISIT", date, null, "手机号:" + phone + " 人数:" + people);
                    if (getActivity() != null) {
                        getActivity().runOnUiThread(() ->
                            Toast.makeText(getContext(), "预约成功", Toast.LENGTH_SHORT).show());
                    }
                } catch (Exception e) {
                    if (getActivity() != null) {
                        getActivity().runOnUiThread(() ->
                            Toast.makeText(getContext(), "预约失败: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                    }
                }
            }).start();
        });

        return view;
    }

    private void loadSites() {
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);
                siteList = api.getHotSites(100);
                if (getActivity() != null) {
                    String[] names = siteList.stream().map(RedSite::getSiteName).toArray(String[]::new);
                    getActivity().runOnUiThread(() -> {
                        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            requireContext(),
                            android.R.layout.simple_spinner_item,
                            names
                        );
                        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                        spinnerSite.setAdapter(adapter);
                    });
                }
            } catch (Exception e) {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() ->
                        Toast.makeText(getContext(), "加载场馆失败", Toast.LENGTH_SHORT).show());
                }
            }
        }).start();
    }
}
