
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
 * 健康食谱留言
 * 后端接口
 * @author
 * @email
*/
@RestController
@Controller
@RequestMapping("/recipeComment")
public class RecipeCommentController {
    private static final Logger logger = LoggerFactory.getLogger(RecipeCommentController.class);

    private static final String TABLE_NAME = "recipeComment";

    @Autowired
    private RecipeCommentService recipeCommentService;


    @Autowired
    private TokenService tokenService;

    @Autowired
    private DictionaryService dictionaryService;//字典
    @Autowired
    private ForumService forumService;//论坛
    @Autowired
    private UsershealthdataService usershealthdataService;//体检记录
    @Autowired
    private HealthtipsService healthtipsService;//健康贴士
    @Autowired
    private DailyplanService dailyplanService;//每日计划
    @Autowired
    private RecipeService recipeService;//健康食谱
    @Autowired
    private RecipeCollectionService recipeCollectionService;//健康食谱收藏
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
        PageUtils page = recipeCommentService.queryPage(params);

        //字典表数据转换
        List<RecipeCommentView> list =(List<RecipeCommentView>)page.getList();
        for(RecipeCommentView c:list){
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
        RecipeCommentEntity recipeComment = recipeCommentService.selectById(id);
        if(recipeComment !=null){
            //entity转view
            RecipeCommentView view = new RecipeCommentView();
            BeanUtils.copyProperties( recipeComment , view );//把实体数据重构到view中
            //级联表 健康食谱
            //级联表
            RecipeEntity recipe = recipeService.selectById(recipeComment.getRecipeId());
            if(recipe != null){
            BeanUtils.copyProperties( recipe , view ,new String[]{ "id", "createTime", "insertTime", "updateTime", "usersId"});//把级联的数据添加到view中,并排除id和创建时间字段,当前表的级联注册表
            view.setRecipeId(recipe.getId());
            }
            //级联表 用户
            //级联表
            UsersEntity users = usersService.selectById(recipeComment.getUsersId());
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
    public R save(@RequestBody RecipeCommentEntity recipeComment, HttpServletRequest request){
        logger.debug("save方法:,,Controller:{},,recipeComment:{}",this.getClass().getName(),recipeComment.toString());

        String role = String.valueOf(request.getSession().getAttribute("role"));
        if(false)
            return R.error(511,"永远不会进入");
        else if("用户".equals(role))
            recipeComment.setUsersId(Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId"))));

        recipeComment.setCreateTime(new Date());
        recipeComment.setInsertTime(new Date());
        recipeCommentService.insert(recipeComment);

        return R.ok();
    }

    /**
    * 后端修改
    */
    @RequestMapping("/update")
    public R update(@RequestBody RecipeCommentEntity recipeComment, HttpServletRequest request) throws NoSuchFieldException, ClassNotFoundException, IllegalAccessException, InstantiationException {
        logger.debug("update方法:,,Controller:{},,recipeComment:{}",this.getClass().getName(),recipeComment.toString());
        RecipeCommentEntity oldRecipeCommentEntity = recipeCommentService.selectById(recipeComment.getId());//查询原先数据

        String role = String.valueOf(request.getSession().getAttribute("role"));
//        if(false)
//            return R.error(511,"永远不会进入");
//        else if("用户".equals(role))
//            recipeComment.setUsersId(Integer.valueOf(String.valueOf(request.getSession().getAttribute("userId"))));
        recipeComment.setUpdateTime(new Date());

            recipeCommentService.updateById(recipeComment);//根据id更新
            return R.ok();
    }



    /**
    * 删除
    */
    @RequestMapping("/delete")
    public R delete(@RequestBody Integer[] ids, HttpServletRequest request){
        logger.debug("delete:,,Controller:{},,ids:{}",this.getClass().getName(),ids.toString());
        List<RecipeCommentEntity> oldRecipeCommentList =recipeCommentService.selectBatchIds(Arrays.asList(ids));//要删除的数据
        recipeCommentService.deleteBatchIds(Arrays.asList(ids));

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
            List<RecipeCommentEntity> recipeCommentList = new ArrayList<>();//上传的东西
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
                            RecipeCommentEntity recipeCommentEntity = new RecipeCommentEntity();
//                            recipeCommentEntity.setRecipeId(Integer.valueOf(data.get(0)));   //健康食谱 要改的
//                            recipeCommentEntity.setUsersId(Integer.valueOf(data.get(0)));   //用户 要改的
//                            recipeCommentEntity.setRecipeCommentText(data.get(0));                    //留言内容 要改的
//                            recipeCommentEntity.setInsertTime(date);//时间
//                            recipeCommentEntity.setReplyText(data.get(0));                    //回复内容 要改的
//                            recipeCommentEntity.setUpdateTime(sdf.parse(data.get(0)));          //回复时间 要改的
//                            recipeCommentEntity.setCreateTime(date);//时间
                            recipeCommentList.add(recipeCommentEntity);


                            //把要查询是否重复的字段放入map中
                        }

                        //查询是否重复
                        recipeCommentService.insertBatch(recipeCommentList);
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
        PageUtils page = recipeCommentService.queryPage(params);

        //字典表数据转换
        List<RecipeCommentView> list =(List<RecipeCommentView>)page.getList();
        for(RecipeCommentView c:list)
            dictionaryService.dictionaryConvert(c, request); //修改对应字典表字段

        return R.ok().put("data", page);
    }

    /**
    * 前端详情
    */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id, HttpServletRequest request){
        logger.debug("detail方法:,,Controller:{},,id:{}",this.getClass().getName(),id);
        RecipeCommentEntity recipeComment = recipeCommentService.selectById(id);
            if(recipeComment !=null){


                //entity转view
                RecipeCommentView view = new RecipeCommentView();
                BeanUtils.copyProperties( recipeComment , view );//把实体数据重构到view中

                //级联表
                    RecipeEntity recipe = recipeService.selectById(recipeComment.getRecipeId());
                if(recipe != null){
                    BeanUtils.copyProperties( recipe , view ,new String[]{ "id", "createDate"});//把级联的数据添加到view中,并排除id和创建时间字段
                    view.setRecipeId(recipe.getId());
                }
                //级联表
                    UsersEntity users = usersService.selectById(recipeComment.getUsersId());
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
    public R add(@RequestBody RecipeCommentEntity recipeComment, HttpServletRequest request){
        logger.debug("add方法:,,Controller:{},,recipeComment:{}",this.getClass().getName(),recipeComment.toString());
        recipeComment.setCreateTime(new Date());
        recipeComment.setInsertTime(new Date());
        recipeCommentService.insert(recipeComment);

            return R.ok();
        }

}

