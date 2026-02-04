package com.dao;

import com.entity.SportsEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.view.SportsView;

/**
 * 运动教程 Dao 接口
 *
 * @author 
 */
public interface SportsDao extends BaseMapper<SportsEntity> {

   List<SportsView> selectListView(Pagination page,@Param("params")Map<String,Object> params);

}
