package com.pc.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserCollection {
    private Long collectionId;
    private Long userId;
    private Long carId;
    private Date createTime;

}