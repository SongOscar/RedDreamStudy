package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("red_diary")
public class RedDiary {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long siteId;
    private String content;
    private String images;
    private Integer likeCount;
    private String status;         // PENDING/APPROVED/REJECTED
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
