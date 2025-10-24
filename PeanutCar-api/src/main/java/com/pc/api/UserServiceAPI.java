package com.pc.api;

import com.pc.domain.UserAccount;
import com.pc.dto.UpdateUserRequest;
import com.pc.fallback.UserFallBackFactory;
import com.pc.result.Result;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(value = "service-user", fallbackFactory = UserFallBackFactory.class)
public interface UserServiceAPI {

    @PostMapping("/api/auth/query")
    Result<UserAccount> getUserProfile(@RequestHeader("Authorization") String authHeader);

    @PostMapping("/api/auth/update")
    Result<String> updateUserInfo(@RequestHeader("Authorization") String authHeader,
                                  @RequestBody UpdateUserRequest request);
}