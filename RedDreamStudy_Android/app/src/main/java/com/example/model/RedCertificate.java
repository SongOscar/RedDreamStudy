package com.example.model;

import com.google.gson.annotations.SerializedName;

public class RedCertificate {
    @SerializedName("id") private Long id;
    @SerializedName("userId") private Long userId;
    @SerializedName("certType") private String certType;
    @SerializedName("certNo") private String certNo;
    @SerializedName("certUrl") private String certUrl;
    @SerializedName("createTime") private String createTime;

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getCertType() { return certType; }
    public String getCertNo() { return certNo; }
    public String getCertUrl() { return certUrl; }
    public String getCreateTime() { return createTime; }
}
