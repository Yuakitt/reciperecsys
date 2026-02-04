package com.service;

import com.baomidou.mybatisplus.service.IService;
import com.entity.CustomDishCollectionEntity;
import com.utils.PageUtils;

import java.util.Map;

/**
 * 自选菜收藏
 */
public interface CustomDishCollectionService extends IService<CustomDishCollectionEntity> {
    PageUtils queryPage(Map<String, Object> params);
}
