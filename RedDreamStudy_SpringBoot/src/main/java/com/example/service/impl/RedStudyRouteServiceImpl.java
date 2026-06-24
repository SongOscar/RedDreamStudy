package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedStudyRoute;
import com.example.mapper.RedStudyRouteMapper;
import com.example.service.RedStudyRouteService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.HashMap;

@Service
public class RedStudyRouteServiceImpl extends ServiceImpl<RedStudyRouteMapper, RedStudyRoute> implements RedStudyRouteService {

    @Override
    public Result<?> pageQuery(PageQueryDTO dto) {
        Page<RedStudyRoute> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedStudyRoute> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword()))
            qw.like(RedStudyRoute::getRouteName, dto.getKeyword());
        qw.orderByDesc(RedStudyRoute::getCreateTime);
        Page<RedStudyRoute> result = page(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @Override
    public Result<?> getById(Long id) {
        RedStudyRoute route = super.getById(id);
        if (route == null) return Result.error("线路不存在");
        return Result.success(route);
    }

    @Override
    public Result<?> add(RedStudyRoute route) {
        save(route);
        return Result.success("添加成功");
    }

    @Override
    public Result<?> update(RedStudyRoute route) {
        updateById(route);
        return Result.success("更新成功");
    }

    @Override
    public Result<?> delete(Long id) {
        removeById(id);
        return Result.success("删除成功");
    }
}
