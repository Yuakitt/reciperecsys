package com.controller;

import java.text.SimpleDateFormat;
import java.util.*;
import javax.servlet.http.HttpServletRequest;

import com.entity.DailyplanEntity;
import com.entity.UsersEntity;
import com.service.DailyplanService;
import com.service.UsersService;
import com.utils.*;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.annotation.IgnoreAuth;

import com.entity.ChatEntity;
import com.entity.view.ChatView;

import com.service.ChatService;
import com.service.TokenService;


@RestController
@RequestMapping("/chat")
public class ChatController {
    @Autowired
    private ChatService chatService;
    
    @Autowired
    private DailyplanService dailyplanService;


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChatEntity chat,
		HttpServletRequest request){
    	if(!request.getSession().getAttribute("role").toString().equals("管理员")) {
    		chat.setUserid((Long)request.getSession().getAttribute("userId"));
    	}
        EntityWrapper<ChatEntity> ew = new EntityWrapper<ChatEntity>();
		PageUtils page = chatService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chat), params), params));

        return R.ok().put("data", page);
    }

	@RequestMapping("/page2")
	public R page2(@RequestParam Map<String, Object> params,ChatEntity chat,
				  HttpServletRequest request){

		EntityWrapper<ChatEntity> ew = new EntityWrapper<ChatEntity>();
		// 根据userid过滤，只查询当前用户的聊天记录
		Object useridParam = params.get("userid");
		if(useridParam != null && StringUtils.isNotBlank(useridParam.toString())) {
			ew.eq("userid", Long.valueOf(useridParam.toString()));
		}
		ew.orderDesc(Arrays.asList("addtime"));
		PageUtils page = chatService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chat), params), params));
		// 获取当前页的数据列表
		List<ChatEntity> records = (List<ChatEntity>) page.getList();
		// 对数据列表按时间正序排序
		if(records != null && records.size() > 0) {
			Collections.sort(records, Comparator.comparing(ChatEntity::getAddtime, Comparator.nullsLast(Comparator.naturalOrder())));
		}

		// 更新 PageUtils 中的数据列表
		page.setList(records);
		return R.ok().put("data", page);
	}
    
    /**
     * 前端列表
     */
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChatEntity chat, 
		HttpServletRequest request){

        EntityWrapper<ChatEntity> ew = new EntityWrapper<ChatEntity>();
		PageUtils page = chatService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chat), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChatEntity chat){
       	EntityWrapper<ChatEntity> ew = new EntityWrapper<ChatEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chat, "chat")); 
        return R.ok().put("data", chatService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChatEntity chat){
        EntityWrapper< ChatEntity> ew = new EntityWrapper< ChatEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chat, "chat")); 
		ChatView chatView =  chatService.selectView(ew);
		return R.ok("查询在线客服成功").put("data", chatView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChatEntity chat = chatService.selectById(id);
        return R.ok().put("data", chat);
    }

    /**
     * 前端详情
     */
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChatEntity chat = chatService.selectById(id);
        return R.ok().put("data", chat);
    }
    
