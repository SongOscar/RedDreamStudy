package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("red_certificate")
public class RedCertificate {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String certType;       // STUDY/PARTY/VISIT
    private String certNo;
    private String certUrl;
    private LocalDateTime createTime;
}
