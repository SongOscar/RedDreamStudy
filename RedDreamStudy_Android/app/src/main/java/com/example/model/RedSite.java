package com.example.model;

import com.google.gson.annotations.SerializedName;

public class RedSite {
    @SerializedName("id") private Long id;
    @SerializedName("siteName") private String siteName;
    @SerializedName("category") private String category;
    @SerializedName("ticketPrice") private Double ticketPrice;
    @SerializedName("address") private String address;
    @SerializedName("openTime") private String openTime;
    @SerializedName("limitPeople") private Integer limitPeople;
    @SerializedName("longitude") private Double longitude;
    @SerializedName("latitude") private Double latitude;
    @SerializedName("intro") private String intro;
    @SerializedName("coverImage") private String coverImage;
    @SerializedName("recommendWeight") private Integer recommendWeight;
    @SerializedName("viewCount") private Integer viewCount;
    @SerializedName("distance") private Double distance;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSiteName() { return siteName; }
    public void setSiteName(String siteName) { this.siteName = siteName; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Double getTicketPrice() { return ticketPrice; }
    public void setTicketPrice(Double ticketPrice) { this.ticketPrice = ticketPrice; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getOpenTime() { return openTime; }
    public void setOpenTime(String openTime) { this.openTime = openTime; }
    public Integer getLimitPeople() { return limitPeople; }
    public void setLimitPeople(Integer limitPeople) { this.limitPeople = limitPeople; }
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    public String getIntro() { return intro; }
    public void setIntro(String intro) { this.intro = intro; }
    public String getCoverImage() { return coverImage; }
    public void setCoverImage(String coverImage) { this.coverImage = coverImage; }
    public Integer getRecommendWeight() { return recommendWeight; }
    public void setRecommendWeight(Integer recommendWeight) { this.recommendWeight = recommendWeight; }
    public Integer getViewCount() { return viewCount; }
    public void setViewCount(Integer viewCount) { this.viewCount = viewCount; }
    public Double getDistance() { return distance; }
    public void setDistance(Double distance) { this.distance = distance; }
}
