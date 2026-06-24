package com.example.model;

import com.google.gson.annotations.SerializedName;

public class RedDiary {
    @SerializedName("id") private Long id;
    @SerializedName("userId") private Long userId;
    @SerializedName("nickname") private String nickname;
    @SerializedName("content") private String content;
    @SerializedName("images") private String images;
    @SerializedName("likeCount") private Integer likeCount;
    @SerializedName("liked") private Boolean liked;
    @SerializedName("createTime") private String createTime;

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getNickname() { return nickname; }
    public String getContent() { return content; }
    public String getImages() { return images; }
    public Integer getLikeCount() { return likeCount; }
    public Boolean getLiked() { return liked; }
    public void setLiked(Boolean liked) { this.liked = liked; }
    public void setLikeCount(Integer cnt) { this.likeCount = cnt; }
    public String getCreateTime() { return createTime; }
}
