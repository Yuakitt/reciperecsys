
package com.controller;

import java.io.File;
import java.math.BigDecimal;
import java.net.URL;
import java.text.SimpleDateFormat;
import com.alibaba.fastjson.JSONObject;
import java.util.*;
import org.springframework.beans.BeanUtils;
import javax.servlet.http.HttpServletRequest;
import org.springframework.web.context.ContextLoader;
import javax.servlet.ServletContext;
import com.service.TokenService;
import com.utils.*;
import java.lang.reflect.InvocationTargetException;

import com.service.DictionaryService;
import org.apache.commons.lang3.StringUtils;
import com.annotation.IgnoreAuth;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.entity.*;
import com.entity.view.*;
import com.service.*;
import com.utils.PageUtils;
import com.utils.R;
import com.alibaba.fastjson.*;

/**
 * 健康贴士
 * 后端接口
 * @author
 * @email
*/
@RestController
@Controller
@RequestMapping("/healthtips")
public class HealthtipsController {
    private static final Logger logger = LoggerFactory.getLogger(HealthtipsController.class);

    private static final String TABLE_NAME = "healthtips";

    @Autowired
    private HealthtipsService healthtipsService;


    @Autowired
    private TokenService tokenService;

    @Autowired
    private DictionaryService dictionaryService;//字典
    @Autowired
    private ForumService forumService;//论坛
    @Autowired
    private UsershealthdataService usershealthdataService;//体检记录
    @Autowired
    private DailyplanService dailyplanService;//每日计划
    @Autowired
    private RecipeService recipeService;//健康食谱
    @Autowired
    private RecipeCollectionService recipeCollectionService;//健康食谱收藏
    @Autowired
    private RecipeCommentService recipeCommentService;//健康食谱留言
    @Autowired
    private NewsService newsService;//公告信息
    @Autowired
    private MedicineService medicineService;//药品信息
    @Autowired
    private UsersService usersService;//用户
    @Autowired
    private SportsService sportsService;//运动教程
    @Autowired
    private SportsCollectionService sportsCollectionService;//运动教程收藏
    @Autowired
    private SportsCommentService sportsCommentService;//运动教程留言
    @Autowired
    private AdminService adminService;//管理员


