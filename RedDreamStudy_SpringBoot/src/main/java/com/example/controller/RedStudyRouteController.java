package com.example.controller;

import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedStudyRoute;
import com.example.service.RedStudyRouteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
public class RedStudyRouteController {

    @Autowired private RedStudyRouteService routeService;

    @GetMapping("/public/routes")
    public Result<?> publicList(PageQueryDTO dto) {
        return routeService.pageQuery(dto);
    }

    @GetMapping("/public/routes/{id}")
    public Result<?> publicDetail(@PathVariable Long id) {
        return routeService.getById(id);
    }

    @PostMapping("/admin/routes")
    public Result<?> add(@Valid @RequestBody RedStudyRoute route) {
        return routeService.add(route);
    }

    @PutMapping("/admin/routes")
    public Result<?> update(@Valid @RequestBody RedStudyRoute route) {
        return routeService.update(route);
    }

    @DeleteMapping("/admin/routes/{id}")
    public Result<?> delete(@PathVariable Long id) {
        return routeService.delete(id);
    }
}
