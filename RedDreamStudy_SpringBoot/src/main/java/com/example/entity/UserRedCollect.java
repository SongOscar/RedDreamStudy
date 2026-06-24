package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("user_red_collect")
public class UserRedCollect {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long siteId;
    private LocalDateTime createTime;
}
