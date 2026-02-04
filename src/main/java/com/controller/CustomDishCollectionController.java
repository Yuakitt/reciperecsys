package com.controller;

import com.alibaba.fastjson.JSONObject;
import com.annotation.IgnoreAuth;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.dao.CustomDishCollectionDao;
import com.entity.CustomDishCollectionEntity;
import com.service.CustomDishCollectionService;
import com.utils.PageUtils;
import com.utils.R;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 自选菜收藏
 * 后端接口
 */
@RestController
@Controller
@RequestMapping("/customDishCollection")
public class CustomDishCollectionController {
    private static final Logger logger = LoggerFactory.getLogger(CustomDishCollectionController.class);

    @Autowired
    private CustomDishCollectionService customDishCollectionService;
    
    @Autowired
    private CustomDishCollectionDao customDishCollectionDao;

    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, HttpServletRequest request) {
        logger.debug("page方法:,,Controller:{},,params:{}", this.getClass().getName(), JSONObject.toJSONString(params));
        
        String role = String.valueOf(request.getSession().getAttribute("role"));
        if ("用户".equals(role)) {
            params.put("usersId", request.getSession().getAttribute("userId"));
        }
        
        PageUtils page = customDishCollectionService.queryPage(params);
        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, HttpServletRequest request) {
        logger.debug("list方法:,,Controller:{},,params:{}", this.getClass().getName(), JSONObject.toJSONString(params));
        
        Integer userId = (Integer) request.getSession().getAttribute("userId");
        if (userId == null) {
            return R.error(401, "请先登录");
        }
        
        // 获取分页参数
        int page = params.get("page") != null ? Integer.parseInt(params.get("page").toString()) : 1;
        int limit = params.get("limit") != null ? Integer.parseInt(params.get("limit").toString()) : 10;
        int offset = (page - 1) * limit;
        
        // 查询收藏列表（包含菜品详细信息）
        List<Map<String, Object>> list = customDishCollectionDao.selectCollectionListWithDishInfo(userId, offset, limit);
        
        // 查询总数
        Integer totalCount = customDishCollectionDao.selectCollectionCount(userId);
        
        // 构造返回结果
        PageUtils pageUtils = new PageUtils(list, totalCount, limit, page);
        
        return R.ok().put("data", pageUtils);
    }

    /**
     * 详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id, HttpServletRequest request) {
        logger.debug("info方法:,,Controller:{},,id:{}", this.getClass().getName(), id);
        
        CustomDishCollectionEntity customDishCollection = customDishCollectionService.selectById(id);
        if (customDishCollection != null) {
            return R.ok().put("data", customDishCollection);
        } else {
            return R.error(511, "查询不到数据");
        }
    }

    /**
     * 保存（收藏）
     */
    @RequestMapping("/save")
    public R save(@RequestBody CustomDishCollectionEntity customDishCollection, HttpServletRequest request) {
        logger.debug("save方法:,,Controller:{},,customDishCollection:{}", this.getClass().getName(), customDishCollection.toString());
        
        String role = String.valueOf(request.getSession().getAttribute("role"));
        if ("用户".equals(role)) {
            customDishCollection.setUsersId(Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId"))));
        }
        
        // 检查是否已经收藏
        EntityWrapper<CustomDishCollectionEntity> wrapper = new EntityWrapper<>();
        wrapper.eq("dish_id", customDishCollection.getDishId());
        wrapper.eq("users_id", customDishCollection.getUsersId());
        
        CustomDishCollectionEntity existEntity = customDishCollectionService.selectOne(wrapper);
        if (existEntity == null) {
            customDishCollection.setInsertTime(new Date());
            customDishCollection.setCreateTime(new Date());
            customDishCollectionService.insert(customDishCollection);
            return R.ok();
        } else {
            return R.error(511, "表中有相同数据");
        }
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody CustomDishCollectionEntity customDishCollection, HttpServletRequest request) {
        logger.debug("update方法:,,Controller:{},,customDishCollection:{}", this.getClass().getName(), customDishCollection.toString());
        
        customDishCollectionService.updateById(customDishCollection);
        return R.ok();
    }

    /**
     * 删除（取消收藏）
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Integer[] ids, HttpServletRequest request) {
        logger.debug("delete方法:,,Controller:{},,ids:{}", this.getClass().getName(), ids.toString());
        
        customDishCollectionService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
}
