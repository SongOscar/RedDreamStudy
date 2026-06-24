package com.example.api;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.example.model.*;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import okhttp3.*;

public class ApiClient {
    private static final String BASE_URL = "http://10.0.2.2:8080";
    private static ApiClient instance;
    private final OkHttpClient client;
    private final Gson gson;
    private String token;

    private ApiClient() {
        client = new OkHttpClient.Builder()
                .connectTimeout(15, java.util.concurrent.TimeUnit.SECONDS)
                .readTimeout(15, java.util.concurrent.TimeUnit.SECONDS)
                .build();
        gson = new Gson();
    }

    public static synchronized ApiClient getInstance() {
        if (instance == null) instance = new ApiClient();
        return instance;
    }

    public void setToken(String token) { this.token = token; }
    public String getToken() { return token; }

    private Request buildGet(String path) {
        Request.Builder b = new Request.Builder().url(BASE_URL + path).get();
        if (token != null) b.header("Authorization", "Bearer " + token);
        return b.build();
    }

    private Request buildPost(String path, String json) {
        Request.Builder b = new Request.Builder().url(BASE_URL + path)
                .post(RequestBody.create(json, MediaType.parse("application/json")));
        if (token != null) b.header("Authorization", "Bearer " + token);
        return b.build();
    }

    private Request buildPut(String path, String json) {
        Request.Builder b = new Request.Builder().url(BASE_URL + path)
                .put(RequestBody.create(json, MediaType.parse("application/json")));
        if (token != null) b.header("Authorization", "Bearer " + token);
        return b.build();
    }

    private Request buildDelete(String path) {
        Request.Builder b = new Request.Builder().url(BASE_URL + path).delete();
        if (token != null) b.header("Authorization", "Bearer " + token);
        return b.build();
    }

