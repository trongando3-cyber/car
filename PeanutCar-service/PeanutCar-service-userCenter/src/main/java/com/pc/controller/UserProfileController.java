package com.pc.controller;

import com.pc.api.UserServiceAPI;
import com.pc.domain.UserProfile;
import com.pc.dto.UpdateUserRequest;
import com.pc.service.UserProfileService;
import com.pc.util.JwtTokenUtil;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user/profile")
public class UserProfileController {

    @Autowired
    private UserProfileService userProfileService;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private UserServiceAPI userServiceAPI;

    /**
     * 获取当前用户信息
     */
    @GetMapping("/get")
    public UserProfile getUserProfile(HttpServletRequest request) {
        String token = extractToken(request);
        if (token == null) {
            throw new RuntimeException("请先登录");
        }

        String username = jwtTokenUtil.getUsernameFromToken(token);
        if (username == null) {
            throw new RuntimeException("token无效，请重新登录");
        }

        // 根据用户名查用户资料
        return userProfileService.getUserProfileByUsername(username);
    }

    /**
     * 修改当前用户信息
     */
    @PostMapping("/update")
    public String updateUserProfile(@RequestBody UserProfile profile, HttpServletRequest request) {
        String token = extractToken(request);
        if (token == null) {
            return "请先登录后再修改信息";
        }

        String username = jwtTokenUtil.getUsernameFromToken(token);
        if (username == null) {
            return "token无效，请重新登录";
        }

        profile.setUsername(username);
        int result = userProfileService.updateUserProfile(profile);
        return result > 0 ? "修改成功" : "修改失败";
    }

    /**
     * 从请求头中提取 Bearer Token
     */
    private String extractToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7);
        }
        return null;
    }
}