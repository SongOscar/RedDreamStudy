package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.UserRedCollect;
import com.example.mapper.UserRedCollectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/my")
public class UserCollectController {

    @Autowired private UserRedCollectMapper collectMapper;
    @Autowired private JwtUtils jwtUtils;

    /** 收藏场馆 */
    @PostMapping("/collects")
    public Result<?> collect(@RequestHeader("Authorization") String token,
                             @RequestBody Map<String, Long> body) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        Long siteId = body.get("siteId");
        // 检查是否已收藏
        Long count = collectMapper.selectCount(
            new LambdaQueryWrapper<UserRedCollect>()
                .eq(UserRedCollect::getUserId, userId)
                .eq(UserRedCollect::getSiteId, siteId));
        if (count > 0) {
            return Result.success("已收藏");
        }
        UserRedCollect collect = new UserRedCollect();
        collect.setUserId(userId);
        collect.setSiteId(siteId);
        collect.setCreateTime(java.time.LocalDateTime.now());
        collectMapper.insert(collect);
        return Result.success("收藏成功");
    }

    /** 取消收藏 */
    @DeleteMapping("/collects/{id}")
    public Result<?> cancel(@RequestHeader("Authorization") String token,
                            @PathVariable Long id) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        UserRedCollect collect = collectMapper.selectById(id);
        if (collect == null || !collect.getUserId().equals(userId)) {
            return Result.error("无权操作");
        }
        collectMapper.deleteById(id);
        return Result.success("已取消收藏");
    }

    /** 我的收藏列表 */
    @GetMapping("/collects")
    public Result<?> myCollects(@RequestHeader("Authorization") String token, PageQueryDTO dto) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        Page<UserRedCollect> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<UserRedCollect> qw = new LambdaQueryWrapper<>();
        qw.eq(UserRedCollect::getUserId, userId)
          .orderByDesc(UserRedCollect::getCreateTime);
        Page<UserRedCollect> result = collectMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>() {{
            put("total", result.getTotal());
            put("rows", result.getRecords());
        }});
    }

    /** 检查是否已收藏 */
    @GetMapping("/collects/check")
    public Result<?> check(@RequestHeader("Authorization") String token,
                           @RequestParam Long siteId) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        UserRedCollect collect = collectMapper.selectOne(
            new LambdaQueryWrapper<UserRedCollect>()
                .eq(UserRedCollect::getUserId, userId)
                .eq(UserRedCollect::getSiteId, siteId));
        Map<String, Object> result = new HashMap<>();
        result.put("collected", collect != null);
        if (collect != null) result.put("collectId", collect.getId());
        return Result.success(result);
    }
}
