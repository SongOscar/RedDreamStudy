package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user_red_behavior")
public class UserRedBehavior {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long siteId;
    private String behaviorType;   // VIEW/BOOKMARK/VISIT/READ
    private Integer score;
    private LocalDateTime createTime;
}
