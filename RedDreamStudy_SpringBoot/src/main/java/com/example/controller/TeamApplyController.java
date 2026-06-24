package com.example.controller;

import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.dto.TeamApplyDTO;
import com.example.service.TeamApplyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
public class TeamApplyController {

    @Autowired private TeamApplyService teamApplyService;
    @Autowired private JwtUtils jwtUtils;

    @PostMapping("/public/team-apply")
    public Result<?> apply(@Valid @RequestBody TeamApplyDTO dto,
                           @RequestHeader(value = "Authorization", required = false) String token) {
        Long userId = null;
        if (token != null && token.startsWith("Bearer "))
            userId = jwtUtils.getUserId(token.substring(7));
        return teamApplyService.apply(dto, userId);
    }

    @GetMapping("/my/team-applies")
    public Result<?> myApplies(@RequestHeader("Authorization") String token, PageQueryDTO dto) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        return teamApplyService.getMyApplies(userId, dto);
    }

    @GetMapping("/admin/team-applies")
    public Result<?> adminPage(PageQueryDTO dto) {
        return teamApplyService.pageQuery(dto);
    }

    @PutMapping("/admin/team-applies/{id}/audit")
    public Result<?> audit(@PathVariable Long id, @RequestParam String status,
                           @RequestParam(required = false) String remark) {
        return teamApplyService.audit(id, status, remark);
    }
}
