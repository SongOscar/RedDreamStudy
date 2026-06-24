package com.example.model;

import com.google.gson.annotations.SerializedName;

public class User {
    @SerializedName("id") private Long id;
    @SerializedName("username") private String username;
    @SerializedName("nickname") private String nickname;
    @SerializedName("phone") private String phone;
    @SerializedName("identityType") private String identityType;
    @SerializedName("token") private String token;
    @SerializedName("avatar") private String avatar;
    @SerializedName("profession") private String profession;
    @SerializedName("organization") private String organization;
    @SerializedName("address") private String address;
    @SerializedName("wechatId") private String wechatId;
    @SerializedName("qqNumber") private String qqNumber;
    @SerializedName("email") private String email;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getNickname() { return nickname; }
    public void setNickname(String nickname) { this.nickname = nickname; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getIdentityType() { return identityType; }
    public void setIdentityType(String identityType) { this.identityType = identityType; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    public String getAvatar() { return avatar; }
    public void setAvatar(String avatar) { this.avatar = avatar; }
    public String getProfession() { return profession; }
    public void setProfession(String profession) { this.profession = profession; }
    public String getOrganization() { return organization; }
    public void setOrganization(String organization) { this.organization = organization; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getWechatId() { return wechatId; }
    public void setWechatId(String wechatId) { this.wechatId = wechatId; }
    public String getQqNumber() { return qqNumber; }
    public void setQqNumber(String qqNumber) { this.qqNumber = qqNumber; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
