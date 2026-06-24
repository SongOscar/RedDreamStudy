package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.common.Result;
import com.example.entity.RedCheckin;
import com.example.entity.RedOrder;
import com.example.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;

@RestController
@RequestMapping("/api/admin/stats")
public class StatsController {

    @Autowired private UserMapper userMapper;
    @Autowired private RedSiteMapper siteMapper;
    @Autowired private RedOrderMapper orderMapper;
    @Autowired private TeamApplyMapper applyMapper;
    @Autowired private RedDiaryMapper diaryMapper;
    @Autowired private RedCertificateMapper certificateMapper;
    @Autowired private RedCheckinMapper checkinMapper;
    @Autowired private RedCommentMapper commentMapper;
    @Autowired private RedCreativeMapper creativeMapper;
    @Autowired private RedQuizMapper quizMapper;
    @Autowired private RedStudyRouteMapper routeMapper;
    @Autowired private RedNotificationMapper notificationMapper;
    @Autowired private RedBannerMapper bannerMapper;
    @Autowired private RedBulletinMapper bulletinMapper;

    @GetMapping("/dashboard")
    public Result<?> dashboard() {
        Map<String, Object> data = new LinkedHashMap<>();

        // 基础统计
        data.put("userCount", userMapper.selectCount(null));
        data.put("siteCount", siteMapper.selectCount(null));
        data.put("orderCount", orderMapper.selectCount(null));
        data.put("applyCount", applyMapper.selectCount(null));
        data.put("diaryCount", diaryMapper.selectCount(null));

        // 扩展统计
        data.put("certificateCount", certificateMapper.selectCount(null));
        data.put("checkinCount", checkinMapper.selectCount(null));
        data.put("commentCount", commentMapper.selectCount(null));
        data.put("creativeCount", creativeMapper.selectCount(null));
        data.put("quizCount", quizMapper.selectCount(null));
        data.put("routeCount", routeMapper.selectCount(null));
        data.put("notificationCount", notificationMapper.selectCount(null));
        data.put("bannerCount", bannerMapper.selectCount(null));
        data.put("bulletinCount", bulletinMapper.selectCount(null));

        // 今日统计
        LocalDateTime todayStart = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        data.put("todayOrders",
            orderMapper.selectCount(new LambdaQueryWrapper<RedOrder>()
                .ge(RedOrder::getCreateTime, todayStart)));
        data.put("todayCheckins",
            checkinMapper.selectCount(new LambdaQueryWrapper<RedCheckin>()
                .ge(RedCheckin::getCreateTime, todayStart)));

        // 订单总金额
        List<RedOrder> orders = orderMapper.selectList(null);
        BigDecimal totalAmount = orders.stream()
            .map(o -> o.getAmount() != null ? o.getAmount() : BigDecimal.ZERO)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        data.put("totalRevenue", totalAmount);

        return Result.success(data);
    }
}
