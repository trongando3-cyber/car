package com.pc.service;

import com.pc.pojo.UserAccount;

public interface LoginService {
    void delete(long userId);

    void register(UserAccount userAccount);

}
