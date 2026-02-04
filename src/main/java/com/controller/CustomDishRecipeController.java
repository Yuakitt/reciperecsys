package com.controller;

import java.text.SimpleDateFormat;
import com.alibaba.fastjson.JSONObject;
import java.util.*;
import org.springframework.beans.BeanUtils;
import javax.servlet.http.HttpServletRequest;
import com.service.TokenService;
import com.utils.*;
import com.annotation.IgnoreAuth;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.*;
import com.service.*;
import com.utils.PageUtils;
import com.utils.R;

/**
 * 自选菜食谱
 * 后端接口
 */
@RestController
@Controller
@RequestMapping("/customDishRecipe")
public class CustomDishRecipeController {
    private static final Logger logger = LoggerFactory.getLogger(CustomDishRecipeController.class);

    @Autowired
    private CustomDishRecipeService customDishRecipeService;

    @Autowired
    private TokenService tokenService;

    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, HttpServletRequest request) {
        logger.debug("page方法:,,Controller:{},,params:{}", this.getClass().getName(), JSONObject.toJSONString(params));
        
        // 只查询未删除的数据（dish_delete = 1）
        params.put("dishDeleteStart", 1);
        params.put("dishDeleteEnd", 1);
        
        PageUtils page = customDishRecipeService.queryPage(params);
        
        return R.ok().put("data", page);
    }

    /**
     * 前端列表
     */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, HttpServletRequest request) {
        logger.debug("list方法:,,Controller:{},,params:{}", this.getClass().getName(), JSONObject.toJSONString(params));
        
        // 设置逻辑删除条件：只查询未删除的数据
        params.put("dishDeleteStart", 1);
        params.put("dishDeleteEnd", 1);
        
        PageUtils page = customDishRecipeService.queryPage(params);
        
        // 返回列表数据
        List<CustomDishRecipeEntity> list = (List<CustomDishRecipeEntity>) page.getList();
        
        return R.ok().put("data", page);
    }

    /**
     * 详情
     */
    @IgnoreAuth
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id, HttpServletRequest request) {
        logger.debug("info方法:,,Controller:{},,id:{}", this.getClass().getName(), id);
        
        CustomDishRecipeEntity customDishRecipe = customDishRecipeService.selectById(id);
        
        if (customDishRecipe != null) {
            // 增加点击量
            customDishRecipe.setClickNumber(customDishRecipe.getClickNumber() == null ? 1 : customDishRecipe.getClickNumber() + 1);
            customDishRecipeService.updateById(customDishRecipe);
            
            return R.ok().put("data", customDishRecipe);
        } else {
            return R.error(511, "查询不到数据");
        }
    }

    /**
     * 保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody CustomDishRecipeEntity customDishRecipe, HttpServletRequest request) {
        logger.debug("save方法:,,Controller:{},,customDishRecipe:{}", this.getClass().getName(), customDishRecipe.toString());
        
        customDishRecipe.setCreateTime(new Date());
        customDishRecipe.setInsertTime(new Date());
        customDishRecipe.setDishDelete(1);
        customDishRecipe.setCollectionNumber(0);
        customDishRecipe.setClickNumber(0);
        
        customDishRecipeService.insert(customDishRecipe);
        
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody CustomDishRecipeEntity customDishRecipe, HttpServletRequest request) {
        logger.debug("update方法:,,Controller:{},,customDishRecipe:{}", this.getClass().getName(), customDishRecipe.toString());
        
        customDishRecipeService.updateById(customDishRecipe);
        
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Integer[] ids, HttpServletRequest request) {
        logger.debug("delete方法:,,Controller:{},,ids:{}", this.getClass().getName(), ids.toString());
        
        // 逻辑删除
        List<CustomDishRecipeEntity> list = new ArrayList<>();
        for (Integer id : ids) {
            CustomDishRecipeEntity customDishRecipe = new CustomDishRecipeEntity();
            customDishRecipe.setId(id);
            customDishRecipe.setDishDelete(2);
            list.add(customDishRecipe);
        }
        
        if (list != null && list.size() > 0) {
            customDishRecipeService.updateBatchById(list);
        }
        
        return R.ok();
    }

}
