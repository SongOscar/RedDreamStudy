package com.example.controller;

import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.User;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/user")
public class UserController {

    @Autowired private UserService userService;

    @GetMapping("/page")
    public Result<?> page(PageQueryDTO dto) {
        return userService.pageQuery(dto);
    }

    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Long id) {
        return userService.getUserInfo(id);
    }

    @PutMapping
    public Result<?> update(@RequestBody User user) {
        return userService.updateUser(user);
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        return userService.deleteUser(id);
    }
}
