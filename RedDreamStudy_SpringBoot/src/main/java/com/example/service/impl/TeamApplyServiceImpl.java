package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Result;
import com.example.dto.*;
import com.example.entity.TeamApply;
import com.example.mapper.TeamApplyMapper;
import com.example.service.TeamApplyService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.*;

@Service
public class TeamApplyServiceImpl extends ServiceImpl<TeamApplyMapper, TeamApply> implements TeamApplyService {

    @Override
    public Result<?> apply(TeamApplyDTO dto, Long userId) {
        TeamApply apply = new TeamApply();
        apply.setUnitName(dto.getUnitName());
        apply.setPeopleCount(dto.getPeopleCount());
        apply.setVisitDate(dto.getVisitDate());
        apply.setLeaderName(dto.getLeaderName());
        apply.setLeaderPhone(dto.getLeaderPhone());
        apply.setSiteId(dto.getSiteId());
        apply.setApplyType(dto.getApplyType());
        apply.setStatus("PENDING");
        apply.setVerifyCode(UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        save(apply);
        return Result.success("提交成功，等待审核");
    }

    @Override
    public Result<?> pageQuery(PageQueryDTO dto) {
        Page<TeamApply> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<TeamApply> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getStatus()))
            qw.eq(TeamApply::getStatus, dto.getStatus());
        if (StringUtils.hasText(dto.getKeyword()))
            qw.like(TeamApply::getUnitName, dto.getKeyword());
        qw.orderByDesc(TeamApply::getCreateTime);
        Page<TeamApply> result = page(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @Override
    public Result<?> audit(Long id, String status, String remark) {
        TeamApply apply = new TeamApply();
        apply.setId(id);
        apply.setStatus(status);
        updateById(apply);
        return Result.success("审核完成");
    }

    @Override
    public Result<?> getMyApplies(Long userId, PageQueryDTO dto) {
        Page<TeamApply> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<TeamApply> qw = new LambdaQueryWrapper<>();
        qw.orderByDesc(TeamApply::getCreateTime);
        Page<TeamApply> result = page(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }
}
