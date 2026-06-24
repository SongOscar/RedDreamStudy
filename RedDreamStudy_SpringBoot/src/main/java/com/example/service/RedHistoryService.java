package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedHistory;

public interface RedHistoryService extends IService<RedHistory> {
    Result<?> pageQuery(PageQueryDTO dto);
    Result<?> getById(Long id);
    Result<?> add(RedHistory history);
    Result<?> update(RedHistory history);
    Result<?> delete(Long id);
    Result<?> getByCategory(String category, Integer limit);
}
