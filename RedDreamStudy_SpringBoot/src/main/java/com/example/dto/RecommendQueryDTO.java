package com.example.dto;

import lombok.Data;

@Data
public class RecommendQueryDTO {
    private Long userId;
    private String identityType;
    private Double longitude;
    private Double latitude;
    private Integer limit = 10;
}
