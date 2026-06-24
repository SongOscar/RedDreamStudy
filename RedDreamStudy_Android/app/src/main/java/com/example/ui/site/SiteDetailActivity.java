package com.example.ui.site;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.api.ApiClient;
import com.example.model.ApiResponse;
import com.example.model.RedSite;
import com.example.R;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;

public class SiteDetailActivity extends AppCompatActivity {
    private TextView tvName, tvCategory, tvAddress, tvOpenTime, tvTicket, tvLimit, tvIntro, tvWeight;
    private Button btnBook, btnCollect;
    private RedSite currentSite;
    private boolean isCollected = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_site_detail);

        tvName = findViewById(R.id.tvSiteName);
        tvCategory = findViewById(R.id.tvCategory);
        tvAddress = findViewById(R.id.tvAddress);
        tvOpenTime = findViewById(R.id.tvOpenTime);
        tvTicket = findViewById(R.id.tvTicket);
        tvLimit = findViewById(R.id.tvLimit);
        tvIntro = findViewById(R.id.tvIntro);
        tvWeight = findViewById(R.id.tvWeight);
        btnBook = findViewById(R.id.btnBook);
        btnCollect = findViewById(R.id.btnCollect);

        btnBook.setOnClickListener(v -> showDatePicker());
        btnCollect.setOnClickListener(v -> {
            isCollected = !isCollected;
            btnCollect.setBackgroundResource(isCollected
                ? android.R.drawable.btn_star_big_on
                : android.R.drawable.btn_star_big_off);
            Toast.makeText(this, isCollected ? "已收藏" : "已取消收藏", Toast.LENGTH_SHORT).show();
        });

        Long siteId = getIntent().getLongExtra("siteId", 0);
        if (siteId > 0) loadSite(siteId);
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        new DatePickerDialog(this, (view, year, month, day) -> {
            String date = String.format(Locale.CHINA, "%d-%02d-%02d", year, month + 1, day);
            showPayMethodDialog(date);
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void showPayMethodDialog(String visitDate) {
        new AlertDialog.Builder(this)
            .setTitle("选择支付方式")
            .setItems(new String[]{"微信支付", "支付宝"}, (dialog, which) -> {
                String payMethod = which == 0 ? "WECHAT" : "ALIPAY";
                doBook(visitDate, payMethod);
            })
            .show();
    }

    private void doBook(String visitDate, String payMethod) {
        btnBook.setEnabled(false);
        btnBook.setText("预约中...");
        new Thread(() -> {
            try {
                ApiResponse<Map<String, Object>> r = ApiClient.getInstance()
                    .createOrder(currentSite.getId(), "TICKET", visitDate, payMethod, null);
                runOnUiThread(() -> {
                    btnBook.setEnabled(true);
                    btnBook.setText("预约参观");
                    if (r.getCode() == 200) {
                        Toast.makeText(this, "预约成功！", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, r.getMessage() != null ? r.getMessage() : "预约失败", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    btnBook.setEnabled(true);
                    btnBook.setText("预约参观");
                    Toast.makeText(this, "网络错误: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
            }
        }).start();
    }

    private void loadSite(Long siteId) {
        new Thread(() -> {
            try {
                RedSite site = ApiClient.getInstance().getSiteDetail(siteId);
                runOnUiThread(() -> {
                    if (site != null) {
                        currentSite = site;
                        fillData(site);
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "加载失败", Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    private void fillData(RedSite site) {
        tvName.setText(site.getSiteName());
        tvCategory.setText(site.getCategory());

        String addr = site.getAddress();
        tvAddress.setText(addr != null ? addr : "地址待补充");

        String openTime = site.getOpenTime();
        tvOpenTime.setText(openTime != null ? openTime : "时间待定");

        double price = site.getTicketPrice() != null ? site.getTicketPrice() : 0;
        tvTicket.setText(price > 0 ? String.format("¥%.2f", price) : "免费");

        int limit = site.getLimitPeople() != null ? site.getLimitPeople() : 0;
        tvLimit.setText(limit > 0 ? String.format("限流 %d人", limit) : "不限流");

        tvIntro.setText(site.getIntro() != null ? site.getIntro() : "暂无介绍");

        int weight = site.getRecommendWeight() != null ? site.getRecommendWeight() : 0;
        int views = site.getViewCount() != null ? site.getViewCount() : 0;
        tvWeight.setText(String.format("热度 %d  |  浏览 %d", weight, views));
    }
}
