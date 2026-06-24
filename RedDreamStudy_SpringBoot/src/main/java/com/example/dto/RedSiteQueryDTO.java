package com.example.dto;

import lombok.Data;

@Data
public class RedSiteQueryDTO {
    private String siteName;
    private String category;
    private String keyword;
    private Integer status;
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
