package com.pc.controller;

import com.pc.domain.UserProfile;
import com.pc.service.UserProfileService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user/profile")
public class UserProfileController {

    @Autowired
    private UserProfileService userProfileService;

    // 查询当前用户信息
    @PostMapping("/get")
    public UserProfile getUserProfile(HttpServletRequest request) {
        String userIdHeader = request.getHeader("userId");
        if (userIdHeader == null || userIdHeader.isEmpty()) {
            return null; // 或者返回自定义提示信息
        }
        Long userId = Long.valueOf(userIdHeader);
        return userProfileService.getUserProfile(userId);
    }

    // 修改当前用户信息
    @PostMapping("/update")
    public String updateUserProfile(@RequestBody UserProfile profile, HttpServletRequest request) {
        String userIdHeader = request.getHeader("userId");
        if (userIdHeader == null || userIdHeader.isEmpty()) {
            return "请先登录后再修改信息";
        }
        Long userId = Long.valueOf(userIdHeader);
        profile.setUserId(userId);
        int result = userProfileService.updateUserProfile(profile);
        return result > 0 ? "修改成功" : "修改失败";
    }
}