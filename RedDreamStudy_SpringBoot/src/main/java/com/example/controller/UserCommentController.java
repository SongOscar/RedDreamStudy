package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedComment;
import com.example.mapper.RedCommentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class UserCommentController {

    @Autowired private RedCommentMapper commentMapper;
    @Autowired private JwtUtils jwtUtils;

    /** 发表评论 */
    @PostMapping("/my/comments")
    public Result<?> add(@RequestHeader("Authorization") String token,
                         @RequestBody RedComment comment) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        comment.setUserId(userId);
        comment.setStatus("PENDING");
        comment.setCreateTime(java.time.LocalDateTime.now());
        commentMapper.insert(comment);
        return Result.success("评论成功，等待审核");
    }

    /** 场馆评论列表（已审核通过的） */
    @GetMapping("/public/comments")
    public Result<?> listBySite(@RequestParam Long siteId, PageQueryDTO dto) {
        Page<RedComment> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedComment> qw = new LambdaQueryWrapper<>();
        qw.eq(RedComment::getSiteId, siteId)
          .eq(RedComment::getStatus, "APPROVED")
          .orderByDesc(RedComment::getCreateTime);
        Page<RedComment> result = commentMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>() {{
            put("total", result.getTotal());
            put("rows", result.getRecords());
        }});
    }

    /** 我的评论列表 */
    @GetMapping("/my/comments")
    public Result<?> myComments(@RequestHeader("Authorization") String token, PageQueryDTO dto) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        Page<RedComment> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedComment> qw = new LambdaQueryWrapper<>();
        qw.eq(RedComment::getUserId, userId)
          .orderByDesc(RedComment::getCreateTime);
        Page<RedComment> result = commentMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>() {{
            put("total", result.getTotal());
            put("rows", result.getRecords());
        }});
    }
}
