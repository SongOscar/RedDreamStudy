package com.example.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.common.Result;
import com.example.dto.OrderCreateDTO;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedOrder;

public interface RedOrderService extends IService<RedOrder> {
    Result<?> createOrder(OrderCreateDTO dto, Long userId);
    Result<?> payOrder(Long orderId, String payMethod);
    Result<?> verifyOrder(String orderNo);
    Result<?> refundOrder(Long orderId);
    Result<?> myOrders(Long userId, PageQueryDTO dto);
    Result<?> pageQuery(PageQueryDTO dto);
}
