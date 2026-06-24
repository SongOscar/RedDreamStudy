package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("red_site")
public class RedSite {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String siteName;
    private String category;       // 抗战/党史/乡村红色/革命旧址
    private BigDecimal ticketPrice;
    private String address;
    private String openTime;
    private Integer limitPeople;
    private String guideService;
    private Double longitude;
    private Double latitude;
    private String intro;
    private String coverImage;
    private Integer status;        // 1上架 0下架
    private Integer recommendWeight;
    private Integer viewCount;
    @TableLogic
    private Integer deleted;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
}
