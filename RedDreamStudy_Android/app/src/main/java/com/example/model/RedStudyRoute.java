package com.example.model;

import com.google.gson.annotations.SerializedName;

public class RedStudyRoute {
    @SerializedName("id") private Long id;
    @SerializedName("routeName") private String routeName;
    @SerializedName("description") private String description;
    @SerializedName("coverImage") private String coverImage;
    @SerializedName("duration") private String duration;
    @SerializedName("siteCount") private Integer siteCount;
    @SerializedName("difficulty") private String difficulty;
    @SerializedName("siteArrangement") private String siteArrangement;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getRouteName() { return routeName; }
    public String getDescription() { return description; }
    public String getCoverImage() { return coverImage; }
    public String getDuration() { return duration; }
    public Integer getSiteCount() { return siteCount; }
    public String getDifficulty() { return difficulty; }
    public String getSiteArrangement() { return siteArrangement; }
}
