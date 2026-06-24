package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedCreative;
import com.example.mapper.RedCreativeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/public/creatives")
public class RedCreativeController {

    @Autowired private RedCreativeMapper creativeMapper;

    @GetMapping
    public Result<?> page(PageQueryDTO dto) {
        Page<RedCreative> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedCreative> qw = new LambdaQueryWrapper<>();
        qw.eq(RedCreative::getStatus, 1).orderByDesc(RedCreative::getCreateTime);
        Page<RedCreative> result = creativeMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }
}
