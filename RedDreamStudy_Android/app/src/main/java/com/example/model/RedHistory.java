package com.example.model;

import com.google.gson.annotations.SerializedName;

public class RedHistory {
    @SerializedName("id") private Long id;
    @SerializedName("title") private String title;
    @SerializedName("category") private String category;
    @SerializedName("content") private String content;
    @SerializedName("coverImage") private String coverImage;
    @SerializedName("viewCount") private Integer viewCount;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getCoverImage() { return coverImage; }
    public void setCoverImage(String coverImage) { this.coverImage = coverImage; }
    public Integer getViewCount() { return viewCount; }
    public void setViewCount(Integer viewCount) { this.viewCount = viewCount; }
}
