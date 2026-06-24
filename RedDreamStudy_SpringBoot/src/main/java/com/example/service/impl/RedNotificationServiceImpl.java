package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedNotification;
import com.example.mapper.RedNotificationMapper;
import com.example.service.RedNotificationService;
import org.springframework.stereotype.Service;
import java.util.HashMap;

@Service
public class RedNotificationServiceImpl extends ServiceImpl<RedNotificationMapper, RedNotification> implements RedNotificationService {

    @Override
    public Result<?> pageQuery(PageQueryDTO dto) {
        Page<RedNotification> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedNotification> qw = new LambdaQueryWrapper<>();
        qw.orderByDesc(RedNotification::getCreateTime);
        Page<RedNotification> result = page(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @Override
    public Result<?> send(RedNotification notification) {
        save(notification);
        return Result.success("发送成功");
    }

    @Override
    public Result<?> read(Long id) {
        RedNotification notification = new RedNotification();
        notification.setId(id);
        notification.setIsRead(1);
        updateById(notification);
        return Result.success();
    }
}
