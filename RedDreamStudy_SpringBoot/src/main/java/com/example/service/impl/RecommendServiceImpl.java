package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.common.Result;
import com.example.dto.RecommendQueryDTO;
import com.example.entity.*;
import com.example.mapper.*;
import com.example.service.RecommendService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RecommendServiceImpl implements RecommendService {

    @Resource private RedSiteMapper redSiteMapper;
    @Resource private UserRedBehaviorMapper behaviorMapper;
    @Resource private UserRedCollectMapper collectMapper;
    @Resource private RedStudyRouteMapper routeMapper;
    @Resource private RedRecommendWeightMapper weightMapper;

    @Override
    public Result<?> getPersonalRecommend(RecommendQueryDTO dto) {
        List<RedSite> allSites = redSiteMapper.selectList(
            new LambdaQueryWrapper<RedSite>().eq(RedSite::getStatus, 1));
        if (dto.getUserId() != null) {
            List<UserRedBehavior> behaviors = behaviorMapper.selectList(
                new LambdaQueryWrapper<UserRedBehavior>().eq(UserRedBehavior::getUserId, dto.getUserId()));
            // Collaborative filtering: find sites based on user behavior
            if (!behaviors.isEmpty()) {
                Set<Long> visitedIds = behaviors.stream().map(UserRedBehavior::getSiteId).collect(Collectors.toSet());
                List<RedSite> recommended = allSites.stream()
                    .filter(s -> !visitedIds.contains(s.getId()))
                    .sorted((a, b) -> {
                        Integer wa = a.getRecommendWeight() != null ? a.getRecommendWeight() : 0;
                        Integer wb = b.getRecommendWeight() != null ? b.getRecommendWeight() : 0;
                        // Add identity-based weighting
                        if ("STUDY".equals(dto.getIdentityType()) && "革命旧址".equals(a.getCategory())) wa += 10;
                        if ("PARTY".equals(dto.getIdentityType()) && "党史".equals(a.getCategory())) wa += 10;
                        return wb.compareTo(wa);
                    })
                    .limit(dto.getLimit() != null ? dto.getLimit() : 10)
                    .collect(Collectors.toList());
                return Result.success(recommended);
            }
        }
        // Fallback: top weighted sites
        List<RedSite> hot = allSites.stream()
            .sorted((a, b) -> {
                int wa = a.getRecommendWeight() != null ? a.getRecommendWeight() : 0;
                int wb = b.getRecommendWeight() != null ? b.getRecommendWeight() : 0;
                return wb - wa;
            })
            .limit(dto.getLimit() != null ? dto.getLimit() : 10)
            .collect(Collectors.toList());
        return Result.success(hot);
    }

    @Override
    public Result<?> getHotRecommend(Integer limit) {
        List<RedSite> list = redSiteMapper.selectList(
            new LambdaQueryWrapper<RedSite>().eq(RedSite::getStatus, 1)
                .orderByDesc(RedSite::getRecommendWeight).last("LIMIT " + limit));
        return Result.success(list);
    }

    @Override
    public Result<?> getNearbySites(Double longitude, Double latitude, Integer limit) {
        if (longitude == null || latitude == null) return Result.error("请提供位置信息");
        List<RedSite> all = redSiteMapper.selectList(
            new LambdaQueryWrapper<RedSite>().eq(RedSite::getStatus, 1));
        List<RedSite> sorted = all.stream().sorted((a, b) -> {
            double da = distance(latitude, longitude, a.getLatitude(), a.getLongitude());
            double db = distance(latitude, longitude, b.getLatitude(), b.getLongitude());
            return Double.compare(da, db);
        }).limit(limit != null ? limit : 10).collect(Collectors.toList());
        return Result.success(sorted);
    }

    @Override
    public Result<?> getRouteRecommend(String routeType, Integer limit) {
        List<RedStudyRoute> routes = routeMapper.selectList(
            new LambdaQueryWrapper<RedStudyRoute>().eq(RedStudyRoute::getRouteType, routeType)
                .last("LIMIT " + (limit != null ? limit : 5)));
        return Result.success(routes);
    }

    @Override
    public void updateUserBehavior(Long userId, Long siteId, String behaviorType) {
        UserRedBehavior behavior = new UserRedBehavior();
        behavior.setUserId(userId);
        behavior.setSiteId(siteId);
        behavior.setBehaviorType(behaviorType);
        behavior.setScore(1);
        behavior.setCreateTime(LocalDateTime.now());
        behaviorMapper.insert(behavior);
    }

    private double distance(double lat1, double lon1, Double lat2, Double lon2) {
        if (lat2 == null || lon2 == null) return Double.MAX_VALUE;
        double R = 6371.0;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                   Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                   Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }
}
