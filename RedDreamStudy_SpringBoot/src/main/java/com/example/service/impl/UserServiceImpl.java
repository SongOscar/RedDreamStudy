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
import cn.hutool.crypto.Mode;
import cn.hutool.crypto.Padding;
import cn.hutool.crypto.symmetric.AES;
import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.*;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtils jwtUtils;
    @Autowired
    private SmsService smsService;
    @Value("${wechat.miniapp.app-id}")
    private String appId;
    @Value("${wechat.miniapp.app-secret}")
    private String appSecret;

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

    @Override
    public Result<?> wechatLogin(WechatLoginDTO dto) {
        // 1. 用 code 换取 openId 和 sessionKey
        String url = String.format(
            "https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code",
            appId, appSecret, dto.getCode());
        String respStr = HttpUtil.get(url);
        JSONObject wxResp = JSON.parseObject(respStr);
        if (wxResp.containsKey("errcode") && wxResp.getInteger("errcode") != 0) {
            return Result.error("微信登录失败: " + wxResp.getString("errmsg"));
        }
        String openId = wxResp.getString("openid");
        String sessionKey = wxResp.getString("session_key");

        // 2. 解密手机号
        String phone = null;
        if (StringUtils.hasText(dto.getEncryptedData()) && StringUtils.hasText(dto.getIv())) {
            try {
                phone = decryptPhone(dto.getEncryptedData(), sessionKey, dto.getIv());
            } catch (Exception e) {
                return Result.error("手机号解密失败");
            }
        }

        // 3. 按手机号查找或创建用户
        User user = null;
        if (StringUtils.hasText(phone)) {
            user = baseMapper.selectByPhone(phone);
        }
        if (user == null) {
            user = new User();
            user.setUsername(phone != null ? phone : ("wx_" + openId.substring(0, Math.min(16, openId.length()))));
            user.setPassword("");
            user.setPhone(phone);
            user.setNickname("微信用户");
            user.setIdentityType("PERSONAL");
            user.setLoginPort("MINI_PC");
            save(user);
        }

        // 4. 生成 JWT 并返回
        String token = jwtUtils.generateToken(user.getUsername(), user.getId(), user.getIdentityType());
        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("userId", user.getId());
        map.put("username", user.getUsername());
        map.put("role", user.getIdentityType());
        map.put("nickname", user.getNickname());
        return Result.success("登录成功", map);
    }

    /** 微信加密数据解密：AES-128-CBC */
    private String decryptPhone(String encryptedData, String sessionKey, String iv) {
        byte[] keyBytes = Base64.getDecoder().decode(sessionKey);
        byte[] ivBytes = Base64.getDecoder().decode(iv);
        AES aes = new AES(Mode.CBC, Padding.PKCS5Padding, keyBytes, ivBytes);
        byte[] decrypted = aes.decrypt(Base64.getDecoder().decode(encryptedData));
        String json = new String(decrypted, StandardCharsets.UTF_8);
        JSONObject obj = JSON.parseObject(json);
        return obj.getString("phoneNumber");
    }
}
