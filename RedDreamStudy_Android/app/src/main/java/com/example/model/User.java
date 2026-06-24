package com.example.model;

import com.google.gson.annotations.SerializedName;

public class User {
    @SerializedName("id") private Long id;
    @SerializedName("username") private String username;
    @SerializedName("nickname") private String nickname;
    @SerializedName("phone") private String phone;
    @SerializedName("identityType") private String identityType;
    @SerializedName("token") private String token;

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
}
