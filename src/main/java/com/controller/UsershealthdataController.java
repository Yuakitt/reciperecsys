
package com.controller;

import java.io.File;
import java.net.URL;
import java.text.SimpleDateFormat;
import com.alibaba.fastjson.JSONObject;
import java.util.*;
import org.springframework.beans.BeanUtils;
import javax.servlet.http.HttpServletRequest;

import com.service.TokenService;
import com.utils.*;

import com.service.DictionaryService;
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

/**
 * 体检记录
 * 后端接口
 * @author
 * @email
*/
@RestController
@Controller
@RequestMapping("/usershealthdata")
public class UsershealthdataController {
    private static final Logger logger = LoggerFactory.getLogger(UsershealthdataController.class);

    private static final String TABLE_NAME = "usershealthdata";

    @Autowired
    private UsershealthdataService usershealthdataService;


    @Autowired
    private TokenService tokenService;

    @Autowired
    private DictionaryService dictionaryService;//字典
    @Autowired
    private ForumService forumService;//论坛
    @Autowired
    private HealthtipsService healthtipsService;//健康贴士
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
        params.put("usershealthdataDeleteStart",1);params.put("usershealthdataDeleteEnd",1);
        CommonUtil.checkMap(params);
        PageUtils page = usershealthdataService.queryPage(params);

