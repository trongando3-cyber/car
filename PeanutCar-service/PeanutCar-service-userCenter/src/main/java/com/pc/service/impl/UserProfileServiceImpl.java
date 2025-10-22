package com.pc.service.impl;

import com.pc.domain.UserProfile;
import com.pc.mapper.UserProfileMapper;
import com.pc.service.UserProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserProfileServiceImpl implements UserProfileService {

    @Autowired
    private UserProfileMapper userProfileMapper;

    @Override
    public int updateUserProfile(UserProfile profile) {
        return userProfileMapper.updateUserProfile(profile);
    }

    @Override
    public UserProfile getUserProfile(Long userId) {
        return userProfileMapper.selectByUserId(userId);
    }
}