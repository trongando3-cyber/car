package com.pc.controller;

import com.pc.dto.UpdateUserRequest;
import com.pc.pojo.UserAccount;
import com.pc.result.Result;
import com.pc.service.CustomUserDetailsService;
import com.pc.service.LoginService;
import com.pc.util.JwtTokenUtil;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

// AuthController.java
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private LoginService loginService;

     AuthenticationManager authenticationManager;
     JwtTokenUtil jwtTokenUtil;
     CustomUserDetailsService userDetailsService;

    public AuthController(AuthenticationManager authenticationManager,
                          JwtTokenUtil jwtTokenUtil,
                          CustomUserDetailsService userDetailsService) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenUtil = jwtTokenUtil;
        this.userDetailsService = userDetailsService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody @Valid LoginRequest loginRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUsername(),
                            loginRequest.getPassword()
                    )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);
            UserDetails userDetails = (UserDetails) authentication.getPrincipal();
            String token = jwtTokenUtil.generateToken(userDetails);

            Map<String, Object> result = new HashMap<>();
            result.put("token", token);
            result.put("username", userDetails.getUsername());

            return ResponseEntity.ok(result);

        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Result.error("用户名或密码错误"));
        }
    }

    @Data
    public static class LoginRequest {
        @NotBlank
        private String username;

        @NotBlank
        private String password;
    }




    //新增
    @PostMapping("/query")
    public Result<UserAccount> getUserProfile(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "").trim();
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return Result.error("无效的token");
        }
        UserAccount user = loginService.getUserByToken(token);
        return Result.success(user);
    }

    //修改用户名和密码
    @PostMapping("/update")
    public Result<String> updateUserInfo(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody @Valid UpdateUserRequest request) {

        String token = authHeader.replace("Bearer ", "").trim();
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return Result.error("无效的token");
        }
        loginService.updateUserInfo(token, request.getUsername(), request.getPassword());
        return Result.success("修改成功");
    }
}
