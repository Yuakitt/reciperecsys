package com.dao;

import com.entity.RecipeEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.view.RecipeView;

/**
 * 健康食谱 Dao 接口
 *
 * @author 
 */
public interface RecipeDao extends BaseMapper<RecipeEntity> {

   List<RecipeView> selectListView(Pagination page,@Param("params")Map<String,Object> params);

}
