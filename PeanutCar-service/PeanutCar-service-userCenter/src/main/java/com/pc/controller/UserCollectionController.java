package com.pc.controller;

import com.pc.domain.UserCollection;
import com.pc.service.UserCollectionService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

    // 取消收藏
    @PostMapping("/remove")
    public Object removeCollection(HttpServletRequest request, @RequestParam Long carId) {
        String userIdHeader = request.getHeader("userId");
        if (userIdHeader == null || userIdHeader.isEmpty()) {
            return "请先登录后再取消收藏";
        }

        Long userId = Long.valueOf(userIdHeader);
        boolean success = userCollectionService.removeCollection(userId, carId);

        if (success) {
            return "取消收藏成功";
        } else {
            return "取消收藏失败，可能未收藏该内容";
        }
    }
}