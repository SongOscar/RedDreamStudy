package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedHistory;
import com.example.mapper.RedHistoryMapper;
import com.example.service.RedHistoryService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.*;

@Service
public class RedHistoryServiceImpl extends ServiceImpl<RedHistoryMapper, RedHistory> implements RedHistoryService {

    @Override
    public Result<?> pageQuery(PageQueryDTO dto) {
        Page<RedHistory> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedHistory> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword()))
            qw.like(RedHistory::getTitle, dto.getKeyword());
        qw.orderByDesc(RedHistory::getCreateTime);
        Page<RedHistory> result = page(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @Override
    public Result<?> getById(Long id) {
        RedHistory history = super.getById(id);
        if (history == null) return Result.error("内容不存在");
        history.setViewCount((history.getViewCount() != null ? history.getViewCount() : 0) + 1);
        updateById(history);
        return Result.success(history);
    }

    @Override
    public Result<?> add(RedHistory history) {
        save(history);
        return Result.success("添加成功");
    }

    @Override
    public Result<?> update(RedHistory history) {
        updateById(history);
        return Result.success("更新成功");
    }

    @Override
    public Result<?> delete(Long id) {
        removeById(id);
        return Result.success("删除成功");
    }

    @Override
    public Result<?> getByCategory(String category, Integer limit) {
        List<RedHistory> list = list(new LambdaQueryWrapper<RedHistory>()
            .eq(RedHistory::getCategory, category)
            .orderByDesc(RedHistory::getCreateTime)
            .last("LIMIT " + (limit != null ? limit : 10)));
        return Result.success(list);
    }
}
