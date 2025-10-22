package com.pc.pojo;

import lombok.Data;

import java.util.Date;

@Data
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
