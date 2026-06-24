package com.example.controller;

import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedHistory;
import com.example.service.RedHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RedHistoryController {

    @Autowired private RedHistoryService historyService;

    @GetMapping("/public/history")
    public Result<?> publicPage(PageQueryDTO dto) {
        return historyService.pageQuery(dto);
    }

    @GetMapping("/public/history/{id}")
    public Result<?> getById(@PathVariable Long id) {
        return historyService.getById(id);
    }

    @GetMapping("/public/history/category/{category}")
    public Result<?> byCategory(@PathVariable String category,
                                @RequestParam(defaultValue = "10") Integer limit) {
        return historyService.getByCategory(category, limit);
    }

    @PostMapping("/admin/history")
    public Result<?> add(@RequestBody RedHistory history) {
        return historyService.add(history);
    }

    @PutMapping("/admin/history")
    public Result<?> update(@RequestBody RedHistory history) {
        return historyService.update(history);
    }

    @DeleteMapping("/admin/history/{id}")
    public Result<?> delete(@PathVariable Long id) {
        return historyService.delete(id);
    }
}
