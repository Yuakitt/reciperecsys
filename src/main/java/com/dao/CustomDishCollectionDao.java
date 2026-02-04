package com.dao;

import com.entity.CustomDishCollectionEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 自选菜收藏
 */
@Mapper
public interface CustomDishCollectionDao extends BaseMapper<CustomDishCollectionEntity> {
    
    /**
     * 查询收藏列表（包含菜品详细信息）
     */
    List<Map<String, Object>> selectCollectionListWithDishInfo(@Param("usersId") Integer usersId, 
                                                                 @Param("offset") Integer offset, 
                                                                 @Param("limit") Integer limit);
    
    /**
     * 查询收藏总数
     */
    Integer selectCollectionCount(@Param("usersId") Integer usersId);
}
