package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.common.Result;
import com.example.dto.*;
import com.example.entity.User;

public interface UserService extends IService<User> {
    Result<?> login(LoginDTO loginDTO);
    Result<?> register(RegisterDTO registerDTO);
    Result<?> wechatLogin(WechatLoginDTO dto);
    Result<?> getUserInfo(Long userId);
    Result<?> updateUser(User user);
    Result<?> pageQuery(PageQueryDTO dto);
    Result<?> deleteUser(Long id);
}
