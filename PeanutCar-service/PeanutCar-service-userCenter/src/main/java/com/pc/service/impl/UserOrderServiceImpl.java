package com.pc.service.impl;

import com.pc.domain.UserOrderView;
import com.pc.mapper.UserOrderMapper;
import com.pc.service.UserOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserOrderServiceImpl implements UserOrderService {

    @Autowired
    private UserOrderMapper userOrderMapper;

    @Override
    public List<UserOrderView> findByUserId(Long userId) {
        return userOrderMapper.findByUserId(userId);
    }

    @Override
    public boolean updateOrder(UserOrderView order) {
        return userOrderMapper.updateOrder(order) > 0;
    }

    @Override
    public boolean deleteOrder(Long orderId) {
        return userOrderMapper.deleteOrder(orderId) > 0;
    }
}