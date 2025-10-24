package com.pc.service;

import com.pc.domain.UserCollection;

import java.util.List;

public interface UserCollectionService {
    List<UserCollection> getUserCollections(Long userId);

    // 取消收藏
    boolean removeCollection(Long userId, Long carId);

}