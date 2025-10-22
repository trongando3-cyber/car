package com.pc.mapper;

import com.pc.domain.UserProfile;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface UserProfileMapper {

    int updateUserProfile(UserProfile profile);

    UserProfile selectByUserId(@Param("userId") Long userId);
}