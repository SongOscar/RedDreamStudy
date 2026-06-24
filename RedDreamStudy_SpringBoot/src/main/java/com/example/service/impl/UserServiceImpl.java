package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.dto.*;
import com.example.entity.User;
import com.example.mapper.UserMapper;
import com.example.service.SmsService;
import com.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.*;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    private SmsService smsService;

    @Override
    public Result<?> login(LoginDTO dto) {
        User user = baseMapper.selectByUsername(dto.getUsername());
        if (user == null) return Result.error("用户名或密码错误");
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword()))
            return Result.error("用户名或密码错误");
        String token = jwtUtils.generateToken(user.getUsername(), user.getId(), user.getIdentityType());
        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("userId", user.getId());
        map.put("username", user.getUsername());
        map.put("role", user.getIdentityType());
        map.put("nickname", user.getNickname());
        return Result.success("登录成功", map);
    }

    @Override
    public Result<?> register(RegisterDTO dto) {
        // 1. 检查激活账号
        User existUser = baseMapper.selectByUsername(dto.getUsername());
        if (existUser != null)
            return Result.error("用户名已存在");
        // 2. 检查手机号是否已注册
        if (baseMapper.selectByPhone(dto.getPhone()) != null)
            return Result.error("手机号已被注册");
        // 3. 校验短信验证码
        if (!smsService.verifySmsCode(dto.getPhone(), dto.getSmsCode()))
            return Result.error("验证码错误或已过期");
        // 4. 检查逻辑删除的同名账号，存在则激活并更新旧记录
        User deletedUser = baseMapper.selectByUsernameRaw(dto.getUsername());
        if (deletedUser != null) {
            deletedUser.setPassword(passwordEncoder.encode(dto.getPassword()));
            deletedUser.setPhone(dto.getPhone());
            deletedUser.setNickname(dto.getNickname() != null ? dto.getNickname() : dto.getUsername());
            deletedUser.setIdentityType(dto.getIdentityType() != null ? dto.getIdentityType() : "PERSONAL");
            deletedUser.setDeleted(0);
            updateById(deletedUser);
            try {
                smsService.removeSmsCode(dto.getPhone());
            } catch (Exception ignored) {
            }
            return Result.success("注册成功", null);
        }
        // 5. 新建用户
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setPhone(dto.getPhone());
        user.setNickname(dto.getNickname() != null ? dto.getNickname() : dto.getUsername());
        user.setIdentityType(dto.getIdentityType() != null ? dto.getIdentityType() : "PERSONAL");
        save(user);
        // 清除验证码缓存（失败不影响结果）
        try {
            smsService.removeSmsCode(dto.getPhone());
        } catch (Exception ignored) {
        }
        return Result.success("注册成功", null);
    }

    @Override
    public Result<?> getUserInfo(Long userId) {
        User user = getById(userId);
        if (user == null) return Result.error("用户不存在");
        user.setPassword(null);
        return Result.success(user);
    }

    @Override
    public Result<?> updateUser(User user) {
        if (user.getId() == null) return Result.error("参数错误");
        if (StringUtils.hasText(user.getPassword()))
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        updateById(user);
        return Result.success("更新成功");
    }

    @Override
    public Result<?> pageQuery(PageQueryDTO dto) {
        Page<User> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<User> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getKeyword()))
            qw.and(w -> w.like(User::getUsername, dto.getKeyword()).or().like(User::getPhone, dto.getKeyword()));
        qw.orderByDesc(User::getCreateTime);
        Page<User> result = page(page, qw);
        result.getRecords().forEach(u -> u.setPassword(null));
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @Override
    public Result<?> deleteUser(Long id) {
        removeById(id);
        return Result.success("删除成功");
    }
}
