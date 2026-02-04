package com.dao;

import com.entity.RecipeCollectionEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.view.RecipeCollectionView;

/**
 * 健康食谱收藏 Dao 接口
 *
 * @author 
 */
public interface RecipeCollectionDao extends BaseMapper<RecipeCollectionEntity> {

   List<RecipeCollectionView> selectListView(Pagination page,@Param("params")Map<String,Object> params);

}
