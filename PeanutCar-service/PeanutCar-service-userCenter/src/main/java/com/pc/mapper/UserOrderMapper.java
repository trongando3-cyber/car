package com.pc.mapper;

import com.pc.domain.UserOrderView;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserOrderMapper {
    List<UserOrderView> findByUserId(@Param("userId") Long userId);

    int updateOrder(UserOrderView order);

    int deleteOrder(@Param("orderId") Long orderId);
}