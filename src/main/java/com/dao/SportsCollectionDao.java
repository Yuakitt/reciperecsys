package com.dao;

import com.entity.SportsCollectionEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.view.SportsCollectionView;

/**
 * 运动教程收藏 Dao 接口
 *
 * @author 
 */
public interface SportsCollectionDao extends BaseMapper<SportsCollectionEntity> {

   List<SportsCollectionView> selectListView(Pagination page,@Param("params")Map<String,Object> params);

}
