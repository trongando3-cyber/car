package com.pc.service.Impl;

import com.pc.mapper.UserAccountMapper;
import com.pc.pojo.UserAccount;
import com.pc.service.LoginService;
import com.pc.util.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LoginServiceImpl implements LoginService {

    @Autowired
    UserAccountMapper userAccountMapper;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Override
    public void delete(long userId) {
        userAccountMapper.delete(userId);
    }

    @Override
    public void register(UserAccount userAccount) {

        String password = userAccount.getPassword();
        String encode = passwordEncoder.encode(password);
        userAccount.setPassword(encode);
        userAccountMapper.register(userAccount);

        Long userId = userAccount.getUserId();

        userAccountMapper.insertUserRole(userId,1);
    }




    //新增
    @Override
    public UserAccount getUserByToken(String token) {
        String username = jwtTokenUtil.getUsernameFromToken(token);
        UserAccount user = userAccountMapper.findByUsername(username);
        if (user != null) user.setPassword(null);
        return user;
    }

    @Override
    @Transactional
    public void updateUserInfo(String token, String newUsername, String newPassword) {
        // 1. 从 token 获取旧用户名
        String oldUsername = jwtTokenUtil.getUsernameFromToken(token);
        UserAccount user = userAccountMapper.findByUsername(oldUsername);

        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 2. 检查新用户名是否被占用（可选）
        UserAccount existing = userAccountMapper.findByUsername(newUsername);
        if (existing != null && !existing.getUserId().equals(user.getUserId())) {
            throw new RuntimeException("用户名已存在");
        }

        // 3. 加密密码并更新
        String encodedPassword = passwordEncoder.encode(newPassword);
        userAccountMapper.updateUserInfo(user.getUserId(), newUsername, encodedPassword);
    }
}
