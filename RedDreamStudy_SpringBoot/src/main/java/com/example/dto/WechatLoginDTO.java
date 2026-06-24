package com.example.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class WechatLoginDTO {
    @NotBlank(message = "code不能为空")
    private String code;

    /**
     * 微信昵称（可选，前端 getUserInfo 可能返回默认值）
     */
    private String nickname;

    /**
     * 微信头像 URL（可选）
     */
    private String avatarUrl;
}
