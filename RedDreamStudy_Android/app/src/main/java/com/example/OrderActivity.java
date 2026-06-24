package com.example;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.api.ApiClient;
import com.example.model.RedSite;
import com.example.utils.TokenManager;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class OrderActivity extends AppCompatActivity {
    private Spinner spinnerSite;
    private EditText etDate;
    private EditText etPeople;
    private EditText etPhone;
    private Button btnSubmit;

    private List<RedSite> siteList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        spinnerSite = findViewById(R.id.spinnerSite);
        etDate = findViewById(R.id.etDate);
        etPeople = findViewById(R.id.etPeople);
        etPhone = findViewById(R.id.etPhone);
        btnSubmit = findViewById(R.id.btnSubmit);

        // 日期选择器
        etDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(OrderActivity.this,
                (view, year, month, dayOfMonth) -> {
                    String dateStr = String.format("%d-%02d-%02d", year, month + 1, dayOfMonth);
                    etDate.setText(dateStr);
                },
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH),
                cal.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        // Load site list for spinner
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);
                siteList = api.getHotSites(100);
                String[] names = siteList.stream().map(RedSite::getSiteName).toArray(String[]::new);
                runOnUiThread(() -> {
                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                        OrderActivity.this,
                        android.R.layout.simple_spinner_item,
                        names
                    );
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinnerSite.setAdapter(adapter);
                });
            } catch (Exception e) {
                runOnUiThread(() ->
                    Toast.makeText(OrderActivity.this, "加载场馆失败", Toast.LENGTH_SHORT).show());
            }
        }).start();

        btnSubmit.setOnClickListener(v -> {
            int pos = spinnerSite.getSelectedItemPosition();
            String date = etDate.getText().toString().trim();
            String people = etPeople.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();

            if (pos < 0 || pos >= siteList.size() || date.isEmpty() || people.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "请填写完整信息", Toast.LENGTH_SHORT).show();
                return;
            }

            Long siteId = siteList.get(pos).getId();
            new Thread(() -> {
                try {
                    ApiClient api = ApiClient.getInstance();
                    String token = TokenManager.get().getToken();
                    if (token != null) api.setToken(token);
                    api.createOrder(siteId, "VISIT", date, null, "手机号:" + phone + " 人数:" + people);
                    runOnUiThread(() -> {
                        Toast.makeText(OrderActivity.this, "预约成功", Toast.LENGTH_SHORT).show();
                        finish();
                    });
                } catch (Exception e) {
                    runOnUiThread(() ->
                        Toast.makeText(OrderActivity.this, "预约失败: " + e.getMessage(), Toast.LENGTH_SHORT).show());
                }
            }).start();
        });
    }
}