    // ==================== Auth ====================
    public ApiResponse<Map<String, Object>> login(String username, String password) throws IOException {
        Map<String, String> map = new java.util.HashMap<>();
        map.put("username", username);
        map.put("password", password);
        Response resp = client.newCall(buildPost("/api/auth/login", gson.toJson(map))).execute();
        return gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<Map<String, Object>>>(){}.getType());
    }

    public ApiResponse<Map<String, Object>> register(String username, String password, String phone,
            String smsCode, String nickname, String identityType) throws IOException {
        Map<String, Object> map = new java.util.HashMap<>();
        map.put("username", username); map.put("password", password);
        map.put("phone", phone); map.put("smsCode", smsCode);
        if (nickname != null) map.put("nickname", nickname);
        if (identityType != null) map.put("identityType", identityType);
        Response resp = client.newCall(buildPost("/api/auth/register", gson.toJson(map))).execute();
        return gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<Map<String, Object>>>(){}.getType());
    }

    public ApiResponse<?> sendRegisterSms(String phone) throws IOException {
        Map<String, String> map = new java.util.HashMap<>();
        map.put("phone", phone);
        Response resp = client.newCall(buildPost("/api/auth/send-sms", gson.toJson(map))).execute();
        return gson.fromJson(resp.body().string(), ApiResponse.class);
    }

    // ==================== Sites ====================
    public List<RedSite> getHotSites(int limit) throws IOException {
        Response resp = client.newCall(buildGet("/api/public/hot-sites?limit=" + limit)).execute();
        ApiResponse<List<RedSite>> r = gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<List<RedSite>>>(){}.getType());
        return r.getData();
    }

    public List<RedSite> getNearbySites(double lng, double lat, int limit) throws IOException {
        Response resp = client.newCall(buildGet(
            "/api/public/recommend/nearby?longitude=" + lng + "&latitude=" + lat + "&limit=" + limit)).execute();
        ApiResponse<List<RedSite>> r = gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<List<RedSite>>>(){}.getType());
        return r.getData();
    }

    public List<RedSite> getRecommendSites(String identity, double lng, double lat) throws IOException {
        String url = "/api/public/recommend/for-you?longitude=" + lng + "&latitude=" + lat;
        if (identity != null && !identity.isEmpty()) {
            url += "&identity=" + identity;
        }
        Response resp = client.newCall(buildGet(url)).execute();
        ApiResponse<List<RedSite>> r = gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<List<RedSite>>>(){}.getType());
        return r.getData();
    }

    public RedSite getSiteDetail(Long id) throws IOException {
        Response resp = client.newCall(buildGet("/api/public/sites/" + id)).execute();
        ApiResponse<RedSite> r = gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<RedSite>>(){}.getType());
        return r.getData();
    }

    public List<RedSite> searchSites(String query) throws IOException {
        Response resp = client.newCall(buildGet("/api/public/sites/search?keyword=" + query)).execute();
        ApiResponse<List<RedSite>> r = gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<List<RedSite>>>(){}.getType());
        return r.getData();
    }

    // ==================== Routes ====================
    public List<RedStudyRoute> getRoutes() throws IOException {
        Response resp = client.newCall(buildGet("/api/public/routes")).execute();
        String body = resp.body().string();
        ApiResponse<List<RedStudyRoute>> r = gson.fromJson(body,
            new TypeToken<ApiResponse<List<RedStudyRoute>>>(){}.getType());
        return r.getData();
    }

    public RedStudyRoute getRouteDetail(Long id) throws IOException {
        Response resp = client.newCall(buildGet("/api/public/routes/" + id)).execute();
        ApiResponse<RedStudyRoute> r = gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<RedStudyRoute>>(){}.getType());
        return r.getData();
    }

    // ==================== Creatives ====================
    public List<RedCreative> getCreatives(int pageNum, int pageSize) throws IOException {
        Response resp = client.newCall(buildGet(
            "/api/public/creatives?pageNum=" + pageNum + "&pageSize=" + pageSize)).execute();
        return extractPaginated(resp.body().string(), RedCreative.class);
    }

    // ==================== Diaries ====================
    public List<RedDiary> getDiaries(int pageNum, int pageSize) throws IOException {
        Response resp = client.newCall(buildGet(
            "/api/public/diaries?pageNum=" + pageNum + "&pageSize=" + pageSize)).execute();
        return extractPaginated(resp.body().string(), RedDiary.class);
    }

    public ApiResponse<?> createDiary(String content, String images) throws IOException {
        Map<String, String> map = new java.util.HashMap<>();
        map.put("content", content);
        if (images != null) map.put("images", images);
        Response resp = client.newCall(buildPost("/api/my/diaries", gson.toJson(map))).execute();
        return gson.fromJson(resp.body().string(), ApiResponse.class);
    }

    // ==================== Comments ====================
    public List<RedComment> getPublicComments(Long siteId, int pageNum, int pageSize) throws IOException {
        Response resp = client.newCall(buildGet(
            "/api/public/comments?siteId=" + siteId + "&pageNum=" + pageNum + "&pageSize=" + pageSize)).execute();
        return extractPaginated(resp.body().string(), RedComment.class);
    }

    public ApiResponse<?> createComment(Long siteId, String content) throws IOException {
        Map<String, Object> map = new java.util.HashMap<>();
        map.put("siteId", siteId); map.put("content", content);
        Response resp = client.newCall(buildPost("/api/my/comments", gson.toJson(map))).execute();
        return gson.fromJson(resp.body().string(), ApiResponse.class);
    }

    // ==================== Collects ====================
    public List<Map<String, Object>> getMyCollects(int pageNum, int pageSize) throws IOException {
        Response resp = client.newCall(buildGet(
            "/api/my/collects?pageNum=" + pageNum + "&pageSize=" + pageSize)).execute();
        String body = resp.body().string();
        ApiResponse<PaginatedResult<Map<String, Object>>> r = gson.fromJson(body,
            new TypeToken<ApiResponse<PaginatedResult<Map<String, Object>>>>(){}.getType());
        if (r.getData() != null) {
            return r.getData().getRecords();
        }
        return null;
    }

    public ApiResponse<Map<String, Object>> addCollect(Long siteId) throws IOException {
        Map<String, Object> map = new java.util.HashMap<>();
        map.put("siteId", siteId);
        Response resp = client.newCall(buildPost("/api/my/collects", gson.toJson(map))).execute();
        return gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<Map<String, Object>>>(){}.getType());
    }

    public ApiResponse<?> cancelCollect(Long collectId) throws IOException {
        Response resp = client.newCall(buildDelete("/api/my/collects/" + collectId)).execute();
        return gson.fromJson(resp.body().string(), ApiResponse.class);
    }

    public Map<String, Object> checkCollect(Long siteId) throws IOException {
        Response resp = client.newCall(buildGet("/api/my/collects/check?siteId=" + siteId)).execute();
        ApiResponse<Map<String, Object>> r = gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<Map<String, Object>>>(){}.getType());
        return r.getData();
    }

    // ==================== Certificates ====================
    public List<RedCertificate> getMyCertificates() throws IOException {
        Response resp = client.newCall(buildGet("/api/my/certificates")).execute();
        ApiResponse<List<RedCertificate>> r = gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<List<RedCertificate>>>(){}.getType());
        return r.getData();
    }

    // ==================== Notifications ====================
    public List<RedNotification> getMyNotifications(int pageNum, int pageSize) throws IOException {
        Response resp = client.newCall(buildGet(
            "/api/my/notifications?pageNum=" + pageNum + "&pageSize=" + pageSize)).execute();
        return extractPaginated(resp.body().string(), RedNotification.class);
    }

    // ==================== Bulletins ====================
    public List<Map<String, Object>> getBulletins(int pageNum, int pageSize) throws IOException {
        Response resp = client.newCall(buildGet(
            "/api/public/bulletins?pageNum=" + pageNum + "&pageSize=" + pageSize)).execute();
        return extractPaginatedRaw(resp.body().string());
    }

    // ==================== Checkin ====================
    public ApiResponse<?> checkin(String qrContent) throws IOException {
        Map<String, String> map = new java.util.HashMap<>();
        map.put("qrContent", qrContent);
        Response resp = client.newCall(buildPost("/api/my/checkin", gson.toJson(map))).execute();
        return gson.fromJson(resp.body().string(), ApiResponse.class);
    }

    public List<Map<String, Object>> getCheckinRecords() throws IOException {
        Response resp = client.newCall(buildGet("/api/my/checkin/records")).execute();
        return extractPaginatedRaw(resp.body().string());
    }

    // ==================== Orders ====================
    public ApiResponse<Map<String, Object>> createOrder(Long siteId, String orderType,
            String visitDate, String payMethod, String remark) throws IOException {
        Map<String, Object> map = new java.util.HashMap<>();
        map.put("siteId", siteId); map.put("orderType", orderType);
        map.put("visitDate", visitDate);
        if (payMethod != null) map.put("payMethod", payMethod);
        if (remark != null) map.put("remark", remark);
        Response resp = client.newCall(buildPost("/api/my/orders", gson.toJson(map))).execute();
        return gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<Map<String, Object>>>(){}.getType());
    }

    public List<Map<String, Object>> getMyOrders(int pageNum, int pageSize) throws IOException {
        Response resp = client.newCall(buildGet(
            "/api/my/orders?pageNum=" + pageNum + "&pageSize=" + pageSize)).execute();
        return extractPaginatedRaw(resp.body().string());
    }

    public ApiResponse<?> payOrder(Long orderId) throws IOException {
        Response resp = client.newCall(buildPut("/api/my/orders/" + orderId + "/pay", "{}")).execute();
        return gson.fromJson(resp.body().string(), ApiResponse.class);
    }

    // ==================== History ====================
    public List<RedHistory> getHistoryList(String category, int limit) throws IOException {
        String url = "/api/public/history/category/" + category + "?limit=" + limit;
        if (category == null || category.isEmpty())
            url = "/api/public/history?pageNum=1&pageSize=" + limit;
        Response resp = client.newCall(buildGet(url)).execute();
        return extractList(resp.body().string(), RedHistory.class);
    }

    // ==================== Banners ====================
    public List<Map<String, Object>> getBanners() throws IOException {
        Response resp = client.newCall(buildGet("/api/public/banners")).execute();
        ApiResponse<List<Map<String, Object>>> r = gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<List<Map<String, Object>>>>(){}.getType());
        return r.getData();
    }

    // ==================== User ====================
    public User getMyInfo() throws IOException {
        Response resp = client.newCall(buildGet("/api/my/info")).execute();
        ApiResponse<User> r = gson.fromJson(resp.body().string(),
            new TypeToken<ApiResponse<User>>(){}.getType());
        return r.getData();
    }

    public ApiResponse<?> updateMyInfo(String nickname, String phone) throws IOException {
        Map<String, String> map = new java.util.HashMap<>();
        map.put("nickname", nickname);
        if (phone != null && !phone.isEmpty()) map.put("phone", phone);
        Response resp = client.newCall(buildPut("/api/my/info", gson.toJson(map))).execute();
        return gson.fromJson(resp.body().string(), ApiResponse.class);
    }

    public ApiResponse<?> updateMyInfoFull(String nickname, String phone, String profession,
            String organization, String address, String wechatId, String qqNumber, String email) throws IOException {
        Map<String, String> map = new java.util.HashMap<>();
        map.put("nickname", nickname);
        if (phone != null && !phone.isEmpty()) map.put("phone", phone);
        if (profession != null) map.put("profession", profession);
        if (organization != null) map.put("organization", organization);
        if (address != null) map.put("address", address);
        if (wechatId != null) map.put("wechatId", wechatId);
        if (qqNumber != null) map.put("qqNumber", qqNumber);
        if (email != null) map.put("email", email);
        Response resp = client.newCall(buildPut("/api/my/info", gson.toJson(map))).execute();
        return gson.fromJson(resp.body().string(), ApiResponse.class);
    }

    // ==================== Helpers ====================
    private <T> List<T> extractPaginated(String body, Class<T> clazz) {
        try {
            ApiResponse<PaginatedResult<T>> r = gson.fromJson(body,
                TypeToken.getParameterized(ApiResponse.class,
                    TypeToken.getParameterized(PaginatedResult.class, clazz).getType()).getType());
            if (r.getData() != null) return r.getData().getRecords();
        } catch (Exception e) {
            try {
                ApiResponse<List<T>> r2 = gson.fromJson(body,
                    TypeToken.getParameterized(ApiResponse.class,
                        TypeToken.getParameterized(List.class, clazz).getType()).getType());
                return r2.getData();
            } catch (Exception e2) { e2.printStackTrace(); }
        }
        return null;
    }

    private List<Map<String, Object>> extractPaginatedRaw(String body) {
        try {
            ApiResponse<PaginatedResult<Map<String, Object>>> r = gson.fromJson(body,
                new TypeToken<ApiResponse<PaginatedResult<Map<String, Object>>>>(){}.getType());
            if (r.getData() != null) return r.getData().getRecords();
        } catch (Exception e) {
            try {
                ApiResponse<List<Map<String, Object>>> r2 = gson.fromJson(body,
                    new TypeToken<ApiResponse<List<Map<String, Object>>>>(){}.getType());
                return r2.getData();
            } catch (Exception e2) { e2.printStackTrace(); }
        }
        return null;
    }

    private <T> List<T> extractList(String body, Class<T> clazz) {
        try {
            ApiResponse<List<T>> r = gson.fromJson(body,
                TypeToken.getParameterized(ApiResponse.class,
                    TypeToken.getParameterized(List.class, clazz).getType()).getType());
            return r.getData();
        } catch (Exception e) {
            try {
                ApiResponse<PaginatedResult<T>> r2 = gson.fromJson(body,
                    TypeToken.getParameterized(ApiResponse.class,
                        TypeToken.getParameterized(PaginatedResult.class, clazz).getType()).getType());
                if (r2.getData() != null) return r2.getData().getRecords();
            } catch (Exception e2) { e2.printStackTrace(); }
        }
        return null;
    }
}
