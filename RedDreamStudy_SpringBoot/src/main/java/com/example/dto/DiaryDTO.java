package com.example.dto;

import lombok.Data;
import javax.validation.constraints.NotBlank;

@Data
public class DiaryDTO {
    @NotBlank(message = "内容不能为空")
    private String content;
    private Long siteId;
    private String images;
}
