package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedQuiz;
import com.example.mapper.RedQuizMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin/quiz/questions")
public class RedQuizAdminController {

    @Autowired
    private RedQuizMapper quizMapper;

    @GetMapping
    public Result<?> page(PageQueryDTO dto) {
        Page<RedQuiz> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedQuiz> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword()))
            qw.and(w -> w.like(RedQuiz::getQuestion, dto.getKeyword())
                    .or().like(RedQuiz::getCategory, dto.getKeyword()));
        if (StringUtils.hasText(dto.getStatus()))
            qw.eq(RedQuiz::getCategory, dto.getStatus());
        qw.orderByDesc(RedQuiz::getCreateTime);
        Page<RedQuiz> result = quizMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>() {{
            put("total", result.getTotal());
            put("rows", result.getRecords());
        }});
    }

    @PostMapping
    public Result<?> add(@RequestBody RedQuiz quiz) {
        quizMapper.insert(quiz);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<?> update(@RequestBody RedQuiz quiz) {
        quizMapper.updateById(quiz);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        quizMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
