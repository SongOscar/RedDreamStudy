package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.common.Result;
import com.example.dto.DiaryDTO;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedDiary;

public interface RedDiaryService extends IService<RedDiary> {
    Result<?> publish(DiaryDTO dto, Long userId);
    Result<?> pageQuery(PageQueryDTO dto);
    Result<?> audit(Long id, String status);
    Result<?> getMyDiaries(Long userId, PageQueryDTO dto);
    Result<?> like(Long id);
}
