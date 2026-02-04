package com.entity.model;

import com.entity.DailyplanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;


/**
 * 每日计划
 * 接收传参的实体类
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 */
public class DailyplanModel implements Serializable {
    private static final long serialVersionUID = 1L;




    /**
     * 主键
     */
    private Integer id;


    /**
     * 用户
     */
    private Integer usersId;


    /**
     * 计划标题
     */
    private String dailyplanName;


    /**
     * 饮食计划
     */
    private String yinshiText;


    /**
     * 运动计划
     */
    private String sportsText;


    /**
     * 药品计划
     */
    private String medicineText;


    /**
     * 备注
     */
    private String dailyplanContent;


    /**
     * 计划时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
    private Date dailyplanTime;


    /**
     * 逻辑删除
     */
    private Integer dailyplanDelete;


    /**
     * 添加时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
    private Date insertTime;


    /**
     * 创建时间  show3 listShow
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
    private Date createTime;


    /**
	 * 获取：主键
	 */
    public Integer getId() {
        return id;
    }


    /**
	 * 设置：主键
	 */
    public void setId(Integer id) {
        this.id = id;
    }
    /**
	 * 获取：用户
	 */
    public Integer getUsersId() {
        return usersId;
    }


    /**
	 * 设置：用户
	 */
    public void setUsersId(Integer usersId) {
        this.usersId = usersId;
    }
    /**
	 * 获取：计划标题
	 */
    public String getDailyplanName() {
        return dailyplanName;
    }


    /**
	 * 设置：计划标题
	 */
    public void setDailyplanName(String dailyplanName) {
        this.dailyplanName = dailyplanName;
    }
    /**
	 * 获取：饮食计划
	 */
    public String getYinshiText() {
        return yinshiText;
    }


    /**
	 * 设置：饮食计划
	 */
    public void setYinshiText(String yinshiText) {
        this.yinshiText = yinshiText;
    }
    /**
	 * 获取：运动计划
	 */
    public String getSportsText() {
        return sportsText;
    }


    /**
	 * 设置：运动计划
	 */
    public void setSportsText(String sportsText) {
        this.sportsText = sportsText;
    }
    /**
	 * 获取：药品计划
	 */
    public String getMedicineText() {
        return medicineText;
    }


    /**
	 * 设置：药品计划
	 */
    public void setMedicineText(String medicineText) {
        this.medicineText = medicineText;
    }
    /**
	 * 获取：备注
	 */
    public String getDailyplanContent() {
        return dailyplanContent;
    }


    /**
	 * 设置：备注
	 */
    public void setDailyplanContent(String dailyplanContent) {
        this.dailyplanContent = dailyplanContent;
    }
    /**
	 * 获取：计划时间
	 */
    public Date getDailyplanTime() {
        return dailyplanTime;
    }


    /**
	 * 设置：计划时间
	 */
    public void setDailyplanTime(Date dailyplanTime) {
        this.dailyplanTime = dailyplanTime;
    }
    /**
	 * 获取：逻辑删除
	 */
    public Integer getDailyplanDelete() {
        return dailyplanDelete;
    }


    /**
	 * 设置：逻辑删除
	 */
    public void setDailyplanDelete(Integer dailyplanDelete) {
        this.dailyplanDelete = dailyplanDelete;
    }
    /**
	 * 获取：添加时间
	 */
    public Date getInsertTime() {
        return insertTime;
    }


    /**
	 * 设置：添加时间
	 */
    public void setInsertTime(Date insertTime) {
        this.insertTime = insertTime;
    }
    /**
	 * 获取：创建时间  show3 listShow
	 */
    public Date getCreateTime() {
        return createTime;
    }


    /**
	 * 设置：创建时间  show3 listShow
	 */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    }
