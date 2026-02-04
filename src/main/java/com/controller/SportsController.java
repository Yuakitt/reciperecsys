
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
 * 运动教程
 * 后端接口
 * @author
 * @email
*/
@RestController
@Controller
@RequestMapping("/sports")
public class SportsController {
    private static final Logger logger = LoggerFactory.getLogger(SportsController.class);

    private static final String TABLE_NAME = "sports";

    @Autowired
    private SportsService sportsService;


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
    private RecipeCommentService recipeCommentService;//健康食谱留言
    @Autowired
    private NewsService newsService;//公告信息
    @Autowired
    private MedicineService medicineService;//药品信息
    @Autowired
    private UsersService usersService;//用户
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
        params.put("sportsDeleteStart",1);params.put("sportsDeleteEnd",1);
        CommonUtil.checkMap(params);
        PageUtils page = sportsService.queryPage(params);

        //字典表数据转换
        List<SportsView> list =(List<SportsView>)page.getList();
        for(SportsView c:list){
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
        SportsEntity sports = sportsService.selectById(id);
        if(sports !=null){
            //entity转view
            SportsView view = new SportsView();
            BeanUtils.copyProperties( sports , view );//把实体数据重构到view中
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
    public R save(@RequestBody SportsEntity sports, HttpServletRequest request){
        logger.debug("save方法:,,Controller:{},,sports:{}",this.getClass().getName(),sports.toString());

        String role = String.valueOf(request.getSession().getAttribute("role"));
        if(false)
            return R.error(511,"永远不会进入");

        Wrapper<SportsEntity> queryWrapper = new EntityWrapper<SportsEntity>()
            .eq("sports_name", sports.getSportsName())
            .eq("sports_types", sports.getSportsTypes())
            .eq("sports_video", sports.getSportsVideo())
            .eq("sports_num", sports.getSportsNum())
            .eq("zan_number", sports.getZanNumber())
            .eq("cai_number", sports.getCaiNumber())
            .eq("sports_delete", sports.getSportsDelete())
            ;

        logger.info("sql语句:"+queryWrapper.getSqlSegment());
        SportsEntity sportsEntity = sportsService.selectOne(queryWrapper);
        if(sportsEntity==null){
            sports.setSportsDelete(1);
            sports.setInsertTime(new Date());
            sports.setCreateTime(new Date());
            sportsService.insert(sports);
            return R.ok();
        }else {
            return R.error(511,"表中有相同数据");
        }
    }

    /**
    * 后端修改
    */
    @RequestMapping("/update")
    public R update(@RequestBody SportsEntity sports, HttpServletRequest request) throws NoSuchFieldException, ClassNotFoundException, IllegalAccessException, InstantiationException {
        logger.debug("update方法:,,Controller:{},,sports:{}",this.getClass().getName(),sports.toString());
        SportsEntity oldSportsEntity = sportsService.selectById(sports.getId());//查询原先数据

        String role = String.valueOf(request.getSession().getAttribute("role"));
//        if(false)
//            return R.error(511,"永远不会进入");
        if("".equals(sports.getSportsPhoto()) || "null".equals(sports.getSportsPhoto())){
                sports.setSportsPhoto(null);
        }
        if("".equals(sports.getSportsVideo()) || "null".equals(sports.getSportsVideo())){
                sports.setSportsVideo(null);
        }

            sportsService.updateById(sports);//根据id更新
            return R.ok();
    }



    /**
    * 删除
    */
    @RequestMapping("/delete")
    public R delete(@RequestBody Integer[] ids, HttpServletRequest request){
        logger.debug("delete:,,Controller:{},,ids:{}",this.getClass().getName(),ids.toString());
        List<SportsEntity> oldSportsList =sportsService.selectBatchIds(Arrays.asList(ids));//要删除的数据
        ArrayList<SportsEntity> list = new ArrayList<>();
        for(Integer id:ids){
            SportsEntity sportsEntity = new SportsEntity();
            sportsEntity.setId(id);
            sportsEntity.setSportsDelete(2);
            list.add(sportsEntity);
        }
        if(list != null && list.size() >0){
            sportsService.updateBatchById(list);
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
            List<SportsEntity> sportsList = new ArrayList<>();//上传的东西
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
                            SportsEntity sportsEntity = new SportsEntity();
//                            sportsEntity.setSportsName(data.get(0));                    //标题 要改的
//                            sportsEntity.setSportsPhoto("");//详情和图片
//                            sportsEntity.setSportsTypes(Integer.valueOf(data.get(0)));   //运动类型 要改的
//                            sportsEntity.setSportsVideo(data.get(0));                    //运动视频 要改的
//                            sportsEntity.setSportsNum(Integer.valueOf(data.get(0)));   //消耗热量 要改的
//                            sportsEntity.setZanNumber(Integer.valueOf(data.get(0)));   //赞 要改的
//                            sportsEntity.setCaiNumber(Integer.valueOf(data.get(0)));   //踩 要改的
//                            sportsEntity.setSportsContent("");//详情和图片
//                            sportsEntity.setSportsDelete(1);//逻辑删除字段
//                            sportsEntity.setInsertTime(date);//时间
//                            sportsEntity.setCreateTime(date);//时间
                            sportsList.add(sportsEntity);


                            //把要查询是否重复的字段放入map中
                        }

                        //查询是否重复
                        sportsService.insertBatch(sportsList);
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
    * 个性推荐
    */
    @IgnoreAuth
    @RequestMapping("/gexingtuijian")
    public R gexingtuijian(@RequestParam Map<String, Object> params, HttpServletRequest request){
        logger.debug("gexingtuijian方法:,,Controller:{},,params:{}",this.getClass().getName(),JSONObject.toJSONString(params));
        CommonUtil.checkMap(params);
        List<SportsView> returnSportsViewList = new ArrayList<>();

        //查看收藏
        Map<String, Object> params1 = new HashMap<>(params);params1.put("sort","id");params1.put("usersId",request.getSession().getAttribute("userId"));
        PageUtils pageUtils = sportsCollectionService.queryPage(params1);
        List<SportsCollectionView> collectionViewsList =(List<SportsCollectionView>)pageUtils.getList();
        Map<Integer,Integer> typeMap=new HashMap<>();//购买的类型list
        for(SportsCollectionView collectionView:collectionViewsList){
            Integer sportsTypes = collectionView.getSportsTypes();
            if(typeMap.containsKey(sportsTypes)){
                typeMap.put(sportsTypes,typeMap.get(sportsTypes)+1);
            }else{
                typeMap.put(sportsTypes,1);
            }
        }
        List<Integer> typeList = new ArrayList<>();//排序后的有序的类型 按最多到最少
        typeMap.entrySet().stream().sorted((o1, o2) -> o2.getValue() - o1.getValue()).forEach(e -> typeList.add(e.getKey()));//排序
        Integer limit = Integer.valueOf(String.valueOf(params.get("limit")));
        for(Integer type:typeList){
            Map<String, Object> params2 = new HashMap<>(params);params2.put("sportsTypes",type);
            PageUtils pageUtils1 = sportsService.queryPage(params2);
            List<SportsView> sportsViewList =(List<SportsView>)pageUtils1.getList();
            returnSportsViewList.addAll(sportsViewList);
            if(returnSportsViewList.size()>= limit) break;//返回的推荐数量大于要的数量 跳出循环
        }
        //正常查询出来商品,用于补全推荐缺少的数据
        PageUtils page = sportsService.queryPage(params);
        if(returnSportsViewList.size()<limit){//返回数量还是小于要求数量
            int toAddNum = limit - returnSportsViewList.size();//要添加的数量
            List<SportsView> sportsViewList =(List<SportsView>)page.getList();
            for(SportsView sportsView:sportsViewList){
                Boolean addFlag = true;
                for(SportsView returnSportsView:returnSportsViewList){
                    if(returnSportsView.getId().intValue() ==sportsView.getId().intValue()) addFlag=false;//返回的数据中已存在此商品
                }
                if(addFlag){
                    toAddNum=toAddNum-1;
                    returnSportsViewList.add(sportsView);
                    if(toAddNum==0) break;//够数量了
                }
            }
        }else {
            returnSportsViewList = returnSportsViewList.subList(0, limit);
        }

        for(SportsView c:returnSportsViewList)
            dictionaryService.dictionaryConvert(c, request);
        page.setList(returnSportsViewList);
        return R.ok().put("data", page);
    }

    /**
    * 前端列表
    */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, HttpServletRequest request){
        logger.debug("list方法:,,Controller:{},,params:{}",this.getClass().getName(),JSONObject.toJSONString(params));

        CommonUtil.checkMap(params);
        PageUtils page = sportsService.queryPage(params);

        //字典表数据转换
        List<SportsView> list =(List<SportsView>)page.getList();
        for(SportsView c:list)
            dictionaryService.dictionaryConvert(c, request); //修改对应字典表字段

        return R.ok().put("data", page);
    }

    /**
    * 前端详情
    */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id, HttpServletRequest request){
        logger.debug("detail方法:,,Controller:{},,id:{}",this.getClass().getName(),id);
        SportsEntity sports = sportsService.selectById(id);
            if(sports !=null){


                //entity转view
                SportsView view = new SportsView();
                BeanUtils.copyProperties( sports , view );//把实体数据重构到view中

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
    public R add(@RequestBody SportsEntity sports, HttpServletRequest request){
        logger.debug("add方法:,,Controller:{},,sports:{}",this.getClass().getName(),sports.toString());
        Wrapper<SportsEntity> queryWrapper = new EntityWrapper<SportsEntity>()
            .eq("sports_name", sports.getSportsName())
            .eq("sports_types", sports.getSportsTypes())
            .eq("sports_video", sports.getSportsVideo())
            .eq("sports_num", sports.getSportsNum())
            .eq("zan_number", sports.getZanNumber())
            .eq("cai_number", sports.getCaiNumber())
            .eq("sports_delete", sports.getSportsDelete())
//            .notIn("sports_types", new Integer[]{102})
            ;
        logger.info("sql语句:"+queryWrapper.getSqlSegment());
        SportsEntity sportsEntity = sportsService.selectOne(queryWrapper);
        if(sportsEntity==null){
                sports.setZanNumber(1);
                sports.setCaiNumber(1);
            sports.setSportsDelete(1);
            sports.setInsertTime(new Date());
            sports.setCreateTime(new Date());
        sportsService.insert(sports);

            return R.ok();
        }else {
            return R.error(511,"表中有相同数据");
        }
    }

}

