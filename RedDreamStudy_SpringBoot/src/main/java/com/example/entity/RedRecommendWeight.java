package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("red_recommend_weight")
public class RedRecommendWeight {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long siteId;
    private Integer manualWeight;
    private Integer algoWeight;
    private Integer finalWeight;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
