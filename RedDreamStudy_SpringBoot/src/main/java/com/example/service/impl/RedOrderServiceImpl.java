package com.example.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.common.Result;
import com.example.dto.OrderCreateDTO;
import com.example.dto.PageQueryDTO;
import com.example.entity.RedOrder;
import com.example.mapper.RedOrderMapper;
import com.example.service.RedOrderService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class RedOrderServiceImpl extends ServiceImpl<RedOrderMapper, RedOrder> implements RedOrderService {

    @Override
    public Result<?> createOrder(OrderCreateDTO dto, Long userId) {
        RedOrder order = new RedOrder();
        order.setOrderNo("RD" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"))
            + String.format("%04d", new Random().nextInt(10000)));
        order.setUserId(userId);
        order.setSiteId(dto.getSiteId());
        order.setOrderType(dto.getOrderType());
        order.setAmount(BigDecimal.ZERO);
        order.setPayStatus("UNPAID");
        order.setVerifyStatus("UNVERIFIED");
        order.setVisitDate(dto.getVisitDate());
        order.setRemark(dto.getRemark());
        order.setPort("APP");
        save(order);
        return Result.success(order);
    }

    @Override
    public Result<?> payOrder(Long orderId, String payMethod) {
        RedOrder order = getById(orderId);
        if (order == null) return Result.error("订单不存在");
        order.setPayStatus("PAID");
        order.setPayMethod(payMethod);
        updateById(order);
        return Result.success("支付成功");
    }

    @Override
    public Result<?> verifyOrder(String orderNo) {
        RedOrder order = getOne(new LambdaQueryWrapper<RedOrder>().eq(RedOrder::getOrderNo, orderNo));
        if (order == null) return Result.error("订单不存在");
        order.setVerifyStatus("VERIFIED");
        updateById(order);
        return Result.success("核销成功");
    }

    @Override
    public Result<?> refundOrder(Long orderId) {
        RedOrder order = getById(orderId);
        if (order == null) return Result.error("订单不存在");
        order.setPayStatus("REFUND");
        order.setRefundStatus("REFUNDED");
        updateById(order);
        return Result.success("退款成功");
    }

    @Override
    public Result<?> myOrders(Long userId, PageQueryDTO dto) {
        Page<RedOrder> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedOrder> qw = new LambdaQueryWrapper<>();
        qw.eq(RedOrder::getUserId, userId).orderByDesc(RedOrder::getCreateTime);
        Page<RedOrder> result = page(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }

    @Override
    public Result<?> pageQuery(PageQueryDTO dto) {
        Page<RedOrder> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<RedOrder> qw = new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getStatus()))
            qw.eq(RedOrder::getPayStatus, dto.getStatus());
        qw.orderByDesc(RedOrder::getCreateTime);
        Page<RedOrder> result = page(page, qw);
        return Result.success(new HashMap<String, Object>(){{put("total", result.getTotal()); put("rows", result.getRecords());}});
    }
}
