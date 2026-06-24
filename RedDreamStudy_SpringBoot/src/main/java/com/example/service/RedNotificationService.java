package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedNotification;

public interface RedNotificationService extends IService<RedNotification> {
    Result<?> pageQuery(PageQueryDTO dto);
    Result<?> send(RedNotification notification);
    Result<?> read(Long id);
}