        //字典表数据转换
        List<UsershealthdataView> list =(List<UsershealthdataView>)page.getList();
        for(UsershealthdataView c:list){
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
        UsershealthdataEntity usershealthdata = usershealthdataService.selectById(id);
        if(usershealthdata !=null){
            //entity转view
            UsershealthdataView view = new UsershealthdataView();
            BeanUtils.copyProperties( usershealthdata , view );//把实体数据重构到view中
            //级联表 用户
            //级联表
            UsersEntity users = usersService.selectById(usershealthdata.getUsersId());
            if(users != null){
            BeanUtils.copyProperties( users , view ,new String[]{ "id", "createTime", "insertTime", "updateTime", "usersId"});//把级联的数据添加到view中,并排除id和创建时间字段,当前表的级联注册表
            view.setUsersId(users.getId());
            }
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
    public R save(@RequestBody UsershealthdataEntity usershealthdata, HttpServletRequest request){
        logger.debug("save方法:,,Controller:{},,usershealthdata:{}",this.getClass().getName(),usershealthdata.toString());

        String role = String.valueOf(request.getSession().getAttribute("role"));
        if(false)
            return R.error(511,"永远不会进入");
        else if("用户".equals(role))
            usershealthdata.setUsersId(Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId"))));

        if(usershealthdata.getTizhongNum() != null && usershealthdata.getUsershealthdataNum() != null){
            double v = usershealthdata.getTizhongNum() / (usershealthdata.getUsershealthdataNum() * usershealthdata.getUsershealthdataNum());
            if(v <= 18.4){//消瘦
                usershealthdata.setShentiTypes(1);
            }else if(v>=18.5 && v<=23.9){
                usershealthdata.setShentiTypes(2);
            }else if(v>=24 && v<=27.9){
                usershealthdata.setShentiTypes(3);
            }else{
                usershealthdata.setShentiTypes(4);
            }
        }
        usershealthdata.setUsershealthdataDelete(1);
        usershealthdata.setInsertTime(new Date());
            usershealthdata.setCreateTime(new Date());
            usershealthdataService.insert(usershealthdata);
            return R.ok();
    }

    /**
    * 后端修改
    */
    @RequestMapping("/update")
    public R update(@RequestBody UsershealthdataEntity usershealthdata, HttpServletRequest request) throws NoSuchFieldException, ClassNotFoundException, IllegalAccessException, InstantiationException {
        logger.debug("update方法:,,Controller:{},,usershealthdata:{}",this.getClass().getName(),usershealthdata.toString());
        UsershealthdataEntity oldUsershealthdataEntity = usershealthdataService.selectById(usershealthdata.getId());//查询原先数据

        String role = String.valueOf(request.getSession().getAttribute("role"));
//        if(false)
//            return R.error(511,"永远不会进入");
//        else if("用户".equals(role))
//            usershealthdata.setUsersId(Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId"))));
        if("".equals(usershealthdata.getRecipePhoto()) || "null".equals(usershealthdata.getRecipePhoto())){
                usershealthdata.setRecipePhoto(null);
        }

            usershealthdataService.updateById(usershealthdata);//根据id更新
            return R.ok();
    }



    /**
    * 删除
    */
    @RequestMapping("/delete")
    public R delete(@RequestBody Integer[] ids, HttpServletRequest request){
        logger.debug("delete:,,Controller:{},,ids:{}",this.getClass().getName(),ids.toString());
        List<UsershealthdataEntity> oldUsershealthdataList =usershealthdataService.selectBatchIds(Arrays.asList(ids));//要删除的数据
        ArrayList<UsershealthdataEntity> list = new ArrayList<>();
        for(Integer id:ids){
            UsershealthdataEntity usershealthdataEntity = new UsershealthdataEntity();
            usershealthdataEntity.setId(id);
            usershealthdataEntity.setUsershealthdataDelete(2);
            list.add(usershealthdataEntity);
        }
        if(list != null && list.size() >0){
            usershealthdataService.updateBatchById(list);
        }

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
            List<UsershealthdataEntity> usershealthdataList = new ArrayList<>();//上传的东西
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
                            UsershealthdataEntity usershealthdataEntity = new UsershealthdataEntity();
//                            usershealthdataEntity.setUsersId(Integer.valueOf(data.get(0)));   //用户 要改的
//                            usershealthdataEntity.setUsershealthdataNum(data.get(0));                    //当前身高 要改的
//                            usershealthdataEntity.setTizhongNum(data.get(0));                    //当前体重 要改的
//                            usershealthdataEntity.setShentiTypes(Integer.valueOf(data.get(0)));   //身体状况 要改的
//                            usershealthdataEntity.setRecipePhoto("");//详情和图片
//                            usershealthdataEntity.setUsershealthdataContent("");//详情和图片
//                            usershealthdataEntity.setUsershealthdataTime(sdf.parse(data.get(0)));          //下次体检时间 要改的
//                            usershealthdataEntity.setUsershealthdataDelete(1);//逻辑删除字段
//                            usershealthdataEntity.setInsertTime(date);//时间
//                            usershealthdataEntity.setCreateTime(date);//时间
                            usershealthdataList.add(usershealthdataEntity);


                            //把要查询是否重复的字段放入map中
                        }

                        //查询是否重复
                        usershealthdataService.insertBatch(usershealthdataList);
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
        PageUtils page = usershealthdataService.queryPage(params);

        //字典表数据转换
        List<UsershealthdataView> list =(List<UsershealthdataView>)page.getList();
        for(UsershealthdataView c:list)
            dictionaryService.dictionaryConvert(c, request); //修改对应字典表字段

        return R.ok().put("data", page);
    }

    /**
    * 前端详情
    */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id, HttpServletRequest request){
        logger.debug("detail方法:,,Controller:{},,id:{}",this.getClass().getName(),id);
        UsershealthdataEntity usershealthdata = usershealthdataService.selectById(id);
            if(usershealthdata !=null){


                //entity转view
                UsershealthdataView view = new UsershealthdataView();
                BeanUtils.copyProperties( usershealthdata , view );//把实体数据重构到view中

                //级联表
                    UsersEntity users = usersService.selectById(usershealthdata.getUsersId());
                if(users != null){
                    BeanUtils.copyProperties( users , view ,new String[]{ "id", "createDate"});//把级联的数据添加到view中,并排除id和创建时间字段
                    view.setUsersId(users.getId());
                }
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
    public R add(@RequestBody UsershealthdataEntity usershealthdata, HttpServletRequest request){
        logger.debug("add方法:,,Controller:{},,usershealthdata:{}",this.getClass().getName(),usershealthdata.toString());
        Wrapper<UsershealthdataEntity> queryWrapper = new EntityWrapper<UsershealthdataEntity>()
            .eq("users_id", usershealthdata.getUsersId())
            .eq("shenti_types", usershealthdata.getShentiTypes())
            .eq("usershealthdata_delete", usershealthdata.getUsershealthdataDelete())
//            .notIn("usershealthdata_types", new Integer[]{102})
            ;
        logger.info("sql语句:"+queryWrapper.getSqlSegment());
        UsershealthdataEntity usershealthdataEntity = usershealthdataService.selectOne(queryWrapper);
        if(usershealthdataEntity==null){
            usershealthdata.setUsershealthdataDelete(1);
            usershealthdata.setInsertTime(new Date());
            usershealthdata.setCreateTime(new Date());
        usershealthdataService.insert(usershealthdata);

            return R.ok();
        }else {
            return R.error(511,"表中有相同数据");
        }
    }

}

