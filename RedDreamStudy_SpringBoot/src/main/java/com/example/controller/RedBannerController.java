package com.example.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.common.Result;
import com.example.entity.RedBanner;
import com.example.mapper.RedBannerMapper;
import com.example.util.ImageUrlUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
public class RedBannerController {

    @Autowired private RedBannerMapper bannerMapper;

    @GetMapping("/public/banners")
    public Result<?> list() {
        List<RedBanner> list = bannerMapper.selectList(
            new LambdaQueryWrapper<RedBanner>().eq(RedBanner::getStatus, 1)
                .orderByAsc(RedBanner::getSortOrder));
        // 将相对路径转为完整 HTTP URL，否则微信小程序端无法加载
        list.forEach(b -> b.setImageUrl(ImageUrlUtils.resolve(b.getImageUrl())));
        return Result.success(list);
    }

    @GetMapping("/admin/banners")
    public Result<?> adminList() {
        List<RedBanner> list = bannerMapper.selectList(
            new LambdaQueryWrapper<RedBanner>().orderByAsc(RedBanner::getSortOrder));
        list.forEach(b -> b.setImageUrl(ImageUrlUtils.resolve(b.getImageUrl())));
        return Result.success(list);
    }

    @PostMapping("/admin/banners")
    public Result<?> add(@RequestBody RedBanner banner) {
        bannerMapper.insert(banner);
        return Result.success("添加成功");
    }

    @PutMapping("/admin/banners")
    public Result<?> update(@RequestBody RedBanner banner) {
        bannerMapper.updateById(banner);
        return Result.success("更新成功");
    }

    @DeleteMapping("/admin/banners/{id}")
    public Result<?> delete(@PathVariable Long id) {
        bannerMapper.deleteById(id);
        return Result.success("删除成功");
    }
}
