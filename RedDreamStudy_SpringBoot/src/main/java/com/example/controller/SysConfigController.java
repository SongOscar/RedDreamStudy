package com.example.controller;

import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.SysConfig;
import com.example.service.SysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/admin/sys-config")
public class SysConfigController {

    @Autowired private SysConfigService sysConfigService;

    @GetMapping
    public Result<?> page(PageQueryDTO dto) {
        return sysConfigService.pageQuery(dto);
    }

    @PostMapping
    public Result<?> add(@Valid @RequestBody SysConfig config) {
        return sysConfigService.add(config);
    }

    @PutMapping
    public Result<?> update(@Valid @RequestBody SysConfig config) {
        return sysConfigService.update(config);
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        return sysConfigService.delete(id);
    }
}
