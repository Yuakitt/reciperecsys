
package com.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.entity.LogsEntity;
import com.utils.PageUtils;

import java.util.List;
import java.util.Map;



public interface LogsService extends IService<LogsEntity> {
 	PageUtils queryPage(Map<String, Object> params);
    
   	List<LogsEntity> selectListView(Wrapper<LogsEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params, Wrapper<LogsEntity> wrapper);
	   	
}
