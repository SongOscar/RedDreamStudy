package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.SysConfig;

public interface SysConfigService extends IService<SysConfig> {
    Result<?> pageQuery(PageQueryDTO dto);
    Result<?> add(SysConfig config);
    Result<?> update(SysConfig config);
    Result<?> delete(Long id);
}
