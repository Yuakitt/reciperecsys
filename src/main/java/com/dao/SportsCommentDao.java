package com.dao;

import com.entity.SportsCommentEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.entity.view.SportsCommentView;

/**
 * 运动教程留言 Dao 接口
 *
 * @author 
 */
public interface SportsCommentDao extends BaseMapper<SportsCommentEntity> {

   List<SportsCommentView> selectListView(Pagination page,@Param("params")Map<String,Object> params);

}
