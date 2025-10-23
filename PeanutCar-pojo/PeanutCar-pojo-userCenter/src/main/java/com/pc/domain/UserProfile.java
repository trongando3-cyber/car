package com.pc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserProfile {

    private Long userId;
    private String username;
    private String realName;
    private String email;
    private String avatar;
    private String city;
    private Date updateTime;

}