@Autowired
private UsersService younghuService;


    /**
     * 后端保存
     */

    @RequestMapping("/save")
    public R save(@RequestBody ChatEntity chat, HttpServletRequest request){
		System.out.println( request.getSession().getAttribute("userId"));
		Date now = new Date();
    	chat.setId(now.getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(chat);
		ChatEntity chatEntity = new ChatEntity();
    	if(StringUtils.isNotBlank(chat.getAsk())) {
    		chat.setIsreply(0);
    		chat.setAddtime(now);
			UsersEntity users = younghuService.selectById(chat.getUserid());
			if(users != null) {
				chat.setName(users.getUsersName());
				chat.setZhaopian(users.getUsersPhoto());
			}

			// AI回复
			Date aiTime = new Date(now.getTime() + 1000);
			chatEntity.setId(aiTime.getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
			chatEntity.setUserid(chat.getUserid());
			chatEntity.setIsreply(1);
			chatEntity.setAddtime(aiTime);
			chatEntity.setAsk(AIUitl.getResponse(chat.getAsk()));
    	}

        chatService.insert(chat);
		chatService.insert(chatEntity);




        return R.ok();
    }

	/**
	 * 分析菜品营养（支持重新分析和保存）
	 */
	@RequestMapping("/analyzeDish")
	public R analyzeDish(@RequestBody Map<String, Object> params, HttpServletRequest request){
		String dishNames = (String) params.get("dishNames");
		Object useridObj = params.get("userid");
		Boolean saveRecord = params.get("saveRecord") != null && (Boolean) params.get("saveRecord");
		
		Long userid = null;
		if(useridObj != null && StringUtils.isNotBlank(useridObj.toString())) {
			userid = Long.valueOf(useridObj.toString());
		}

		if(StringUtils.isBlank(dishNames)) {
			return R.error("菜品名称不能为空");
		}

		// 调用AI进行营养分析
		String aiPrompt = "用户的菜品有：" + dishNames + 
			"。请分析这些菜品的营养成分（卡路里、蛋白质、脂肪、碳水等），" +
			"评价是否健康均衡，并推荐下一餐应该吃什么来平衡营养。简洁回答，不超过150字。";
		String aiAnalysis = AIUitl.getResponse(aiPrompt);

		// 只有saveRecord为true时才保存
		if(saveRecord && userid != null) {
			try {
				SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
				String timeStr = sdf.format(new Date());
				Date now = new Date();

				// 获取用户信息
				UsersEntity users = younghuService.selectById(userid);
				String userName = users != null ? users.getUsersName() : "";
				String userPhoto = users != null ? users.getUsersPhoto() : "";

				// 保存用户消息
				ChatEntity userChat = new ChatEntity();
				userChat.setId(now.getTime() + new Double(Math.floor(Math.random()*1000)).longValue());
				userChat.setUserid(userid);
				userChat.setAsk("[饮食记录] " + dishNames);
				userChat.setIsreply(0);
				userChat.setAddtime(now);
				userChat.setName(userName);
				userChat.setZhaopian(userPhoto);
				chatService.insert(userChat);

				// 保存AI回复
				Date aiTime = new Date(now.getTime() + 1000);
				ChatEntity aiChat = new ChatEntity();
				aiChat.setId(aiTime.getTime() + new Double(Math.floor(Math.random()*1000)).longValue());
				aiChat.setUserid(userid);
				aiChat.setAsk(aiAnalysis);
				aiChat.setIsreply(1);
				aiChat.setAddtime(aiTime);
				chatService.insert(aiChat);

				// 保存到饮食档案
				DailyplanEntity dailyplan = new DailyplanEntity();
				dailyplan.setUsersId(userid.intValue());
				dailyplan.setDailyplanName(timeStr + " 饮食记录");
				dailyplan.setYinshiText("菜品：" + dishNames + "\n\nAI分析：" + aiAnalysis);
				dailyplan.setDailyplanTime(now);
				dailyplan.setDailyplanDelete(1);
				dailyplan.setInsertTime(now);
				dailyplan.setCreateTime(now);
				dailyplanService.insert(dailyplan);
			} catch (Exception e) {
				e.printStackTrace();
				return R.error("保存失败");
			}
		}

		return R.ok().put("aiAnalysis", aiAnalysis);
	}

	@RequestMapping("/save2")
	public R save2(@RequestBody ChatEntity chat, HttpServletRequest request){
		chat.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());

		chatService.insert(chat);
		return R.ok();
	}
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody ChatEntity chat, HttpServletRequest request){
    	chat.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(chat);
    	chat.setUserid((Long)request.getSession().getAttribute("userId"));
    	if(StringUtils.isNotBlank(chat.getAsk())) {
			chatService.updateForSet("isreply=0", new EntityWrapper<ChatEntity>().eq("userid", request.getSession().getAttribute("userId")));
    		chat.setUserid((Long)request.getSession().getAttribute("userId"));
    		chat.setIsreply(1);
    	}
    	if(StringUtils.isNotBlank(chat.getReply())) {
    		chatService.updateForSet("isreply=0", new EntityWrapper<ChatEntity>().eq("userid", chat.getUserid()));
    		chat.setAdminid((Long)request.getSession().getAttribute("userId"));
    	}
        chatService.insert(chat);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody ChatEntity chat, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chat);
        chatService.updateById(chat);//全部更新
        return R.ok();
    }
    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        chatService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
    /**
     * 提醒接口
     */
	@RequestMapping("/remind/{columnName}/{type}")
	public R remindCount(@PathVariable("columnName") String columnName, HttpServletRequest request, 
						 @PathVariable("type") String type,@RequestParam Map<String, Object> map) {
		map.put("column", columnName);
		map.put("type", type);
		
		if(type.equals("2")) {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Calendar c = Calendar.getInstance();
			Date remindStartDate = null;
			Date remindEndDate = null;
			if(map.get("remindstart")!=null) {
				Integer remindStart = Integer.parseInt(map.get("remindstart").toString());
				c.setTime(new Date()); 
				c.add(Calendar.DAY_OF_MONTH,remindStart);
				remindStartDate = c.getTime();
				map.put("remindstart", sdf.format(remindStartDate));
			}
			if(map.get("remindend")!=null) {
				Integer remindEnd = Integer.parseInt(map.get("remindend").toString());
				c.setTime(new Date());
				c.add(Calendar.DAY_OF_MONTH,remindEnd);
				remindEndDate = c.getTime();
				map.put("remindend", sdf.format(remindEndDate));
			}
		}
		
		Wrapper<ChatEntity> wrapper = new EntityWrapper<ChatEntity>();
		if(map.get("remindstart")!=null) {
			wrapper.ge(columnName, map.get("remindstart"));
		}
		if(map.get("remindend")!=null) {
			wrapper.le(columnName, map.get("remindend"));
		}


		int count = chatService.selectCount(wrapper);
		return R.ok().put("count", count);
	}
	


}
