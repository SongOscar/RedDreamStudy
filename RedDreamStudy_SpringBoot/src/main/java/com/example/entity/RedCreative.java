package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("red_creative")
public class RedCreative {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String productName;
    private String category;
    private BigDecimal price;
    private Integer stock;
    private String image;
    private String description;
    private Integer status;
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
