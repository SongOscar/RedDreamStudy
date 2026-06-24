package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.entity.RedCertificate;
import com.example.mapper.RedCertificateMapper;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class CertificateController {

    @Autowired private RedCertificateMapper certMapper;
    @Autowired private JwtUtils jwtUtils;
    @Autowired private UserService userService;

    /** 我的证书列表 */
    @GetMapping("/api/my/certificates")
    public Result<?> myCertificates(@RequestHeader("Authorization") String token) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        List<RedCertificate> list = certMapper.selectList(
            new LambdaQueryWrapper<RedCertificate>()
                .eq(RedCertificate::getUserId, userId)
                .orderByDesc(RedCertificate::getCreateTime));
        return Result.success(list);
    }

    /** 获取用户信息（兼容Android端 /api/my/info） */
    @GetMapping("/api/my/info")
    public Result<?> myInfo(@RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) token = token.substring(7);
        Long userId = jwtUtils.getUserId(token);
        return userService.getUserInfo(userId);
    }
}
