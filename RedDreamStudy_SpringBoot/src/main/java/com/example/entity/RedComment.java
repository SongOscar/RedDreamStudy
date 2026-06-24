package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("red_comment")
public class RedComment {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long siteId;
    private String content;
    private Integer rating;
    private String status;         // PENDING/APPROVED/REJECTED
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
}
