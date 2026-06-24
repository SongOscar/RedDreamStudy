package com.example.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("team_apply")
public class TeamApply {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String unitName;
    private Integer peopleCount;
    private LocalDate visitDate;
    private String leaderName;
    private String leaderPhone;
    private Long siteId;
    private String applyType;      // STUDY/PARTY
    private String status;         // PENDING/APPROVED/REJECTED
    private String verifyCode;
    private String qualificationFile;
    private String remark;            // 备注
    @TableLogic
    private Integer deleted;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
