package com.entity.vo;

import com.entity.HealthtipsEntity;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;

/**
 * 健康贴士
 * 手机端接口返回实体辅助类
 * （主要作用去除一些不必要的字段）
 */
@TableName("healthtips")
public class HealthtipsVO implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 主键
     */

    @TableField(value = "id")
    private Integer id;


    /**
     * 贴士标题
     */

    @TableField(value = "healthtips_name")
    private String healthtipsName;


    /**
     * 贴士类型
     */

    @TableField(value = "healthtips_types")
    private Integer healthtipsTypes;


    /**
     * 贴士图片
     */

    @TableField(value = "healthtips_photo")
    private String healthtipsPhoto;


    /**
     * 添加时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat

    @TableField(value = "insert_time")
    private Date insertTime;


    /**
     * 贴士详情
     */

    @TableField(value = "healthtips_content")
    private String healthtipsContent;


    /**
     * 创建时间 show1 show2 nameShow
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat

    @TableField(value = "create_time")
    private Date createTime;


    /**
	 * 设置：主键
	 */
    public Integer getId() {
        return id;
    }


    /**
	 * 获取：主键
	 */

    public void setId(Integer id) {
        this.id = id;
    }
    /**
	 * 设置：贴士标题
	 */
    public String getHealthtipsName() {
        return healthtipsName;
    }


    /**
	 * 获取：贴士标题
	 */

    public void setHealthtipsName(String healthtipsName) {
        this.healthtipsName = healthtipsName;
    }
    /**
	 * 设置：贴士类型
	 */
    public Integer getHealthtipsTypes() {
        return healthtipsTypes;
    }


    /**
	 * 获取：贴士类型
	 */

    public void setHealthtipsTypes(Integer healthtipsTypes) {
        this.healthtipsTypes = healthtipsTypes;
    }
    /**
	 * 设置：贴士图片
	 */
    public String getHealthtipsPhoto() {
        return healthtipsPhoto;
    }


    /**
	 * 获取：贴士图片
	 */

    public void setHealthtipsPhoto(String healthtipsPhoto) {
        this.healthtipsPhoto = healthtipsPhoto;
    }
    /**
	 * 设置：添加时间
	 */
    public Date getInsertTime() {
        return insertTime;
    }


    /**
	 * 获取：添加时间
	 */

    public void setInsertTime(Date insertTime) {
        this.insertTime = insertTime;
    }
    /**
	 * 设置：贴士详情
	 */
    public String getHealthtipsContent() {
        return healthtipsContent;
    }


    /**
	 * 获取：贴士详情
	 */

    public void setHealthtipsContent(String healthtipsContent) {
        this.healthtipsContent = healthtipsContent;
    }
    /**
	 * 设置：创建时间 show1 show2 nameShow
	 */
    public Date getCreateTime() {
        return createTime;
    }


    /**
	 * 获取：创建时间 show1 show2 nameShow
	 */

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

}
