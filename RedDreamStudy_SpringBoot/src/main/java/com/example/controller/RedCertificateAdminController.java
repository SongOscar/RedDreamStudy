package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedCertificate;
import com.example.mapper.RedCertificateMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/admin/certificates")
public class RedCertificateAdminController {

    @Autowired
    private RedCertificateMapper certificateMapper;

    @GetMapping
    public Result<?> page(PageQueryDTO dto) {
        Page<RedCertificate> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedCertificate> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword()))
            qw.and(w -> w.like(RedCertificate::getCertNo, dto.getKeyword())
                    .or().like(RedCertificate::getCertType, dto.getKeyword()));
        qw.orderByDesc(RedCertificate::getCreateTime);
        Page<RedCertificate> result = certificateMapper.selectPage(page, qw);
        return Result.success(new HashMap<String, Object>() {{
            put("total", result.getTotal());
            put("rows", result.getRecords());
        }});
    }

    @PostMapping
    public Result<?> add(@RequestBody RedCertificate cert) {
        certificateMapper.insert(cert);
        return Result.success("添加成功");
    }

    @PutMapping
    public Result<?> update(@RequestBody RedCertificate cert) {
        certificateMapper.updateById(cert);
        return Result.success("更新成功");
    }

    @DeleteMapping("/{id}")
    public Result<?> delete(@PathVariable Long id) {
        certificateMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
