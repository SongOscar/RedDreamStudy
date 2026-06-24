package com.example.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.entity.SysOperationLog;
import com.example.mapper.SysOperationLogMapper;
import com.example.service.SysOperationLogService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class SysOperationLogServiceImpl extends ServiceImpl<SysOperationLogMapper, SysOperationLog>
        implements SysOperationLogService {

    @Override
    public void log(Long userId, String username, String operation, String method, String params, String ip) {
        SysOperationLog log = new SysOperationLog();
        log.setUserId(userId);
        log.setUsername(username);
        log.setOperation(operation);
        log.setMethod(method);
        log.setParams(params);
        log.setIp(ip);
        log.setCreateTime(LocalDateTime.now());
        save(log);
    }
}
