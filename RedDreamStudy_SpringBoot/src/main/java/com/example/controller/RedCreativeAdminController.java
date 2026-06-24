package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedCreative;
import com.example.mapper.RedCreativeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin/creatives")
public class RedCreativeAdminController {

    @Autowired
    private RedCreativeMapper creativeMapper;

    @GetMapping
    public Result<?> page(PageQueryDTO dto) {
        Page<RedCreative> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedCreative> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword()))
            qw.and(w -> w.like(RedCreative::getProductName, dto.getKeyword())
                    .or().like(RedCreative::getCategory, dto.getKeyword()));
        if (StringUtils.hasText(dto.getStatus()))
            qw.eq(RedCreative::getStatus, Integer.parseInt(dto.getStatus()));
        qw.orderByDesc(RedCreative::getCreateTime);
        Page<RedCreative> result = creativeMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>() {{
            put("total", result.getTotal());
            put("rows", result.getRecords());
        }});
    }

    @PostMapping
    public Result<?> add(@RequestBody RedCreative creative) {
        creativeMapper.insert(creative);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<?> update(@RequestBody RedCreative creative) {
        creativeMapper.updateById(creative);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        creativeMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
