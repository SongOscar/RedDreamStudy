package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Result;
import com.example.common.SensitiveFilter;
import com.example.dto.DiaryDTO;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedDiary;
import com.example.mapper.RedDiaryMapper;
import com.example.service.RedDiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.*;

@Service
public class RedDiaryServiceImpl extends ServiceImpl<RedDiaryMapper, RedDiary> implements RedDiaryService {

    @Autowired
    private SensitiveFilter sensitiveFilter;

    @Override
    public Result<?> publish(DiaryDTO dto, Long userId) {
        if (sensitiveFilter.containsSensitive(dto.getContent()))
            return Result.error("内容包含敏感词，请修改后发布");
        RedDiary diary = new RedDiary();
        diary.setUserId(userId);
        diary.setSiteId(dto.getSiteId());
        diary.setContent(sensitiveFilter.filter(dto.getContent()));
        diary.setImages(dto.getImages());
        diary.setLikeCount(0);
        diary.setStatus("PENDING");
        save(diary);
        return Result.success("发布成功，等待审核");
    }

    @Override
    public Result<?> pageQuery(PageQueryDTO dto) {
        Page<RedDiary> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedDiary> qw = new LambdaQueryWrapper<>();
        qw.eq(RedDiary::getStatus, "APPROVED").orderByDesc(RedDiary::getCreateTime);
        Page<RedDiary> result = page(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @Override
    public Result<?> audit(Long id, String status) {
        RedDiary diary = new RedDiary();
        diary.setId(id);
        diary.setStatus(status);
        updateById(diary);
        return Result.success("审核完成");
    }

    @Override
    public Result<?> getMyDiaries(Long userId, PageQueryDTO dto) {
        Page<RedDiary> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedDiary> qw = new LambdaQueryWrapper<>();
        qw.eq(RedDiary::getUserId, userId).orderByDesc(RedDiary::getCreateTime);
        Page<RedDiary> result = page(page, qw);
        return Result.success(new HashMap<String, Object>() {{ put("total", result.getTotal()); put("rows", result.getRecords()); }});
    }

    @Override
    public Result<?> like(Long id) {
        RedDiary diary = getById(id);
        if (diary == null) return Result.error("内容不存在");
        diary.setLikeCount((diary.getLikeCount() != null ? diary.getLikeCount() : 0) + 1);
        updateById(diary);
        return Result.success("点赞成功");
    }
}
