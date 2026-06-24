package com.example.service;

import com.example.common.Result;
import com.example.dto.RecommendQueryDTO;

public interface RecommendService {
    Result<?> getPersonalRecommend(RecommendQueryDTO dto);
    Result<?> getHotRecommend(Integer limit);
    Result<?> getNearbySites(Double longitude, Double latitude, Integer limit);
    Result<?> getRouteRecommend(String routeType, Integer limit);
    void updateUserBehavior(Long userId, Long siteId, String behaviorType);
}
