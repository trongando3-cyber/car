package com.pc.pojo;

import lombok.Data;

import java.util.Date;

@Data
public class SysRole {
    private Long roleId;
    private String roleName;
    private String roleDesc;
    private Date createTime;
}
