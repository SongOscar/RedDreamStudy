package com.example.controller;

import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.dto.LoginDTO;
import com.example.dto.RegisterDTO;
import com.example.dto.SmsSendDTO;
import com.example.dto.WechatLoginDTO;
import com.example.service.SmsService;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired private UserService userService;
    @Autowired private SmsService smsService;
    @Autowired private JwtUtils jwtUtils;

    @PostMapping("/login")
    public Result<?> login(@Valid @RequestBody LoginDTO dto) {
        return userService.login(dto);
    }

    @PostMapping("/register")
    public Result<?> register(@Valid @RequestBody RegisterDTO dto) {
        return userService.register(dto);
    }

    @PostMapping("/sms/register")
    public Result<?> sendRegisterSms(@Valid @RequestBody SmsSendDTO dto) {
        String code = smsService.sendRegisterSms(dto.getPhone());
        return Result.success("验证码已发送");
    }

    @PostMapping("/wechat-login")
    public Result<?> wechatLogin(@Valid @RequestBody WechatLoginDTO dto) {
        return userService.wechatLogin(dto);
    }

    @GetMapping("/userInfo")
    public Result<?> userInfo(@RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer ")) token = token.substring(7);
        Long userId = jwtUtils.getUserId(token);
        return userService.getUserInfo(userId);
    }
}
