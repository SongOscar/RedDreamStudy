package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedRecommendWeight;
import com.example.mapper.RedRecommendWeightMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin/recommend-weights")
public class RedRecommendWeightController {

    @Autowired
    private RedRecommendWeightMapper weightMapper;

    @GetMapping
    public Result<?> page(PageQueryDTO dto) {
        Page<RedRecommendWeight> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedRecommendWeight> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword())) {
            try {
                Long siteId = Long.parseLong(dto.getKeyword());
                qw.eq(RedRecommendWeight::getSiteId, siteId);
            } catch (NumberFormatException e) {
                // keyword not numeric, ignore
            }
        }
        qw.orderByDesc(RedRecommendWeight::getFinalWeight);
        Page<RedRecommendWeight> result = weightMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>() {{
            put("total", result.getTotal());
            put("rows", result.getRecords());
        }});
    }

    @PostMapping
    public Result<?> add(@RequestBody RedRecommendWeight weight) {
        weight.setFinalWeight(
            (weight.getManualWeight() != null ? weight.getManualWeight() : 0)
            + (weight.getAlgoWeight() != null ? weight.getAlgoWeight() : 0)
        );
        weightMapper.insert(weight);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<?> update(@RequestBody RedRecommendWeight weight) {
        weight.setFinalWeight(
            (weight.getManualWeight() != null ? weight.getManualWeight() : 0)
            + (weight.getAlgoWeight() != null ? weight.getAlgoWeight() : 0)
        );
        weightMapper.updateById(weight);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        weightMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
