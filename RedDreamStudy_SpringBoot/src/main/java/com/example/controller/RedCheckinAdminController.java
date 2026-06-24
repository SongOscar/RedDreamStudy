package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedCheckin;
import com.example.mapper.RedCheckinMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin/checkins")
public class RedCheckinAdminController {

    @Autowired
    private RedCheckinMapper checkinMapper;

    @GetMapping
    public Result<?> page(PageQueryDTO dto) {
        Page<RedCheckin> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedCheckin> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword())) {
            try {
                Long userId = Long.parseLong(dto.getKeyword());
                qw.eq(RedCheckin::getUserId, userId);
            } catch (NumberFormatException e) {
                qw.like(RedCheckin::getStampName, dto.getKeyword());
            }
        }
        qw.orderByDesc(RedCheckin::getCreateTime);
        Page<RedCheckin> result = checkinMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>() {{
            put("total", result.getTotal());
            put("rows", result.getRecords());
        }});
    }
}
