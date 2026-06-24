package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedCheckin;
import com.example.mapper.RedCheckinMapper;
import com.example.mapper.RedCertificateMapper;
import com.example.entity.RedCertificate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/my")
public class RedCheckinController {

    @Autowired private RedCheckinMapper checkinMapper;
    @Autowired private RedCertificateMapper certMapper;
    @Autowired private JwtUtils jwtUtils;

    @PostMapping("/checkin")
    public Result<?> checkin(@RequestHeader("Authorization") String token,
                             @RequestBody RedCheckin checkin) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        checkin.setUserId(userId);
        checkinMapper.insert(checkin);
        // Generate certificate if 5+ stamps
        Long count = checkinMapper.selectCount(
            new LambdaQueryWrapper<RedCheckin>().eq(RedCheckin::getUserId, userId));
        Map<String, Object> result = new HashMap<>();
        result.put("checkin", checkin);
        if (count >= 5) {
            RedCertificate cert = certMapper.selectOne(
                new LambdaQueryWrapper<RedCertificate>().eq(RedCertificate::getUserId, userId));
            if (cert == null) {
                cert = new RedCertificate();
                cert.setUserId(userId);
                cert.setCertType("STUDY");
                cert.setCertNo("CERT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
                certMapper.insert(cert);
            }
            result.put("certificate", cert);
        }
        return Result.success("打卡成功", result);
    }

    @GetMapping("/checkins")
    public Result<?> myCheckins(@RequestHeader("Authorization") String token, PageQueryDTO dto) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        IPage<RedCheckin> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        IPage<RedCheckin> result = checkinMapper.selectPage(page,
            new LambdaQueryWrapper<RedCheckin>().eq(RedCheckin::getUserId, userId)
                .orderByDesc(RedCheckin::getCreateTime));
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }
}
