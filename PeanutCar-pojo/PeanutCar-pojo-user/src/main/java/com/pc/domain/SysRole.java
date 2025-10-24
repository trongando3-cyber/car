package com.pc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SysRole {
    private Long roleId;
    private String roleName;
    private String roleDesc;
    private Date createTime;
}
