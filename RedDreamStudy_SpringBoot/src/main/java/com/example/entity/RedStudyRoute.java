package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("red_study_route")
public class RedStudyRoute {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String routeName;
    private String routeType;      // STUDY/PARTY/PERSONAL
    private String siteIds;
    private Integer days;
    private String description;
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
