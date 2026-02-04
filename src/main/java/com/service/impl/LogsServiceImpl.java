
package com.service.impl;


import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.LogsDao;
import com.entity.LogsEntity;
import com.service.LogsService;
import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


/**
 * 系统用户
 * @author
 */
@Service("logservice")
public class LogsServiceImpl extends ServiceImpl<LogsDao, LogsEntity> implements LogsService {

	@Override
	public PageUtils queryPage(Map<String, Object> params) {
		Page<LogsEntity> page = this.selectPage(
                new Query<LogsEntity>(params).getPage(),
                new EntityWrapper<LogsEntity>()
        );
        return new PageUtils(page);
	}

	@Override
	public List<LogsEntity> selectListView(Wrapper<LogsEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public PageUtils queryPage(Map<String, Object> params,
			Wrapper<LogsEntity> wrapper) {
		 Page<LogsEntity> page =new Query<LogsEntity>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
	}
}
