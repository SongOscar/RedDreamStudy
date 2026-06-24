package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("red_history")
public class RedHistory {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String category;       // 革命故事/党史知识点/纪念日
    private String content;
    private String coverImage;
    private LocalDate memorialDate;
    private Integer viewCount;
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
