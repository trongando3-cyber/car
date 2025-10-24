package com.pc.fallback;

import com.pc.api.UserServiceAPI;
import com.pc.domain.UserAccount;
import com.pc.dto.UpdateUserRequest;
import com.pc.result.Result;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

@Component
public class UserFallBackFactory implements FallbackFactory<UserServiceAPI> {

    @Override
    public UserServiceAPI create(Throwable cause) {
        return new UserServiceAPI() {
            @Override
            public Result<UserAccount> getUserProfile(String authHeader) {
                return null;
            }

            @Override
            public Result<String> updateUserInfo(String authHeader, UpdateUserRequest request) {
                // 返回失败信息
                return Result.fail("调用 service-user 失败：" + cause.getMessage());
            }
        };
    }
}