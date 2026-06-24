package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.UserRedCollect;
import com.example.mapper.UserRedCollectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin/user-collects")
public class UserRedCollectController {

    @Autowired
    private UserRedCollectMapper collectMapper;

    @GetMapping
    public Result<?> page(PageQueryDTO dto) {
        Page<UserRedCollect> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<UserRedCollect> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword())) {
            try {
                Long userId = Long.parseLong(dto.getKeyword());
                qw.eq(UserRedCollect::getUserId, userId);
            } catch (NumberFormatException e) {
                try {
                    Long siteId = Long.parseLong(dto.getKeyword());
                    qw.eq(UserRedCollect::getSiteId, siteId);
                } catch (NumberFormatException ignored) {
                }
            }
        }
        qw.orderByDesc(UserRedCollect::getCreateTime);
        Page<UserRedCollect> result = collectMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>() {{
            put("total", result.getTotal());
            put("rows", result.getRecords());
        }});
    }
}
