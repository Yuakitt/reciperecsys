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
 * 健康贴士
 *
 * @author 
 * @email
 */
@TableName("healthtips")
public class HealthtipsEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


	public HealthtipsEntity() {

	}

	public HealthtipsEntity(T t) {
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
     * 贴士标题
     */
    @ColumnInfo(comment="贴士标题",type="varchar(200)")
    @TableField(value = "healthtips_name")

    private String healthtipsName;


    /**
     * 贴士类型
     */
    @ColumnInfo(comment="贴士类型",type="int(11)")
    @TableField(value = "healthtips_types")

    private Integer healthtipsTypes;


    /**
     * 贴士图片
     */
    @ColumnInfo(comment="贴士图片",type="varchar(200)")
    @TableField(value = "healthtips_photo")

    private String healthtipsPhoto;


    /**
     * 添加时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
    @ColumnInfo(comment="添加时间",type="timestamp")
    @TableField(value = "insert_time",fill = FieldFill.INSERT)

    private Date insertTime;


    /**
     * 贴士详情
     */
    @ColumnInfo(comment="贴士详情",type="longtext")
    @TableField(value = "healthtips_content")

    private String healthtipsContent;


    /**
     * 创建时间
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
	 * 获取：贴士标题
	 */
    public String getHealthtipsName() {
        return healthtipsName;
    }
    /**
	 * 设置：贴士标题
	 */

    public void setHealthtipsName(String healthtipsName) {
        this.healthtipsName = healthtipsName;
    }
    /**
	 * 获取：贴士类型
	 */
    public Integer getHealthtipsTypes() {
        return healthtipsTypes;
    }
    /**
	 * 设置：贴士类型
	 */

    public void setHealthtipsTypes(Integer healthtipsTypes) {
        this.healthtipsTypes = healthtipsTypes;
    }
    /**
	 * 获取：贴士图片
	 */
    public String getHealthtipsPhoto() {
        return healthtipsPhoto;
    }
    /**
	 * 设置：贴士图片
	 */

    public void setHealthtipsPhoto(String healthtipsPhoto) {
        this.healthtipsPhoto = healthtipsPhoto;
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
	 * 获取：贴士详情
	 */
    public String getHealthtipsContent() {
        return healthtipsContent;
    }
    /**
	 * 设置：贴士详情
	 */

    public void setHealthtipsContent(String healthtipsContent) {
        this.healthtipsContent = healthtipsContent;
    }
    /**
	 * 获取：创建时间
	 */
    public Date getCreateTime() {
        return createTime;
    }
    /**
	 * 设置：创建时间
	 */

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "Healthtips{" +
            ", id=" + id +
            ", healthtipsName=" + healthtipsName +
            ", healthtipsTypes=" + healthtipsTypes +
            ", healthtipsPhoto=" + healthtipsPhoto +
            ", insertTime=" + DateUtil.convertString(insertTime,"yyyy-MM-dd") +
            ", healthtipsContent=" + healthtipsContent +
            ", createTime=" + DateUtil.convertString(createTime,"yyyy-MM-dd") +
        "}";
    }
}
