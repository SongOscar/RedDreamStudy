package com.example.controller;

import com.example.common.JwtUtils;
import com.example.common.Result;
import com.example.dto.OrderCreateDTO;
import com.example.dto.PageQueryDTO;
import com.example.service.RedOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api")
public class RedOrderController {

    @Autowired private RedOrderService orderService;
    @Autowired private JwtUtils jwtUtils;

    @PostMapping("/my/orders")
    public Result<?> create(@Valid @RequestBody OrderCreateDTO dto,
                            @RequestHeader("Authorization") String token) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        return orderService.createOrder(dto, userId);
    }

    @GetMapping("/my/orders")
    public Result<?> myOrders(@RequestHeader("Authorization") String token, PageQueryDTO dto) {
        Long userId = jwtUtils.getUserId(token.substring(7));
        return orderService.myOrders(userId, dto);
    }

    @PutMapping("/my/orders/{id}/pay")
    public Result<?> pay(@PathVariable Long id, @RequestParam String payMethod) {
        return orderService.payOrder(id, payMethod);
    }

    @PutMapping("/admin/orders/{id}/refund")
    public Result<?> refund(@PathVariable Long id) {
        return orderService.refundOrder(id);
    }

    @PutMapping("/venue/orders/verify")
    public Result<?> verify(@RequestParam String orderNo) {
        return orderService.verifyOrder(orderNo);
    }

    @GetMapping("/admin/orders")
    public Result<?> adminPage(PageQueryDTO dto) {
        return orderService.pageQuery(dto);
    }
}
