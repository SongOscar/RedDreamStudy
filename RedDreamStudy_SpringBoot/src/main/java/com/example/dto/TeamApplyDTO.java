package com.example.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
public class TeamApplyDTO {
    @NotBlank(message = "单位名称不能为空")
    private String unitName;
    @NotNull(message = "人数不能为空")
    private Integer peopleCount;
    @NotNull(message = "到访日期不能为空")
    private LocalDate visitDate;
    @NotBlank(message = "带队人不能为空")
    private String leaderName;
    @NotBlank(message = "带队人电话不能为空")
    private String leaderPhone;
    @NotNull(message = "场馆不能为空")
    private Long siteId;
    private String applyType;
}
