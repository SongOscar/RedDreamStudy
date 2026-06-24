package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Result;
import com.example.dto.RedSiteQueryDTO;
import com.example.entity.RedSite;
import com.example.mapper.RedSiteMapper;
import com.example.service.RedSiteService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.TimeUnit;

@Service
public class RedSiteServiceImpl extends ServiceImpl<RedSiteMapper, RedSite> implements RedSiteService {

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public Result<?> pageQuery(RedSiteQueryDTO dto) {
        Page<RedSite> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedSite> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getSiteName()))
            qw.like(RedSite::getSiteName, dto.getSiteName());
        if (StringUtils.hasText(dto.getCategory()))
            qw.eq(RedSite::getCategory, dto.getCategory());
        if (dto.getStatus() != null)
            qw.eq(RedSite::getStatus, dto.getStatus());
        qw.orderByDesc(RedSite::getRecommendWeight).orderByDesc(RedSite::getCreateTime);
        Page<RedSite> result = page(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @Override
    public Result<?> getById(Long id) {
        RedSite site = super.getById(id);
        if (site == null) return Result.error("场馆不存在");
        site.setViewCount(site.getViewCount() != null ? site.getViewCount() + 1 : 1);
        updateById(site);
        return Result.success(site);
    }

    @Override
    public Result<?> add(RedSite site) {
        save(site);
        redisTemplate.delete("hot_sites");
        return Result.success("添加成功");
    }

    @Override
    public Result<?> update(RedSite site) {
        updateById(site);
        redisTemplate.delete("hot_sites");
        return Result.success("更新成功");
    }

    @Override
    public Result<?> updateStatus(Long id, Integer status) {
        RedSite site = new RedSite();
        site.setId(id);
        site.setStatus(status);
        updateById(site);
        return Result.success("状态更新成功");
    }

    @Override
    public Result<?> delete(Long id) {
        removeById(id);
        redisTemplate.delete("hot_sites");
        return Result.success("删除成功");
    }

    @Override
    public Result<?> getHotSites(Integer limit) {
        LambdaQueryWrapper<RedSite> qw = new LambdaQueryWrapper<>();
        qw.eq(RedSite::getStatus, 1).orderByDesc(RedSite::getRecommendWeight).last("LIMIT " + limit);
        List<RedSite> list = list(qw);
        // FastJSON bypass Jackson LocalDateTime serialization issue
        String json = com.alibaba.fastjson2.JSON.toJSONString(list);
        return Result.success(com.alibaba.fastjson2.JSON.parse(json));
    }

    @Override
    public String getHotSitesJson(Integer limit) {
        LambdaQueryWrapper<RedSite> qw = new LambdaQueryWrapper<>();
        qw.eq(RedSite::getStatus, 1).orderByDesc(RedSite::getRecommendWeight).last("LIMIT " + limit);
        List<RedSite> list = list(qw);
        return "{\"code\":200,\"message\":\"操作成功\",\"data\":" +
                com.alibaba.fastjson2.JSON.toJSONString(list) + "}";
    }
}
