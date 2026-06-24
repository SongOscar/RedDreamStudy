package com.example.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class WechatLoginDTO {
    @NotBlank(message = "code不能为空")
    private String code;

    /** 微信手机号加密数据（getPhoneNumber 回调返回） */
    private String encryptedData;

    /** 微信手机号加密偏移向量（getPhoneNumber 回调返回） */
    private String iv;

    /** 用户昵称（前端通过 getUserProfile/open-type=getUserInfo 获取） */
    private String nickname;

    /** 用户头像 URL（前端通过 getUserProfile/open-type=getUserInfo 获取） */
    private String avatarUrl;
}
