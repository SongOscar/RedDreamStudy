package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.common.Result;
import com.example.dto.TeamApplyDTO;
import com.example.dto.PageQueryDTO;
import com.example.entity.TeamApply;

public interface TeamApplyService extends IService<TeamApply> {
    Result<?> apply(TeamApplyDTO dto, Long userId);
    Result<?> pageQuery(PageQueryDTO dto);
    Result<?> audit(Long id, String status, String remark);
    Result<?> getMyApplies(Long userId, PageQueryDTO dto);
}
