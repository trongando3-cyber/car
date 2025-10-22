package com.pc.service;

import com.pc.domain.UserCollection;
import com.pc.dto.CarInfoDTO;

import java.util.List;

public interface UserCollectionService {
    List<UserCollection> getUserCollections(Long userId);

}