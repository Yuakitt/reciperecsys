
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
 * 用户
 * 后端接口
 * @author
 * @email
*/
@RestController
@Controller
@RequestMapping("/users")
public class UsersController {
    private static final Logger logger = LoggerFactory.getLogger(UsersController.class);

    private static final String TABLE_NAME = "users";

    @Autowired
    private UsersService usersService;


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
        params.put("usersDeleteStart",1);params.put("usersDeleteEnd",1);
        CommonUtil.checkMap(params);
        PageUtils page = usersService.queryPage(params);

        //字典表数据转换
        List<UsersView> list =(List<UsersView>)page.getList();
        for(UsersView c:list){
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
        UsersEntity users = usersService.selectById(id);
        if(users !=null){
            //entity转view
            UsersView view = new UsersView();
            BeanUtils.copyProperties( users , view );//把实体数据重构到view中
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
    public R save(@RequestBody UsersEntity users, HttpServletRequest request){
        logger.debug("save方法:,,Controller:{},,users:{}",this.getClass().getName(),users.toString());

        String role = String.valueOf(request.getSession().getAttribute("role"));
        if(false)
            return R.error(511,"永远不会进入");

        Wrapper<UsersEntity> queryWrapper = new EntityWrapper<UsersEntity>()
            .eq("username", users.getUsername())
            .or()
            .eq("users_phone", users.getUsersPhone())
            .or()
            .eq("users_id_number", users.getUsersIdNumber())
            .andNew()
            .eq("users_delete", 1)
            ;

        logger.info("sql语句:"+queryWrapper.getSqlSegment());
        UsersEntity usersEntity = usersService.selectOne(queryWrapper);
        if(usersEntity==null){
            users.setUsersDelete(1);
            users.setCreateTime(new Date());
            users.setPassword("123456");
            usersService.insert(users);
            return R.ok();
        }else {
            return R.error(511,"账户或者联系方式或者身份证号已经被使用");
        }
    }

    /**
    * 后端修改
    */
    @RequestMapping("/update")
    public R update(@RequestBody UsersEntity users, HttpServletRequest request) throws NoSuchFieldException, ClassNotFoundException, IllegalAccessException, InstantiationException {
        logger.debug("update方法:,,Controller:{},,users:{}",this.getClass().getName(),users.toString());
        UsersEntity oldUsersEntity = usersService.selectById(users.getId());//查询原先数据

        String role = String.valueOf(request.getSession().getAttribute("role"));
//        if(false)
//            return R.error(511,"永远不会进入");
        if("".equals(users.getUsersPhoto()) || "null".equals(users.getUsersPhoto())){
                users.setUsersPhoto(null);
        }

            usersService.updateById(users);//根据id更新
            return R.ok();
    }



    /**
    * 删除
    */
    @RequestMapping("/delete")
    public R delete(@RequestBody Integer[] ids, HttpServletRequest request){
        logger.debug("delete:,,Controller:{},,ids:{}",this.getClass().getName(),ids.toString());
        List<UsersEntity> oldUsersList =usersService.selectBatchIds(Arrays.asList(ids));//要删除的数据
        ArrayList<UsersEntity> list = new ArrayList<>();
        for(Integer id:ids){
            UsersEntity usersEntity = new UsersEntity();
            usersEntity.setId(id);
            usersEntity.setUsersDelete(2);
            list.add(usersEntity);
        }
        if(list != null && list.size() >0){
            usersService.updateBatchById(list);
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
            List<UsersEntity> usersList = new ArrayList<>();//上传的东西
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
                            UsersEntity usersEntity = new UsersEntity();
//                            usersEntity.setUsername(data.get(0));                    //账户 要改的
//                            //usersEntity.setPassword("123456");//密码
//                            usersEntity.setUsersName(data.get(0));                    //用户姓名 要改的
//                            usersEntity.setSexTypes(Integer.valueOf(data.get(0)));   //性别 要改的
//                            usersEntity.setUsersPhoto("");//详情和图片
//                            usersEntity.setUsersIdNumber(data.get(0));                    //身份证号 要改的
//                            usersEntity.setUsersPhone(data.get(0));                    //联系方式 要改的
//                            usersEntity.setUsersEmail(data.get(0));                    //电子邮箱 要改的
//                            usersEntity.setUsersDelete(1);//逻辑删除字段
//                            usersEntity.setCreateTime(date);//时间
                            usersList.add(usersEntity);


                            //把要查询是否重复的字段放入map中
                                //账户
                                if(seachFields.containsKey("username")){
                                    List<String> username = seachFields.get("username");
                                    username.add(data.get(0));//要改的
                                }else{
                                    List<String> username = new ArrayList<>();
                                    username.add(data.get(0));//要改的
                                    seachFields.put("username",username);
                                }
                                //身份证号
                                if(seachFields.containsKey("usersIdNumber")){
                                    List<String> usersIdNumber = seachFields.get("usersIdNumber");
                                    usersIdNumber.add(data.get(0));//要改的
                                }else{
                                    List<String> usersIdNumber = new ArrayList<>();
                                    usersIdNumber.add(data.get(0));//要改的
                                    seachFields.put("usersIdNumber",usersIdNumber);
                                }
                                //联系方式
                                if(seachFields.containsKey("usersPhone")){
                                    List<String> usersPhone = seachFields.get("usersPhone");
                                    usersPhone.add(data.get(0));//要改的
                                }else{
                                    List<String> usersPhone = new ArrayList<>();
                                    usersPhone.add(data.get(0));//要改的
                                    seachFields.put("usersPhone",usersPhone);
                                }
                        }

                        //查询是否重复
                         //账户
                        List<UsersEntity> usersEntities_username = usersService.selectList(new EntityWrapper<UsersEntity>().in("username", seachFields.get("username")).eq("users_delete", 1));
                        if(usersEntities_username.size() >0 ){
                            ArrayList<String> repeatFields = new ArrayList<>();
                            for(UsersEntity s:usersEntities_username){
                                repeatFields.add(s.getUsername());
                            }
                            return R.error(511,"数据库的该表中的 [账户] 字段已经存在 存在数据为:"+repeatFields.toString());
                        }
                         //身份证号
                        List<UsersEntity> usersEntities_usersIdNumber = usersService.selectList(new EntityWrapper<UsersEntity>().in("users_id_number", seachFields.get("usersIdNumber")).eq("users_delete", 1));
                        if(usersEntities_usersIdNumber.size() >0 ){
                            ArrayList<String> repeatFields = new ArrayList<>();
                            for(UsersEntity s:usersEntities_usersIdNumber){
                                repeatFields.add(s.getUsersIdNumber());
                            }
                            return R.error(511,"数据库的该表中的 [身份证号] 字段已经存在 存在数据为:"+repeatFields.toString());
                        }
                         //联系方式
                        List<UsersEntity> usersEntities_usersPhone = usersService.selectList(new EntityWrapper<UsersEntity>().in("users_phone", seachFields.get("usersPhone")).eq("users_delete", 1));
                        if(usersEntities_usersPhone.size() >0 ){
                            ArrayList<String> repeatFields = new ArrayList<>();
                            for(UsersEntity s:usersEntities_usersPhone){
                                repeatFields.add(s.getUsersPhone());
                            }
                            return R.error(511,"数据库的该表中的 [联系方式] 字段已经存在 存在数据为:"+repeatFields.toString());
                        }
                        usersService.insertBatch(usersList);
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
    * 登录
    */
    @IgnoreAuth
    @RequestMapping(value = "/login")
    public R login(String username, String password, String captcha, HttpServletRequest request) {
        UsersEntity users = usersService.selectOne(new EntityWrapper<UsersEntity>().eq("username", username));
        if(users==null || !users.getPassword().equals(password))
            return R.error("账号或密码不正确");
        else if(users.getUsersDelete() != 1)
            return R.error("账户已被删除");
        String token = tokenService.generateToken(users.getId(),username, "users", "用户");
        R r = R.ok();
        r.put("token", token);
        r.put("role","用户");
        r.put("username",users.getUsersName());
        r.put("tableName","users");
        r.put("userId",users.getId());
        return r;
    }

    /**
    * 注册
    */
    @IgnoreAuth
    @PostMapping(value = "/register")
    public R register(@RequestBody UsersEntity users, HttpServletRequest request) {
//    	ValidatorUtils.validateEntity(user);
        Wrapper<UsersEntity> queryWrapper = new EntityWrapper<UsersEntity>()
            .eq("username", users.getUsername())
            .or()
            .eq("users_id_number", users.getUsersIdNumber())
            .or()
            .eq("users_phone", users.getUsersPhone())
            .andNew()
            .eq("users_delete", 1)
            ;
        UsersEntity usersEntity = usersService.selectOne(queryWrapper);
        if(usersEntity != null)
            return R.error("账户或者联系方式或者身份证号已经被使用");
        users.setUsersDelete(1);
        users.setCreateTime(new Date());
        usersService.insert(users);

        return R.ok();
    }

    /**
     * 重置密码
     */
    @GetMapping(value = "/resetPassword")
    public R resetPassword(Integer  id, HttpServletRequest request) {
        UsersEntity users = usersService.selectById(id);
        users.setPassword("123456");
        usersService.updateById(users);
        return R.ok();
    }

	/**
	 * 修改密码
	 */
	@GetMapping(value = "/updatePassword")
	public R updatePassword(String  oldPassword, String  newPassword, HttpServletRequest request) {
        UsersEntity users = usersService.selectById((Integer)request.getSession().getAttribute("userId"));
		if(newPassword == null){
			return R.error("新密码不能为空") ;
		}
		if(!oldPassword.equals(users.getPassword())){
			return R.error("原密码输入错误");
		}
		if(newPassword.equals(users.getPassword())){
			return R.error("新密码不能和原密码一致") ;
		}
        users.setPassword(newPassword);
		usersService.updateById(users);
		return R.ok();
	}



    /**
     * 忘记密码
     */
    @IgnoreAuth
    @RequestMapping(value = "/resetPass")
    public R resetPass(String username, HttpServletRequest request) {
        UsersEntity users = usersService.selectOne(new EntityWrapper<UsersEntity>().eq("username", username));
        if(users!=null){
            users.setPassword("123456");
            usersService.updateById(users);
            return R.ok();
        }else{
           return R.error("账号不存在");
        }
    }


    /**
    * 获取用户的session用户信息
    */
    @RequestMapping("/session")
    public R getCurrUsers(HttpServletRequest request){
        Integer id = (Integer)request.getSession().getAttribute("userId");
        UsersEntity users = usersService.selectById(id);
        if(users !=null){
            //entity转view
            UsersView view = new UsersView();
            BeanUtils.copyProperties( users , view );//把实体数据重构到view中

            //修改对应字典表字段
            dictionaryService.dictionaryConvert(view, request);
            return R.ok().put("data", view);
        }else {
            return R.error(511,"查不到数据");
        }
    }


    /**
    * 退出
    */
    @GetMapping(value = "logout")
    public R logout(HttpServletRequest request) {
        request.getSession().invalidate();
        return R.ok("退出成功");
    }



    /**
    * 前端列表
    */
    @IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params, HttpServletRequest request){
        logger.debug("list方法:,,Controller:{},,params:{}",this.getClass().getName(),JSONObject.toJSONString(params));

        CommonUtil.checkMap(params);
        PageUtils page = usersService.queryPage(params);

        //字典表数据转换
        List<UsersView> list =(List<UsersView>)page.getList();
        for(UsersView c:list)
            dictionaryService.dictionaryConvert(c, request); //修改对应字典表字段

        return R.ok().put("data", page);
    }

    /**
    * 前端详情
    */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id, HttpServletRequest request){
        logger.debug("detail方法:,,Controller:{},,id:{}",this.getClass().getName(),id);
        UsersEntity users = usersService.selectById(id);
            if(users !=null){


                //entity转view
                UsersView view = new UsersView();
                BeanUtils.copyProperties( users , view );//把实体数据重构到view中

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
    public R add(@RequestBody UsersEntity users, HttpServletRequest request){
        logger.debug("add方法:,,Controller:{},,users:{}",this.getClass().getName(),users.toString());
        Wrapper<UsersEntity> queryWrapper = new EntityWrapper<UsersEntity>()
            .eq("username", users.getUsername())
            .or()
            .eq("users_id_number", users.getUsersIdNumber())
            .or()
            .eq("users_phone", users.getUsersPhone())
            .andNew()
            .eq("users_delete", 1)
//            .notIn("users_types", new Integer[]{102})
            ;
        logger.info("sql语句:"+queryWrapper.getSqlSegment());
        UsersEntity usersEntity = usersService.selectOne(queryWrapper);
        if(usersEntity==null){
            users.setUsersDelete(1);
            users.setCreateTime(new Date());
            users.setPassword("123456");
        usersService.insert(users);

            return R.ok();
        }else {
            return R.error(511,"账户或者联系方式或者身份证号已经被使用");
        }
    }

}

