package com.pc.service;

import com.pc.domain.UserProfile;

public interface UserProfileService {
    int updateUserProfile(UserProfile profile);
    UserProfile getUserProfile(Long userId);
}