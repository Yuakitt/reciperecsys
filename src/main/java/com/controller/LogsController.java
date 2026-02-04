
package com.controller;

import com.annotation.IgnoreAuth;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.entity.LogsEntity;
import com.service.LogsService;
import com.service.TokenService;
import com.utils.MPUtil;
import com.utils.PageUtils;
import com.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/**
 * 登录相关
 */
@RequestMapping("logs")
@RestController
public class LogsController {
	
	@Autowired
	private LogsService logsService;
	
	@Autowired
	private TokenService tokenService;




	/**
     * 列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LogsEntity user){
        EntityWrapper<LogsEntity> ew = new EntityWrapper<LogsEntity>();
    	PageUtils page = logsService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.allLike(ew, user), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/list")
    public R list( LogsEntity logs){
       	EntityWrapper<LogsEntity> ew = new EntityWrapper<LogsEntity>();
      	ew.allEq(MPUtil.allEQMapPre( logs, "logs"));
        return R.ok().put("data", logsService.selectListView(ew));
    }

    /**
     * 信息
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") String id){
        LogsEntity user = logsService.selectById(id);
        return R.ok().put("data", user);
    }

    /**
     * 保存
     */
    @PostMapping("/save")
    public R save(@RequestBody LogsEntity user){
        logsService.insert(user);
        return R.ok();
    }

    /**
     * 修改
     */
    @RequestMapping("/update")
    public R update(@RequestBody LogsEntity logs){
        logsService.updateById(logs);//全部更新
        return R.ok();
    }

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
		List<LogsEntity> user = logsService.selectList(null);
		if(user.size() > 1){
			logsService.deleteBatchIds(Arrays.asList(ids));
		}else{
			return R.error("最少保留一个");
		}
        return R.ok();
    }
}
