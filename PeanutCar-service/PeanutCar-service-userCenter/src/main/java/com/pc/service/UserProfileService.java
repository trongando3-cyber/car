package com.pc.service;

import com.pc.domain.UserAccount;
import com.pc.domain.UserProfile;

public interface UserProfileService {

    //更新用户资料
    int updateUserProfile(UserProfile profile);

    //查询用户资料
    UserProfile getUserProfileByUsername(String username);


}