package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedStudyRoute;

public interface RedStudyRouteService extends IService<RedStudyRoute> {
    Result<?> pageQuery(PageQueryDTO dto);
    Result<?> getById(Long id);
    Result<?> add(RedStudyRoute route);
    Result<?> update(RedStudyRoute route);
    Result<?> delete(Long id);
}
