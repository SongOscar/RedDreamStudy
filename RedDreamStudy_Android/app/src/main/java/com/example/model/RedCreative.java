package com.example.model;

import com.google.gson.annotations.SerializedName;

public class RedCreative {
    @SerializedName("id") private Long id;
    @SerializedName("title") private String title;
    @SerializedName("description") private String description;
    @SerializedName("imageUrl") private String imageUrl;
    @SerializedName("author") private String author;
    @SerializedName("createTime") private String createTime;

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
    public String getAuthor() { return author; }
    public String getCreateTime() { return createTime; }
}
