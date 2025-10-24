package com.pc.service.impl;

import com.pc.domain.UserCollection;
import com.pc.mapper.UserCollectionMapper;
import com.pc.service.UserCollectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserCollectionServiceImpl implements UserCollectionService {

    @Autowired
    private UserCollectionMapper userCollectionMapper;

    @Override
    public List<UserCollection> getUserCollections(Long userId) {
        return userCollectionMapper.selectByUserId(userId);
    }

    @Override
    public boolean removeCollection(Long userId, Long carId) {
        int rows = userCollectionMapper.deleteCollection(userId, carId);
        return rows > 0;
    }
}