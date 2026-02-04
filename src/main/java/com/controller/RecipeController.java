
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
import java.util.stream.Collectors;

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
 * 健康食谱
 * 后端接口
 * @author
 * @email
*/
@RestController
@Controller
@RequestMapping("/recipe")
public class RecipeController {
    private static final Logger logger = LoggerFactory.getLogger(RecipeController.class);

    private static final String TABLE_NAME = "recipe";

    @Autowired
    private RecipeService recipeService;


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
        params.put("recipeDeleteStart",1);params.put("recipeDeleteEnd",1);
        CommonUtil.checkMap(params);
        PageUtils page = recipeService.queryPage(params);

        //字典表数据转换
        List<RecipeView> list =(List<RecipeView>)page.getList();
        for(RecipeView c:list){
            //修改对应字典表字段
            dictionaryService.dictionaryConvert(c, request);
        }
        return R.ok().put("data", page);
    }

    /**
    * 后端详情
    */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Integer id, HttpServletRequest request){
        logger.debug("info方法:,,Controller:{},,id:{}",this.getClass().getName(),id);
        RecipeEntity recipe = recipeService.selectById(id);
        if(recipe !=null){
            //entity转view
            RecipeView view = new RecipeView();
            BeanUtils.copyProperties( recipe , view );//把实体数据重构到view中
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
    public R save(@RequestBody RecipeEntity recipe, HttpServletRequest request){
        logger.debug("save方法:,,Controller:{},,recipe:{}",this.getClass().getName(),recipe.toString());

        String role = String.valueOf(request.getSession().getAttribute("role"));
        if(false)
            return R.error(511,"永远不会进入");

        Wrapper<RecipeEntity> queryWrapper = new EntityWrapper<RecipeEntity>()
            .eq("recipe_name", recipe.getRecipeName())
            .eq("recipe_types", recipe.getRecipeTypes())
            .eq("recipe_num", recipe.getRecipeNum())
            .eq("zan_number", recipe.getZanNumber())
            .eq("cai_number", recipe.getCaiNumber())
            .eq("recipe_delete", recipe.getRecipeDelete())
            ;

        logger.info("sql语句:"+queryWrapper.getSqlSegment());
        RecipeEntity recipeEntity = recipeService.selectOne(queryWrapper);
        if(recipeEntity==null){
            recipe.setRecipeDelete(1);
            recipe.setInsertTime(new Date());
            recipe.setCreateTime(new Date());
            recipeService.insert(recipe);
            return R.ok();
        }else {
            return R.error(511,"表中有相同数据");
        }
    }

    /**
    * 后端修改
    */
    @RequestMapping("/update")
    public R update(@RequestBody RecipeEntity recipe, HttpServletRequest request) throws NoSuchFieldException, ClassNotFoundException, IllegalAccessException, InstantiationException {
        logger.debug("update方法:,,Controller:{},,recipe:{}",this.getClass().getName(),recipe.toString());
        RecipeEntity oldRecipeEntity = recipeService.selectById(recipe.getId());//查询原先数据

        String role = String.valueOf(request.getSession().getAttribute("role"));
//        if(false)
//            return R.error(511,"永远不会进入");
        if("".equals(recipe.getRecipePhoto()) || "null".equals(recipe.getRecipePhoto())){
                recipe.setRecipePhoto(null);
        }

            recipeService.updateById(recipe);//根据id更新
            return R.ok();
    }



    /**
    * 删除
    */
    @RequestMapping("/delete")
    public R delete(@RequestBody Integer[] ids, HttpServletRequest request){
        logger.debug("delete:,,Controller:{},,ids:{}",this.getClass().getName(),ids.toString());
        List<RecipeEntity> oldRecipeList =recipeService.selectBatchIds(Arrays.asList(ids));//要删除的数据
        ArrayList<RecipeEntity> list = new ArrayList<>();
        for(Integer id:ids){
            RecipeEntity recipeEntity = new RecipeEntity();
            recipeEntity.setId(id);
            recipeEntity.setRecipeDelete(2);
            list.add(recipeEntity);
        }
        if(list != null && list.size() >0){
            recipeService.updateBatchById(list);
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
            List<RecipeEntity> recipeList = new ArrayList<>();//上传的东西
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
                            RecipeEntity recipeEntity = new RecipeEntity();
//                            recipeEntity.setRecipeName(data.get(0));                    //食谱标题 要改的
//                            recipeEntity.setRecipePhoto("");//详情和图片
//                            recipeEntity.setRecipeTypes(Integer.valueOf(data.get(0)));   //食谱类型 要改的
//                            recipeEntity.setRecipeNum(Integer.valueOf(data.get(0)));   //所含热量 要改的
//                            recipeEntity.setZanNumber(Integer.valueOf(data.get(0)));   //赞 要改的
//                            recipeEntity.setCaiNumber(Integer.valueOf(data.get(0)));   //踩 要改的
//                            recipeEntity.setRecipeContent("");//详情和图片
//                            recipeEntity.setRecipeDelete(1);//逻辑删除字段
//                            recipeEntity.setInsertTime(date);//时间
//                            recipeEntity.setCreateTime(date);//时间
                            recipeList.add(recipeEntity);


                            //把要查询是否重复的字段放入map中
                        }

                        //查询是否重复
                        recipeService.insertBatch(recipeList);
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
        List<RecipeView> returnRecipeViewList = new ArrayList<>();

        //查看收藏
        Map<String, Object> params1 = new HashMap<>(params);params1.put("sort","id");params1.put("usersId",request.getSession().getAttribute("userId"));
        PageUtils pageUtils = recipeCollectionService.queryPage(params1);
        List<RecipeCollectionView> collectionViewsList =(List<RecipeCollectionView>)pageUtils.getList();
        Map<Integer,Integer> typeMap=new HashMap<>();//购买的类型list
        for(RecipeCollectionView collectionView:collectionViewsList){
            Integer recipeTypes = collectionView.getRecipeTypes();
            if(typeMap.containsKey(recipeTypes)){
                typeMap.put(recipeTypes,typeMap.get(recipeTypes)+1);
            }else{
                typeMap.put(recipeTypes,1);
            }
        }
        List<Integer> typeList = new ArrayList<>();//排序后的有序的类型 按最多到最少
        typeMap.entrySet().stream().sorted((o1, o2) -> o2.getValue() - o1.getValue()).forEach(e -> typeList.add(e.getKey()));//排序
        Integer limit = Integer.valueOf(String.valueOf(params.get("limit")));
        for(Integer type:typeList){
            Map<String, Object> params2 = new HashMap<>(params);params2.put("recipeTypes",type);
            PageUtils pageUtils1 = recipeService.queryPage(params2);
            List<RecipeView> recipeViewList =(List<RecipeView>)pageUtils1.getList();
            returnRecipeViewList.addAll(recipeViewList);
            if(returnRecipeViewList.size()>= limit) break;//返回的推荐数量大于要的数量 跳出循环
        }
        //正常查询出来商品,用于补全推荐缺少的数据
        PageUtils page = recipeService.queryPage(params);
        if(returnRecipeViewList.size()<limit){//返回数量还是小于要求数量
            int toAddNum = limit - returnRecipeViewList.size();//要添加的数量
            List<RecipeView> recipeViewList =(List<RecipeView>)page.getList();
            for(RecipeView recipeView:recipeViewList){
                Boolean addFlag = true;
                for(RecipeView returnRecipeView:returnRecipeViewList){
                    if(returnRecipeView.getId().intValue() ==recipeView.getId().intValue()) addFlag=false;//返回的数据中已存在此商品
                }
                if(addFlag){
                    toAddNum=toAddNum-1;
                    returnRecipeViewList.add(recipeView);
                    if(toAddNum==0) break;//够数量了
                }
            }
        }else {
            returnRecipeViewList = returnRecipeViewList.subList(0, limit);
        }

        for(RecipeView c:returnRecipeViewList)
            dictionaryService.dictionaryConvert(c, request);
        page.setList(returnRecipeViewList);
        return R.ok().put("data", page);
    }

    /**
    * 前端列表
    */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, HttpServletRequest request){
        System.out.println("============");
        System.out.println(request.getSession().getAttribute("userId"));

        int totalCount = 0;
        int pageSize = 10;
        int currPage = 1;
        int tuijianNum = 6;


        if("6".equals(String.valueOf(params.get("limit")))){
            try {
                Object userIdObj = request.getSession().getAttribute("userId");
                Integer userId = null;
                
                // 安全地获取userId
                if (userIdObj != null && !"null".equals(String.valueOf(userIdObj))) {
                    try {
                        userId = Integer.valueOf(String.valueOf(userIdObj));
                    } catch (NumberFormatException e) {
                        logger.error("userId转换失败: " + userIdObj);
                    }
                }
                
                //冷启动,按点击量倒序
                EntityWrapper<RecipeEntity> entityWrapper = new EntityWrapper<>();
                entityWrapper.eq("recipe_delete", 1); // 只查询未删除的
                entityWrapper.orderBy("zan_number", false); // 按赞数倒序
                
                // 如果用户未登录或userId无效，直接返回按赞数排序的食谱
                if (userId == null || userId == 0) {
                    List<RecipeEntity> allList = recipeService.selectList(entityWrapper);
                    List<RecipeEntity> topList = allList.stream().limit(tuijianNum).collect(Collectors.toList());
                    PageUtils page = new PageUtils(topList, topList.size(), pageSize, currPage);
                    return R.ok().put("data", page);
                }

                // 尝试获取推荐
                List<Integer> list = recommendItems(userId);
                List<Integer> firstFive = new ArrayList<>();
                if (list != null && !list.isEmpty()) {
                    firstFive = new ArrayList<>(list.subList(0, Math.min(tuijianNum, list.size())));
                }

                System.out.println("推荐ID列表: " + firstFive);

                //无推荐,按赞数倒序推荐
                if(firstFive.isEmpty()){
                    List<RecipeEntity> allList = recipeService.selectList(entityWrapper);
                    List<RecipeEntity> topList = allList.stream().limit(tuijianNum).collect(Collectors.toList());
                    PageUtils page = new PageUtils(topList, topList.size(), pageSize, currPage);
                    return R.ok().put("data", page);
                }

                EntityWrapper<RecipeEntity> recipeEntityEntityWrapper = new EntityWrapper<>();
                recipeEntityEntityWrapper.eq("recipe_delete", 1);
                recipeEntityEntityWrapper.in("id",firstFive);
                List<RecipeEntity> list2 =  recipeService.selectList(recipeEntityEntityWrapper);

                // 如果推荐小于x个，按赞数推荐补充足x个
                if (list2.size() < tuijianNum) {
                    int needToFetch = tuijianNum - list2.size();
                    EntityWrapper<RecipeEntity> additionalWrapper = new EntityWrapper<>();
                    additionalWrapper.eq("recipe_delete", 1);
                    if (!list2.isEmpty()) {
                        additionalWrapper.notIn("id", list2.stream().map(RecipeEntity::getId).collect(Collectors.toList()));
                    }
                    additionalWrapper.orderBy("zan_number", false);
                    additionalWrapper.last("LIMIT " + needToFetch);
                    List<RecipeEntity> additionalList = recipeService.selectList(additionalWrapper);
                    list2.addAll(additionalList);
                }
                
                List<RecipeEntity> topList = list2.stream().limit(tuijianNum).collect(Collectors.toList());
                PageUtils page = new PageUtils(topList, topList.size(), pageSize, currPage);
                return R.ok().put("data", page);
                
            } catch (Exception e) {
                logger.error("推荐算法出错，使用默认排序", e);
                // 出错时返回默认排序
                EntityWrapper<RecipeEntity> entityWrapper = new EntityWrapper<>();
                entityWrapper.eq("recipe_delete", 1);
                entityWrapper.orderBy("zan_number", false);
                List<RecipeEntity> allList = recipeService.selectList(entityWrapper);
                List<RecipeEntity> topList = allList.stream().limit(tuijianNum).collect(Collectors.toList());
                PageUtils page = new PageUtils(topList, topList.size(), pageSize, currPage);
                return R.ok().put("data", page);
            }

        }else{
            CommonUtil.checkMap(params);
            params.put("recipeDeleteStart", 1);
            params.put("recipeDeleteEnd", 1);
            params.put("sort","zan_number");
            params.put("order","desc");
            PageUtils page = recipeService.queryPage(params);

            //字典表数据转换
            List<RecipeView> list =(List<RecipeView>)page.getList();
            for(RecipeView c:list)
                dictionaryService.dictionaryConvert(c, request); //修改对应字典表字段

            return R.ok().put("data", page);
        }
    }




    @Autowired
    private RecipeCollectionService storeupService;




    public List<Integer> recommendItems(long userId) {
        try {
            // 只查询类型为1（收藏）的记录
            EntityWrapper<RecipeCollectionEntity> wrapper = new EntityWrapper<>();
            wrapper.eq("recipe_collection_types", 1);
            List<RecipeCollectionEntity> storeUpList = storeupService.selectList(wrapper);

            // 如果没有任何收藏记录，返回空列表
            if (storeUpList == null || storeUpList.isEmpty()) {
                logger.info("没有收藏记录，无法进行推荐");
                return new ArrayList<>();
            }

            // 获取所有用户的收藏记录
            Map<Integer, Set<Integer>> userItemMap = new HashMap<>();
            for (RecipeCollectionEntity storeUp : storeUpList) {
                if (storeUp.getUsersId() != null && storeUp.getRecipeId() != null) {
                    userItemMap.computeIfAbsent(storeUp.getUsersId(), k -> new HashSet<>()).add(storeUp.getRecipeId());
                }
            }

            // 计算目标用户与其他用户的相似度
            Map<Integer, Double> adminimilarityMap = new HashMap<>();
            Set<Integer> targetUserItems = userItemMap.getOrDefault((int)userId, new HashSet<>());

            // 如果目标用户没有收藏记录，返回空列表
            if (targetUserItems.isEmpty()) {
                logger.info("用户 " + userId + " 没有收藏记录");
                return new ArrayList<>();
            }

            for (Map.Entry<Integer, Set<Integer>> entry : userItemMap.entrySet()) {
                if (entry.getKey().equals((int)userId)) continue; // 跳过自己

                Set<Integer> otherUserItems = entry.getValue();
                double similarity = cosineSimilarity(targetUserItems, otherUserItems);
                if (similarity > 0) {
                    adminimilarityMap.put(entry.getKey(), similarity);
                }
            }

            // 如果没有相似用户，返回空列表
            if (adminimilarityMap.isEmpty()) {
                logger.info("没有找到相似用户");
                return new ArrayList<>();
            }

            // 根据相似度排序，取前N个相似用户
            List<Map.Entry<Integer, Double>> sortedSimilarityList = new ArrayList<>(adminimilarityMap.entrySet());
            sortedSimilarityList.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

            // 获取相似用户的收藏物品
            Set<Integer> recommendedItems = new HashSet<>();
            for (Map.Entry<Integer, Double> entry : sortedSimilarityList) {
                Set<Integer> items = userItemMap.get(entry.getKey());
                if (items != null) {
                    for (Integer item : items) {
                        if (!targetUserItems.contains(item)) {
                            recommendedItems.add(item);
                        }
                    }
                }
            }

            return new ArrayList<>(recommendedItems);
        } catch (Exception e) {
            logger.error("推荐算法执行出错", e);
            return new ArrayList<>();
        }
    }

    private static double cosineSimilarity(Set<Integer> set1, Set<Integer> set2) {
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);

        double dotProduct = intersection.size();
        double norm1 = Math.sqrt(set1.size());
        double norm2 = Math.sqrt(set2.size());

        if (norm1 == 0 || norm2 == 0) {
            return 0;
        }

        return dotProduct / (norm1 * norm2);
    }






    /**
    * 前端详情
    */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Integer id, HttpServletRequest request){
        logger.debug("detail方法:,,Controller:{},,id:{}",this.getClass().getName(),id);
        RecipeEntity recipe = recipeService.selectById(id);
            if(recipe !=null){


                //entity转view
                RecipeView view = new RecipeView();
                BeanUtils.copyProperties( recipe , view );//把实体数据重构到view中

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
    public R add(@RequestBody RecipeEntity recipe, HttpServletRequest request){
        logger.debug("add方法:,,Controller:{},,recipe:{}",this.getClass().getName(),recipe.toString());
        Wrapper<RecipeEntity> queryWrapper = new EntityWrapper<RecipeEntity>()
            .eq("recipe_name", recipe.getRecipeName())
            .eq("recipe_types", recipe.getRecipeTypes())
            .eq("recipe_num", recipe.getRecipeNum())
            .eq("zan_number", recipe.getZanNumber())
            .eq("cai_number", recipe.getCaiNumber())
            .eq("recipe_delete", recipe.getRecipeDelete())
//            .notIn("recipe_types", new Integer[]{102})
            ;
        logger.info("sql语句:"+queryWrapper.getSqlSegment());
        RecipeEntity recipeEntity = recipeService.selectOne(queryWrapper);
        if(recipeEntity==null){
                recipe.setZanNumber(1);
                recipe.setCaiNumber(1);
            recipe.setRecipeDelete(1);
            recipe.setInsertTime(new Date());
            recipe.setCreateTime(new Date());
        recipeService.insert(recipe);

            return R.ok();
        }else {
            return R.error(511,"表中有相同数据");
        }
    }

}

