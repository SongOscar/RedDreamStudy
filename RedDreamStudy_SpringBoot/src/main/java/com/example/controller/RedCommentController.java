package com.example.controller;

import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.service.RedCommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/comments")
public class RedCommentController {

    @Autowired private RedCommentService commentService;

    @GetMapping
    public Result<?> page(PageQueryDTO dto) {
        return commentService.pageQuery(dto);
    }

    @PutMapping("/{id}/audit")
    public Result<?> audit(@PathVariable Long id, @RequestParam String status) {
        return commentService.audit(id, status);
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        return commentService.delete(id);
    }
}