    /**
    * 后端列表
    */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params, HttpServletRequest request){
        logger.debug("page方法:,,Controller:{},,params:{}",this.getClass().getName(),JSONObject.toJSONString(params));
        String role = String.valueOf(request.getSession().getAttribute("role"));
        if(false)
            return R.error(511,"永不会进入");
        else if("用户".equals(role))
            params.put("usersId",request.getSession().getAttribute("userId"));
        CommonUtil.checkMap(params);
        PageUtils page = healthtipsService.queryPage(params);

        //字典表数据转换
        List<HealthtipsView> list =(List<HealthtipsView>)page.getList();
        for(HealthtipsView c:list){
            //修改对应字典表字段
            dictionaryService.dictionaryConvert(c, request);
        }
        return R.ok().put("data", page);
    }

    /**
    * 后端详情
    */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id, HttpServletRequest request){
        logger.debug("info方法:,,Controller:{},,id:{}",this.getClass().getName(),id);
        HealthtipsEntity healthtips = healthtipsService.selectById(id);
        if(healthtips !=null){
            //entity转view
            HealthtipsView view = new HealthtipsView();
            BeanUtils.copyProperties( healthtips , view );//把实体数据重构到view中
            //修改对应字典表字段
            dictionaryService.dictionaryConvert(view, request);
            return R.ok().put("data", view);
        }else {
            return R.error(511,"查不到数据");
        }

    }

    /**
    * 后端保存
    */
    @RequestMapping("/save")
    public R save(@RequestBody HealthtipsEntity healthtips, HttpServletRequest request){
        logger.debug("save方法:,,Controller:{},,healthtips:{}",this.getClass().getName(),healthtips.toString());

        String role = String.valueOf(request.getSession().getAttribute("role"));
        if(false)
            return R.error(511,"永远不会进入");

        Wrapper<HealthtipsEntity> queryWrapper = new EntityWrapper<HealthtipsEntity>()
            .eq("healthtips_name", healthtips.getHealthtipsName())
            .eq("healthtips_types", healthtips.getHealthtipsTypes())
            ;

        logger.info("sql语句:"+queryWrapper.getSqlSegment());
        HealthtipsEntity healthtipsEntity = healthtipsService.selectOne(queryWrapper);
        if(healthtipsEntity==null){
            healthtips.setInsertTime(new Date());
            healthtips.setCreateTime(new Date());
            healthtipsService.insert(healthtips);
            return R.ok();
        }else {
            return R.error(511,"表中有相同数据");
        }
    }

    /**
    * 后端修改
    */
    @RequestMapping("/update")
    public R update(@RequestBody HealthtipsEntity healthtips, HttpServletRequest request) throws NoSuchFieldException, ClassNotFoundException, IllegalAccessException, InstantiationException {
        logger.debug("update方法:,,Controller:{},,healthtips:{}",this.getClass().getName(),healthtips.toString());
        HealthtipsEntity oldHealthtipsEntity = healthtipsService.selectById(healthtips.getId());//查询原先数据

        String role = String.valueOf(request.getSession().getAttribute("role"));
//        if(false)
//            return R.error(511,"永远不会进入");
        if("".equals(healthtips.getHealthtipsPhoto()) || "null".equals(healthtips.getHealthtipsPhoto())){
                healthtips.setHealthtipsPhoto(null);
        }

            healthtipsService.updateById(healthtips);//根据id更新
            return R.ok();
    }



    /**
    * 删除
    */
    @RequestMapping("/delete")
    public R delete(@RequestBody Integer[] ids, HttpServletRequest request){
        logger.debug("delete:,,Controller:{},,ids:{}",this.getClass().getName(),ids.toString());
        List<HealthtipsEntity> oldHealthtipsList =healthtipsService.selectBatchIds(Arrays.asList(ids));//要删除的数据
        healthtipsService.deleteBatchIds(Arrays.asList(ids));

        return R.ok();
    }


    /**
     * 批量上传
     */
    @RequestMapping("/batchInsert")
    public R save( String fileName, HttpServletRequest request){
        logger.debug("batchInsert方法:,,Controller:{},,fileName:{}",this.getClass().getName(),fileName);
        Integer usersId = Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId")));
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        try {
            List<HealthtipsEntity> healthtipsList = new ArrayList<>();//上传的东西
            Map<String, List<String>> seachFields= new HashMap<>();//要查询的字段
            Date date = new Date();
            int lastIndexOf = fileName.lastIndexOf(".");
            if(lastIndexOf == -1){
                return R.error(511,"该文件没有后缀");
            }else{
                String suffix = fileName.substring(lastIndexOf);
                if(!".xls".equals(suffix)){
                    return R.error(511,"只支持后缀为xls的excel文件");
                }else{
                    URL resource = this.getClass().getClassLoader().getResource("static/upload/" + fileName);//获取文件路径
                    File file = new File(resource.getFile());
                    if(!file.exists()){
                        return R.error(511,"找不到上传文件，请联系管理员");
                    }else{
                        List<List<String>> dataList = PoiUtil.poiImport(file.getPath());//读取xls文件
                        dataList.remove(0);//删除第一行，因为第一行是提示
                        for(List<String> data:dataList){
                            //循环
                            HealthtipsEntity healthtipsEntity = new HealthtipsEntity();
//                            healthtipsEntity.setHealthtipsName(data.get(0));                    //贴士标题 要改的
//                            healthtipsEntity.setHealthtipsTypes(Integer.valueOf(data.get(0)));   //贴士类型 要改的
//                            healthtipsEntity.setHealthtipsPhoto("");//详情和图片
//                            healthtipsEntity.setInsertTime(date);//时间
//                            healthtipsEntity.setHealthtipsContent("");//详情和图片
//                            healthtipsEntity.setCreateTime(date);//时间
                            healthtipsList.add(healthtipsEntity);


                            //把要查询是否重复的字段放入map中
                        }

                        //查询是否重复
                        healthtipsService.insertBatch(healthtipsList);
                        return R.ok();
                    }
                }
            }
        }catch (Exception e){
            e.printStackTrace();
            return R.error(511,"批量插入数据异常，请联系管理员");
        }
    }




    /**
    * 前端列表
    */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, HttpServletRequest request){
        logger.debug("list方法:,,Controller:{},,params:{}",this.getClass().getName(),JSONObject.toJSONString(params));

        CommonUtil.checkMap(params);
        PageUtils page = healthtipsService.queryPage(params);

        //字典表数据转换
        List<HealthtipsView> list =(List<HealthtipsView>)page.getList();
        for(HealthtipsView c:list)
            dictionaryService.dictionaryConvert(c, request); //修改对应字典表字段

        return R.ok().put("data", page);
    }

    /**
    * 前端详情
    */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id, HttpServletRequest request){
        logger.debug("detail方法:,,Controller:{},,id:{}",this.getClass().getName(),id);
        HealthtipsEntity healthtips = healthtipsService.selectById(id);
            if(healthtips !=null){


                //entity转view
                HealthtipsView view = new HealthtipsView();
                BeanUtils.copyProperties( healthtips , view );//把实体数据重构到view中

                //修改对应字典表字段
                dictionaryService.dictionaryConvert(view, request);
                return R.ok().put("data", view);
            }else {
                return R.error(511,"查不到数据");
            }
    }


    /**
    * 前端保存
    */
    @RequestMapping("/add")
    public R add(@RequestBody HealthtipsEntity healthtips, HttpServletRequest request){
        logger.debug("add方法:,,Controller:{},,healthtips:{}",this.getClass().getName(),healthtips.toString());
        Wrapper<HealthtipsEntity> queryWrapper = new EntityWrapper<HealthtipsEntity>()
            .eq("healthtips_name", healthtips.getHealthtipsName())
            .eq("healthtips_types", healthtips.getHealthtipsTypes())
//            .notIn("healthtips_types", new Integer[]{102})
            ;
        logger.info("sql语句:"+queryWrapper.getSqlSegment());
        HealthtipsEntity healthtipsEntity = healthtipsService.selectOne(queryWrapper);
        if(healthtipsEntity==null){
            healthtips.setInsertTime(new Date());
            healthtips.setCreateTime(new Date());
        healthtipsService.insert(healthtips);

            return R.ok();
        }else {
            return R.error(511,"表中有相同数据");
        }
    }

}

