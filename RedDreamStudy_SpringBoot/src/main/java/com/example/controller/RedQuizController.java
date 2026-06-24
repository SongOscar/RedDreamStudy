package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.entity.RedQuiz;
import com.example.mapper.RedQuizMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/public/quiz")
public class RedQuizController {

    @Autowired private RedQuizMapper quizMapper;
    @Autowired private JwtUtils jwtUtils;

    @GetMapping("/questions")
    public Result<?> getQuestions(@RequestParam(defaultValue = "10") Integer count,
                                  @RequestParam(required = false) String category) {
        LambdaQueryWrapper<RedQuiz> qw = new LambdaQueryWrapper<>();
        if (category != null && !category.isEmpty())
            qw.eq(RedQuiz::getCategory, category);
        qw.last("ORDER BY RAND() LIMIT " + count);
        List<RedQuiz> list = quizMapper.selectList(qw);
        list.forEach(q -> q.setAnswer(null)); // hide answers
        return Result.success(list);
    }

    @PostMapping("/submit")
    public Result<?> submit(@RequestHeader("Authorization") String token,
                            @RequestBody Map<Long, String> answers) {
        int correct = 0;
        for (Map.Entry<Long, String> entry : answers.entrySet()) {
            RedQuiz quiz = quizMapper.selectById(entry.getKey());
            if (quiz != null && quiz.getAnswer().equalsIgnoreCase(entry.getValue()))
                correct++;
        }
        final int finalCorrect = correct;
        final int total = answers.size();
        return Result.success(new HashMap<String, Object>(){{
            put("correct", finalCorrect);
            put("total", total);
            put("score", Math.round((float) finalCorrect / total * 100));
        }});
    }
}
