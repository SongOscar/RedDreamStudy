package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.UserRedBehavior;
import com.example.mapper.UserRedBehaviorMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin/user-behaviors")
public class UserRedBehaviorController {

    @Autowired
    private UserRedBehaviorMapper behaviorMapper;

    @GetMapping
    public Result<?> page(PageQueryDTO dto) {
        Page<UserRedBehavior> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<UserRedBehavior> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword())) {
            try {
                Long userId = Long.parseLong(dto.getKeyword());
                qw.eq(UserRedBehavior::getUserId, userId);
            } catch (NumberFormatException e) {
                qw.like(UserRedBehavior::getBehaviorType, dto.getKeyword());
            }
        }
        qw.orderByDesc(UserRedBehavior::getCreateTime);
        Page<UserRedBehavior> result = behaviorMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>() {{
            put("total", result.getTotal());
            put("rows", result.getRecords());
        }});
    }
}
