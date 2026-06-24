package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("red_checkin")
public class RedCheckin {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private Long siteId;
    private Double longitude;
    private Double latitude;
    private String stampName;
    private LocalDateTime createTime;
}
