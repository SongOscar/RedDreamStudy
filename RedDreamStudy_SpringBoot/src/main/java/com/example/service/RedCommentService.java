package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.common.Result;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedComment;

public interface RedCommentService extends IService<RedComment> {
    Result<?> pageQuery(PageQueryDTO dto);
    Result<?> audit(Long id, String status);
    Result<?> delete(Long id);
}
