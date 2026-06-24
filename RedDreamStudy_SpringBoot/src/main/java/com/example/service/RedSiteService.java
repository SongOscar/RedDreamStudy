package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.common.Result;
import com.example.dto.RedSiteQueryDTO;
import com.example.entity.RedSite;

public interface RedSiteService extends IService<RedSite> {
    Result<?> pageQuery(RedSiteQueryDTO dto);
    Result<?> getById(Long id);
    Result<?> add(RedSite site);
    Result<?> update(RedSite site);
    Result<?> updateStatus(Long id, Integer status);
    Result<?> delete(Long id);
    Result<?> getHotSites(Integer limit);
    String getHotSitesJson(Integer limit);
}
