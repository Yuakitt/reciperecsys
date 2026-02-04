package com.dao;

import com.entity.CustomDishRecipeEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;

/**
 * 自选菜食谱
 */
public interface CustomDishRecipeDao extends BaseMapper<CustomDishRecipeEntity> {

    List<CustomDishRecipeEntity> selectListView(Pagination page, @Param("params") Map<String, Object> params);

}
