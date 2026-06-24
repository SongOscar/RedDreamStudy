package com.example.model;

import com.google.gson.annotations.SerializedName;

public class RedNotification {
    @SerializedName("id") private Long id;
    @SerializedName("title") private String title;
    @SerializedName("content") private String content;
    @SerializedName("isRead") private Boolean isRead;
    @SerializedName("createTime") private String createTime;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Boolean getIsRead() { return isRead; }
    public void setIsRead(Boolean isRead) { this.isRead = isRead; }
    public String getCreateTime() { return createTime; }
    public void setCreateTime(String createTime) { this.createTime = createTime; }
}
