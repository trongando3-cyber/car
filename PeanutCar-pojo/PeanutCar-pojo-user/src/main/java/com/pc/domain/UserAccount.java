package com.pc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAccount {
    private Long userId;
    private String username;
    private String password;
    private String phone;
    private Integer status;
    private Date createTime;
    private Date updateTime;
    private int type;
}
