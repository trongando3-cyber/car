package com.pc.service;

import com.pc.domain.UserOrderView;

import java.util.List;

public interface UserOrderService {
    List<UserOrderView> findByUserId(Long userId);
    boolean updateOrder(UserOrderView order);
    boolean deleteOrder(Long orderId);
}