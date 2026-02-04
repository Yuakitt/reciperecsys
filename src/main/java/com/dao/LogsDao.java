
package com.dao;

import com.baomidou.mybatisplus.mapper.BaseMapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;
import com.entity.LogsEntity;
import org.apache.ibatis.annotations.Param;

import java.util.List;


public interface LogsDao extends BaseMapper<LogsEntity> {
	
	List<LogsEntity> selectListView(@Param("ew") Wrapper<LogsEntity> wrapper);

	List<LogsEntity> selectListView(Pagination page, @Param("ew") Wrapper<LogsEntity> wrapper);
	
}
