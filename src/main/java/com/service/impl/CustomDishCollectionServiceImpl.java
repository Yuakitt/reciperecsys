package com.service.impl;

import com.utils.PageUtils;
import com.utils.Query;
import org.springframework.stereotype.Service;
import java.util.Map;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.dao.CustomDishCollectionDao;
import com.entity.CustomDishCollectionEntity;
import com.service.CustomDishCollectionService;

@Service("customDishCollectionService")
public class CustomDishCollectionServiceImpl extends ServiceImpl<CustomDishCollectionDao, CustomDishCollectionEntity> implements CustomDishCollectionService {

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<CustomDishCollectionEntity> page = this.selectPage(
                new Query<CustomDishCollectionEntity>(params).getPage(),
                new com.baomidou.mybatisplus.mapper.EntityWrapper<CustomDishCollectionEntity>()
        );
        return new PageUtils(page);
    }
}
