package com.entity;

import com.annotation.ColumnInfo;
import javax.validation.constraints.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;
import java.io.Serializable;
import java.util.*;
import org.apache.tools.ant.util.DateUtils;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.baomidou.mybatisplus.enums.IdType;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.utils.DateUtil;


/**
 * 每日计划
 *
 * @author 
 * @email
 */
@TableName("dailyplan")
public class DailyplanEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


	public DailyplanEntity() {

	}

	public DailyplanEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}


    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    @ColumnInfo(comment="主键",type="int(11)")
    @TableField(value = "id")

    private Integer id;


    /**
     * 用户
     */
    @ColumnInfo(comment="用户",type="int(11)")
    @TableField(value = "users_id")

    private Integer usersId;


    /**
     * 计划标题
     */
    @ColumnInfo(comment="计划标题",type="varchar(200)")
    @TableField(value = "dailyplan_name")

    private String dailyplanName;


    /**
     * 饮食计划
     */
    @ColumnInfo(comment="饮食计划",type="longtext")
    @TableField(value = "yinshi_text")

    private String yinshiText;


    /**
     * 运动计划
     */
    @ColumnInfo(comment="运动计划",type="longtext")
    @TableField(value = "sports_text")

    private String sportsText;


    /**
     * 药品计划
     */
    @ColumnInfo(comment="药品计划",type="longtext")
    @TableField(value = "medicine_text")

    private String medicineText;


    /**
     * 备注
     */
    @ColumnInfo(comment="备注",type="longtext")
    @TableField(value = "dailyplan_content")

    private String dailyplanContent;


    /**
     * 计划时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd")
	@DateTimeFormat
    @ColumnInfo(comment="计划时间",type="timestamp")
    @TableField(value = "dailyplan_time")

    private Date dailyplanTime;


    /**
     * 逻辑删除
     */
    @ColumnInfo(comment="逻辑删除",type="int(11)")
    @TableField(value = "dailyplan_delete")

    private Integer dailyplanDelete;


    /**
     * 添加时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
    @ColumnInfo(comment="添加时间",type="timestamp")
    @TableField(value = "insert_time",fill = FieldFill.INSERT)

    private Date insertTime;


    /**
     * 创建时间   listShow
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
    @ColumnInfo(comment="创建时间",type="timestamp")
    @TableField(value = "create_time",fill = FieldFill.INSERT)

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
	 * 获取：创建时间   listShow
	 */
    public Date getCreateTime() {
        return createTime;
    }
    /**
	 * 设置：创建时间   listShow
	 */

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "Dailyplan{" +
            ", id=" + id +
            ", usersId=" + usersId +
            ", dailyplanName=" + dailyplanName +
            ", yinshiText=" + yinshiText +
            ", sportsText=" + sportsText +
            ", medicineText=" + medicineText +
            ", dailyplanContent=" + dailyplanContent +
            ", dailyplanTime=" + DateUtil.convertString(dailyplanTime,"yyyy-MM-dd") +
            ", dailyplanDelete=" + dailyplanDelete +
            ", insertTime=" + DateUtil.convertString(insertTime,"yyyy-MM-dd") +
            ", createTime=" + DateUtil.convertString(createTime,"yyyy-MM-dd") +
        "}";
    }
}
