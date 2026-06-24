package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("red_order")
public class RedOrder {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String orderNo;
    private Long userId;
    private Long siteId;
    private String orderType;      // TICKET/TEAM/CREATIVE
    private BigDecimal amount;
    private String payMethod;      // WECHAT/ALIPAY
    private String payStatus;      // UNPAID/PAID/REFUND
    private String verifyStatus;   // UNVERIFIED/VERIFIED
    private String refundStatus;
    private LocalDate visitDate;
    private String port;           // APP/MINI/PC
    private String remark;
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
