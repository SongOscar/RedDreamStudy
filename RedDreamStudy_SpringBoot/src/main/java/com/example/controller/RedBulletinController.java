package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedBulletin;
import com.example.mapper.RedBulletinMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class RedBulletinController {

    @Autowired private RedBulletinMapper bulletinMapper;

    @GetMapping("/public/bulletins")
    public Result<?> publicPage(PageQueryDTO dto) {
        Page<RedBulletin> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedBulletin> qw = new LambdaQueryWrapper<>();
        qw.eq(RedBulletin::getStatus, 1).orderByDesc(RedBulletin::getCreateTime);
        Page<RedBulletin> result = bulletinMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @GetMapping("/admin/bulletins")
    public Result<?> adminPage(PageQueryDTO dto) {
        Page<RedBulletin> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedBulletin> qw = new LambdaQueryWrapper<>();
        qw.orderByDesc(RedBulletin::getCreateTime);
        Page<RedBulletin> result = bulletinMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @PostMapping("/admin/bulletins")
    public Result<?> add(@RequestBody RedBulletin bulletin) {
        bulletinMapper.insert(bulletin);
        return Result.success("发布成功");
    }
}
