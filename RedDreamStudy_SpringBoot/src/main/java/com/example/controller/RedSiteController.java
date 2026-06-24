package com.example.controller;

import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.dto.RedSiteQueryDTO;
import com.example.entity.RedSite;
import com.example.service.RedSiteService;
import com.example.service.RecommendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class RedSiteController {

    @Autowired private RedSiteService redSiteService;
    @Autowired private RecommendService recommendService;
    @Autowired private JwtUtils jwtUtils;

    // Public
    @GetMapping("/public/sites")
    public Result<?> publicPage(RedSiteQueryDTO dto) {
        if (dto.getStatus() == null) dto.setStatus(1);
        return redSiteService.pageQuery(dto);
    }

    @GetMapping("/public/sites/{id}")
    public Result<?> publicGetById(@PathVariable Long id, @RequestHeader(value = "Authorization", required = false) String token) {
        if (token != null && token.startsWith("Bearer ")) {
            Long userId = jwtUtils.getUserId(token.substring(7));
            recommendService.updateUserBehavior(userId, id, "VIEW");
        }
        return redSiteService.getById(id);
    }

    @GetMapping(value = "/public/hot-sites", produces = "application/json;charset=UTF-8")
    @ResponseBody
    public String hotSites(@RequestParam(defaultValue = "6") Integer limit) {
        return redSiteService.getHotSitesJson(limit);
    }

    // Recommend
    @PostMapping("/public/recommend/personal")
    public Result<?> personalRecommend(@RequestBody com.example.dto.RecommendQueryDTO dto,
        @RequestHeader(value = "Authorization", required = false) String token) {
        if (token != null && token.startsWith("Bearer ")) {
            dto.setUserId(jwtUtils.getUserId(token.substring(7)));
            dto.setIdentityType(jwtUtils.getRole(token.substring(7)));
        }
        return recommendService.getPersonalRecommend(dto);
    }

    @GetMapping("/public/recommend/nearby")
    public Result<?> nearby(@RequestParam Double longitude, @RequestParam Double latitude,
                            @RequestParam(defaultValue = "10") Integer limit) {
        return recommendService.getNearbySites(longitude, latitude, limit);
    }

    @GetMapping("/public/recommend/routes")
    public Result<?> routes(@RequestParam String routeType, @RequestParam(defaultValue = "5") Integer limit) {
        return recommendService.getRouteRecommend(routeType, limit);
    }

    // Admin
    @GetMapping("/admin/sites")
    public Result<?> adminPage(RedSiteQueryDTO dto) {
        return redSiteService.pageQuery(dto);
    }

    @PostMapping("/admin/sites")
    public Result<?> add(@RequestBody RedSite site) {
        return redSiteService.add(site);
    }

    @PutMapping("/admin/sites")
    public Result<?> update(@RequestBody RedSite site) {
        return redSiteService.update(site);
    }

    @PutMapping("/admin/sites/{id}/status")
    public Result<?> updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        return redSiteService.updateStatus(id, status);
    }

    @DeleteMapping("/admin/sites/{id}")
    public Result<?> delete(@PathVariable Long id) {
        return redSiteService.delete(id);
    }
}
