package com.example.controller;

import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.dto.DiaryDTO;
import com.example.dto.PageQueryDTO;
import com.example.service.RedDiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
public class RedDiaryController {

    @Autowired private RedDiaryService diaryService;
    @Autowired private JwtUtils jwtUtils;

    @PostMapping("/my/diaries")
    public Result<?> publish(@Valid @RequestBody DiaryDTO dto,
                             @RequestHeader("Authorization") String token) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        return diaryService.publish(dto, userId);
    }

    @GetMapping("/public/diaries")
    public Result<?> publicPage(PageQueryDTO dto) {
        return diaryService.pageQuery(dto);
    }

    @GetMapping("/my/diaries")
    public Result<?> myDiaries(@RequestHeader("Authorization") String token, PageQueryDTO dto) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        return diaryService.getMyDiaries(userId, dto);
    }

    @PostMapping("/public/diaries/{id}/like")
    public Result<?> like(@PathVariable Long id) {
        return diaryService.like(id);
    }

    @GetMapping("/admin/diaries")
    public Result<?> adminPage(PageQueryDTO dto) {
        return diaryService.pageQuery(dto);
    }

    @PutMapping("/admin/diaries/{id}/audit")
    public Result<?> audit(@PathVariable Long id, @RequestParam String status) {
        return diaryService.audit(id, status);
    }
}
