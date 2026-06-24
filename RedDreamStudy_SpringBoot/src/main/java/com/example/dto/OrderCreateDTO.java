package com.example.dto;

import lombok.Data;
import javax.validation.constraints.NotNull;
import java.time.LocalDate;

@Data
public class OrderCreateDTO {
    @NotNull(message = "场馆不能为空")
    private Long siteId;
    @NotNull(message = "订单类型不能为空")
    private String orderType;
    @NotNull(message = "到访日期不能为空")
    private LocalDate visitDate;
    private String remark;
    private String payMethod;
}
