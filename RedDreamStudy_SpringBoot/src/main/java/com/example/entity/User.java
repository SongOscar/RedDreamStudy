package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String username;
    private String password;
    private String phone;
    private String nickname;
    private String avatar;
    private String identityType;   // PERSONAL/STUDY/PARTY/ADMIN/VENUE_ADMIN/SUPER_ADMIN
    private String redPreference;  // 红色出行偏好
    private String loginPort;      // APP/MINI_PC
    private String location;       // 地理位置
    @TableLogic
    private Integer deleted;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
