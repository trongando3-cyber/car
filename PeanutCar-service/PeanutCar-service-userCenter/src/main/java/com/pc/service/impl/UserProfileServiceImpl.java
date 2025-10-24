package com.pc.service.impl;

import com.pc.api.UserServiceAPI;
import com.pc.domain.UserAccount;
import com.pc.domain.UserProfile;
import com.pc.dto.UpdateUserRequest;
import com.pc.mapper.UserProfileMapper;
import com.pc.result.Result;
import com.pc.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    @Autowired
    private UserProfileMapper userProfileMapper;

    @Autowired
    private UserServiceAPI userServiceAPI;

    @Override
    public UserProfile getUserProfileByUsername(String username) {
        return userProfileMapper.findByUsername(username);
    }

    @Override
    public int updateUserProfile(UserProfile profile) {
        return userProfileMapper.updateByUsername(profile);
    }
}