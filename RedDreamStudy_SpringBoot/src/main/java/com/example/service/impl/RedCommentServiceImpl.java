package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedComment;
import com.example.mapper.RedCommentMapper;
import com.example.service.RedCommentService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import java.util.HashMap;

@Service
public class RedCommentServiceImpl extends ServiceImpl<RedCommentMapper, RedComment> implements RedCommentService {

    @Override
    public Result<?> pageQuery(PageQueryDTO dto) {
        Page<RedComment> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedComment> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword()))
            qw.like(RedComment::getContent, dto.getKeyword());
        if (StringUtils.hasText(dto.getStatus()))
            qw.eq(RedComment::getStatus, dto.getStatus());
        qw.orderByDesc(RedComment::getCreateTime);
        Page<RedComment> result = page(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @Override
    public Result<?> audit(Long id, String status) {
        RedComment comment = new RedComment();
        comment.setId(id);
        comment.setStatus(status);
        updateById(comment);
        return Result.success("操作成功");
    }

    @Override
    public Result<?> delete(Long id) {
        removeById(id);
        return Result.success("删除成功");
    }
}
