package com.example.service.impl;

import com.example.service.SmsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
public class SmsServiceImpl implements SmsService {

    private static final Logger log = LoggerFactory.getLogger(SmsServiceImpl.class);
    private static final String SMS_PREFIX = "sms:register:";
    private static final long SMS_EXPIRE_MINUTES = 1;
    private static final int CODE_LENGTH = 6;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public String sendRegisterSms(String phone) {
        String code = generateCode();
        String key = SMS_PREFIX + phone;
        redisTemplate.opsForValue().set(key, code, SMS_EXPIRE_MINUTES, TimeUnit.MINUTES);

        // 控制台打印验证码（开发环境，免短信服务）
        log.info("========================================");
        log.info("  手机号: {}", phone);
        log.info("  验证码: {}", code);
        log.info("  有效期: {} 分钟", SMS_EXPIRE_MINUTES);
        log.info("========================================");

        return code;
    }

    @Override
    public boolean verifySmsCode(String phone, String code) {
        String key = SMS_PREFIX + phone;
        Object cachedCode = redisTemplate.opsForValue().get(key);
        if (cachedCode == null) return false;
        // Jackson2JsonRedisSerializer 存入的字符串带引号，需去引号后比较
        String cached = cachedCode.toString().replace("\"", "");
        return cached.equals(code);
    }

    @Override
    public void removeSmsCode(String phone) {
        String key = SMS_PREFIX + phone;
        redisTemplate.delete(key);
    }

    private String generateCode() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < CODE_LENGTH; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }
}
