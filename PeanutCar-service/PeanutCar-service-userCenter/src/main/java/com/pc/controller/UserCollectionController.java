package com.pc.controller;

import com.pc.domain.UserCollection;
import com.pc.service.UserCollectionService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user/collection")
public class UserCollectionController {

    @Autowired
    private UserCollectionService userCollectionService;

    @PostMapping
    public Object getUserCollections(HttpServletRequest request) {
        String userIdHeader = request.getHeader("userId");
        if (userIdHeader == null || userIdHeader.isEmpty()) {
            return "请先登录后再查看收藏内容";
        }

        Long userId = Long.valueOf(userIdHeader);
        List<UserCollection> collections = userCollectionService.getUserCollections(userId);

        if (collections == null || collections.isEmpty()) {
            return "暂无收藏记录";
        }

        return collections;
    }
}