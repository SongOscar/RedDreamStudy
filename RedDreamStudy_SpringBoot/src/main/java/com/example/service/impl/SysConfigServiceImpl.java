package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.SysConfig;
import com.example.mapper.SysConfigMapper;
import com.example.service.SysConfigService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.HashMap;

@Service
public class SysConfigServiceImpl extends ServiceImpl<SysConfigMapper, SysConfig> implements SysConfigService {

    @Override
    public Result<?> pageQuery(PageQueryDTO dto) {
        Page<SysConfig> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<SysConfig> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword()))
            qw.like(SysConfig::getConfigKey, dto.getKeyword());
        qw.orderByDesc(SysConfig::getCreateTime);
        Page<SysConfig> result = page(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @Override
    public Result<?> add(SysConfig config) {
        save(config);
        return Result.success("添加成功");
    }

    @Override
    public Result<?> update(SysConfig config) {
        updateById(config);
        return Result.success("更新成功");
    }

    @Override
    public Result<?> delete(Long id) {
        removeById(id);
        return Result.success("删除成功");
    }
}
