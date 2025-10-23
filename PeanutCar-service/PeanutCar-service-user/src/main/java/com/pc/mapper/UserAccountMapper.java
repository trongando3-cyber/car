package com.pc.mapper;

import com.pc.pojo.UserAccount;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserAccountMapper {

    UserAccount selectByUsername(String username);

    UserAccount selectByUserId(Long userId);

    void delete(long userId);

    void register(UserAccount userAccount);

    void insertUserRole(Long userId, int i);



    //新增
    UserAccount findByUsername(String username);

    void updateUserInfo(@Param("userId") Long userId,
                        @Param("username") String username,
                        @Param("password") String password);

}
