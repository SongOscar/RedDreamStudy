package com.example.model;

import com.google.gson.annotations.SerializedName;

public class RedComment {
    @SerializedName("id") private Long id;
    @SerializedName("userId") private Long userId;
    @SerializedName("siteId") private Long siteId;
    @SerializedName("content") private String content;
    @SerializedName("rating") private Integer rating;
    @SerializedName("status") private String status;
    @SerializedName("createTime") private String createTime;

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public Long getSiteId() { return siteId; }
    public String getContent() { return content; }
    public Integer getRating() { return rating; }
    public String getStatus() { return status; }
    public String getCreateTime() { return createTime; }
}
