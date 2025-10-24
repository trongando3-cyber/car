package com.pc.mapper;

import com.pc.domain.UserCollection;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserCollectionMapper {

    // 查询某用户的所有收藏
    List<UserCollection> selectByUserId(@Param("userId") Long userId);

    // 取消收藏
    int deleteCollection(@Param("userId") Long userId, @Param("carId") Long carId);
}