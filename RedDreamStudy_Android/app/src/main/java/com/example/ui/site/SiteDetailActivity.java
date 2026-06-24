package com.example.ui.site;

import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.api.ApiClient;
import com.example.model.ApiResponse;
import com.example.model.RedSite;
import com.example.utils.TokenManager;
import com.example.R;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;

public class SiteDetailActivity extends AppCompatActivity {
    private TextView tvName, tvCategory, tvAddress, tvOpenTime, tvTicket, tvLimit, tvIntro, tvWeight;
    private Button btnBook, btnCollect;
    private RedSite currentSite;
    private boolean isCollected = false;
    private Long collectId = null;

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
        btnCollect.setOnClickListener(v -> toggleCollect());

        Long siteId = getIntent().getLongExtra("siteId", 0);
        if (siteId > 0) {
            loadSite(siteId);
            checkCollectStatus(siteId);
        }
    }

    private void checkCollectStatus(Long siteId) {
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);
                Map<String, Object> result = api.checkCollect(siteId);
                runOnUiThread(() -> {
                    if (result != null) {
                        Boolean collected = (Boolean) result.get("collected");
                        if (collected != null && collected) {
                            isCollected = true;
                            Object cid = result.get("collectId");
                            if (cid instanceof Number) {
                                collectId = ((Number) cid).longValue();
                            }
                        }
                        updateCollectUI();
                    }
                });
            } catch (Exception e) {
                // silently fail, user can still toggle
            }
        }).start();
    }

    private void toggleCollect() {
        if (isCollected) {
            cancelCollect();
        } else {
            addCollect();
        }
    }

    private void addCollect() {
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);
                ApiResponse<Map<String, Object>> r = api.addCollect(currentSite.getId());
                runOnUiThread(() -> {
                    if (r.isSuccess()) {
                        isCollected = true;
                        Map<String, Object> data = r.getData();
                        if (data != null && data.get("id") instanceof Number) {
                            collectId = ((Number) data.get("id")).longValue();
                        }
                        updateCollectUI();
                        Toast.makeText(this, "收藏成功", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, r.getMessage() != null ? r.getMessage() : "收藏失败", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "网络错误: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    private void cancelCollect() {
        if (collectId == null) {
            // fallback: just toggle UI
            isCollected = false;
            updateCollectUI();
            Toast.makeText(this, "已取消收藏", Toast.LENGTH_SHORT).show();
            return;
        }
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);
                ApiResponse<?> r = api.cancelCollect(collectId);
                runOnUiThread(() -> {
                    if (r.isSuccess()) {
                        isCollected = false;
                        collectId = null;
                        updateCollectUI();
                        Toast.makeText(this, "已取消收藏", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, r.getMessage() != null ? r.getMessage() : "取消收藏失败", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "网络错误: " + e.getMessage(), Toast.LENGTH_SHORT).show());
            }
        }).start();
    }

    private void updateCollectUI() {
        btnCollect.setBackgroundResource(isCollected
                ? android.R.drawable.btn_star_big_on
                : android.R.drawable.btn_star_big_off);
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
                String payMethodName = which == 0 ? "微信支付" : "支付宝";
                showPayConfirmDialog(visitDate, payMethod, payMethodName);
            })
            .show();
    }

    private void showPayConfirmDialog(String visitDate, String payMethod, String payMethodName) {
        String siteName = currentSite != null && currentSite.getSiteName() != null ? currentSite.getSiteName() : "场馆";
        double price = currentSite != null && currentSite.getTicketPrice() != null ? currentSite.getTicketPrice() : 0;
        String amount = price > 0 ? String.format("¥%.2f", price) : "免费";

        String orderInfo = "场馆：" + siteName + "
日期：" + visitDate + "
金额：" + amount + "
支付方式：" + payMethodName;

        new AlertDialog.Builder(this)
            .setTitle("确认支付")
            .setMessage(orderInfo)
            .setPositiveButton("确认支付", (dialog, which) -> {
                // Show progress dialog
                ProgressDialog pd = new ProgressDialog(this);
                pd.setMessage("支付处理中...");
                pd.setCancelable(false);
                pd.show();

                new Handler().postDelayed(() -> {
                    pd.dismiss();
                    doBook(visitDate, payMethod);
                }, 1500);
            })
            .setNegativeButton("取消", null)
            .show();
    }

    private void doBook(String visitDate, String payMethod) {
        btnBook.setEnabled(false);
        btnBook.setText("预约中...");
        new Thread(() -> {
            try {
                ApiClient api = ApiClient.getInstance();
                String token = TokenManager.get().getToken();
                if (token != null) api.setToken(token);

                ApiResponse<Map<String, Object>> r = api.createOrder(currentSite.getId(), "TICKET", visitDate, payMethod, null);
                final boolean[] paid = {false};
                if (r.isSuccess()) {
                    Map<String, Object> data = r.getData();
                    if (data != null && data.get("id") instanceof Number) {
                        Long orderId = ((Number) data.get("id")).longValue();
                        try {
                            ApiResponse<?> payR = api.payOrder(orderId);
                            paid[0] = payR.isSuccess();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }
                final boolean success = paid[0];
                runOnUiThread(() -> {
                    btnBook.setEnabled(true);
                    btnBook.setText("预约参观");
                    if (success) {
                        Toast.makeText(this, "预约成功！支付已完成", Toast.LENGTH_SHORT).show();
                    } else if (r.isSuccess()) {
                        Toast.makeText(this, "预约成功！请尽快完成支付", Toast.LENGTH_SHORT).show();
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
