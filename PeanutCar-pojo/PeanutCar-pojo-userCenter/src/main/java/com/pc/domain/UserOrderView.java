package com.pc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserOrderView {
    private Long orderId;
    private String orderNo;
    private Long userId;
    private Long carId;
    private BigDecimal orderAmount;
    private Integer orderStatus; // 0 待审核 2 正常售卖 3 已卖出 4 审核未通过
    private Date createTime;
}