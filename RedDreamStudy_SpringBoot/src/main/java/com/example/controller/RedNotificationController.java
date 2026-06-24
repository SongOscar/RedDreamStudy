package com.example.controller;

import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedNotification;
import com.example.service.RedNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RedNotificationController {

    @Autowired private RedNotificationService notificationService;

    @GetMapping("/my/notifications")
    public Result<?> myList(PageQueryDTO dto) {
        return notificationService.pageQuery(dto);
    }

    @PutMapping("/my/notifications/{id}/read")
    public Result<?> read(@PathVariable Long id) {
        return notificationService.read(id);
    }

    @PostMapping("/admin/notifications")
    public Result<?> send(@RequestBody RedNotification notification) {
        return notificationService.send(notification);
    }

    @GetMapping("/admin/notifications")
    public Result<?> adminPage(PageQueryDTO dto) {
        return notificationService.pageQuery(dto);
    }
}
