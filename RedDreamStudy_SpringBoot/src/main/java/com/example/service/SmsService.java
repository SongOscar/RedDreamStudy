package com.example.service;

public interface SmsService {
    /** 发送注册验证码，返回生成的验证码（仅开发环境，生产环境应返回null） */
    String sendRegisterSms(String phone);

    /** 校验验证码 */
    boolean verifySmsCode(String phone, String code);

    /** 删除验证码缓存（注册成功后调用） */
    void removeSmsCode(String phone);
}
