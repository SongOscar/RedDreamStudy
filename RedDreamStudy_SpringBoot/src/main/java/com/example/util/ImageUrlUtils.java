package com.example.util;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * 图片 URL 解析工具
 * 将数据库中存储的相对路径（如 /banners/banner1.png）转为完整的 HTTP URL
 */
@Component
public class ImageUrlUtils {

    private static String baseUrl;

    @Value("${app.base-url:http://localhost:8080}")
    public void setBaseUrl(String baseUrl) {
        ImageUrlUtils.baseUrl = baseUrl;
    }

    /**
     * 解析图片 URL：如果已是完整 URL（http/https 开头）则直接返回，否则拼接 baseUrl
     */
    public static String resolve(String imageUrl) {
        if (imageUrl == null || imageUrl.isEmpty()) {
            return imageUrl;
        }
        if (imageUrl.startsWith("http://") || imageUrl.startsWith("https://")) {
            return imageUrl;
        }
        if (baseUrl == null || baseUrl.isEmpty()) {
            return imageUrl;
        }
        // 确保没有重复的 /
        String base = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
        String path = imageUrl.startsWith("/") ? imageUrl : "/" + imageUrl;
        return base + path;
    }
}
