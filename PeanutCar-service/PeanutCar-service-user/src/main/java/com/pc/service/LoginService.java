package com.pc.service;

import com.pc.pojo.UserAccount;

public interface LoginService {
    void delete(long userId);

    void register(UserAccount userAccount);




    //新增
    UserAccount getUserByToken(String token);

    void updateUserInfo(String token, String newUsername, String newPassword);


}
