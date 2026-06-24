package com.example.model;

import com.google.gson.annotations.SerializedName;

public class RedNotification {
    @SerializedName("id") private Long id;
    @SerializedName("title") private String title;
    @SerializedName("content") private String content;
    @SerializedName("isRead") private Boolean isRead;
    @SerializedName("createTime") private String createTime;

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public Boolean getIsRead() { return isRead; }
    public String getCreateTime() { return createTime; }
}
