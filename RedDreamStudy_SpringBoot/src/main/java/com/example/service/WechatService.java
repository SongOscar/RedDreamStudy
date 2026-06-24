package com.example.service;

import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.config.WechatProperties;
import com.example.dto.WechatLoginDTO;
import com.example.entity.User;
import com.example.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class WechatService {

    @Autowired
    private WechatProperties wechatProperties;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private JwtUtils jwtUtils;

    private static final String CODE2SESSION_URL =
            "https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code";

    /**
     * 微信登录/注册（纯 openid 模式，不依赖手机号授权）
     * 流程：code → openid → 查找/创建用户 → 返回 JWT
     */
    public Result<?> wechatLogin(WechatLoginDTO dto) {
        // 1. code → openid + session_key
        JSONObject session = code2Session(dto.getCode());
        if (session == null || session.containsKey("errcode")) {
            int errcode = session != null ? session.getInt("errcode", -1) : -1;
            String errmsg = session != null ? session.getStr("errmsg", "微信接口调用失败") : "微信接口调用失败";
            return Result.error("微信登录失败: " + errmsg + " (errcode=" + errcode + ")");
        }

        String openid = session.getStr("openid");

        // 2. 用 openid 生成唯一 username，按 username 查找已有用户
        String username = "wx_" + openid.substring(0, Math.min(12, openid.length()));
        User user = userMapper.selectByUsername(username);

        // 3. 用户不存在则创建；存在（含逻辑删除）则恢复并更新
        if (user == null) {
            // 检查是否存在被逻辑删除的同名用户
            User deletedUser = userMapper.selectByUsernameRaw(username);
            if (deletedUser != null) {
                deletedUser.setNickname(getNickname(dto));
                deletedUser.setAvatar(getAvatar(dto));
                deletedUser.setLoginPort("MINI_PC");
                deletedUser.setDeleted(0);
                userMapper.updateById(deletedUser);
                user = deletedUser;
            } else {
                user = new User();
                user.setUsername(username);
                user.setPassword("");
                user.setNickname(getNickname(dto));
                user.setAvatar(getAvatar(dto));
                user.setIdentityType("PERSONAL");
                user.setLoginPort("MINI_PC");
                userMapper.insert(user);
                user = userMapper.selectByUsername(username);
            }
        } else {
            // 已有用户：更新昵称/头像（如果传了非默认值）和登录端口
            if (dto.getNickname() != null && !dto.getNickname().isEmpty() && !dto.getNickname().equals("微信用户")) {
                user.setNickname(dto.getNickname());
            }
            if (dto.getAvatarUrl() != null && !dto.getAvatarUrl().isEmpty()) {
                user.setAvatar(dto.getAvatarUrl());
            }
            user.setLoginPort("MINI_PC");
            userMapper.updateById(user);
        }

        // 4. 生成 JWT
        String token = jwtUtils.generateToken(user.getUsername(), user.getId(), user.getIdentityType());
        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("userId", user.getId());
        map.put("username", user.getUsername());
        map.put("role", user.getIdentityType());
        map.put("nickname", user.getNickname());
        return Result.success("登录成功", map);
    }

    /**
     * 取昵称：优先用前端传值，否则默认"微信用户"
     */
    private String getNickname(WechatLoginDTO dto) {
        return (dto.getNickname() != null && !dto.getNickname().isEmpty())
                ? dto.getNickname() : "微信用户";
    }

    /**
     * 取头像：优先用前端传值，否则 null
     */
    private String getAvatar(WechatLoginDTO dto) {
        return (dto.getAvatarUrl() != null && !dto.getAvatarUrl().isEmpty())
                ? dto.getAvatarUrl() : null;
    }

    /**
     * 调用微信 code2Session 接口
     */
    private JSONObject code2Session(String code) {
        String url = String.format(CODE2SESSION_URL, wechatProperties.getAppId(), wechatProperties.getSecret(), code);
        String resp = HttpUtil.get(url);
        return JSONUtil.parseObj(resp);
    }
}
