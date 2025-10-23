package com.pc.controller;

import com.pc.domain.UserOrderView;
import com.pc.service.UserOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/userOrder")
public class UserOrderController {

    @Autowired
    private UserOrderService userOrderService;

    // 查询我的卖车订单
    @PostMapping("/list")
    public List<UserOrderView> getMyOrders(@RequestParam Long userId) {
        return userOrderService.findByUserId(userId);
    }

    // 修改订单
    @PostMapping("/update")
    public String updateOrder(@RequestBody UserOrderView order) {
        return userOrderService.updateOrder(order) ? "修改成功" : "修改失败";
    }

    // 删除订单
    @PostMapping("/delete")
    public String deleteOrder(@RequestParam Long orderId) {
        return userOrderService.deleteOrder(orderId) ? "删除成功" : "删除失败";
    }
}