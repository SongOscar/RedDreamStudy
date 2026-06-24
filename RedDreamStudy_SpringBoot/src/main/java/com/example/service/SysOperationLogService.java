package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.entity.SysOperationLog;

public interface SysOperationLogService extends IService<SysOperationLog> {
    void log(Long userId, String username, String operation, String method, String params, String ip);
}
