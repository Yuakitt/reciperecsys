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
 * 健康食谱
 *
 * @author 
 * @email
 */
@TableName("recipe")
public class RecipeEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


	public RecipeEntity() {

	}

	public RecipeEntity(T t) {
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
     * 食谱标题
     */
    @ColumnInfo(comment="食谱标题",type="varchar(200)")
    @TableField(value = "recipe_name")

    private String recipeName;


    /**
     * 食谱照片
     */
    @ColumnInfo(comment="食谱照片",type="varchar(200)")
    @TableField(value = "recipe_photo")

    private String recipePhoto;


    /**
     * 食谱类型
     */
    @ColumnInfo(comment="食谱类型",type="int(11)")
    @TableField(value = "recipe_types")

    private Integer recipeTypes;


    /**
     * 所含热量
     */
    @ColumnInfo(comment="所含热量",type="int(11)")
    @TableField(value = "recipe_num")

    private Integer recipeNum;


    /**
     * 食谱价格
     */
    @ColumnInfo(comment="食谱价格(元)",type="decimal(10,2)")
    @TableField(value = "recipe_price")

    private java.math.BigDecimal recipePrice;


    /**
     * 赞
     */
    @ColumnInfo(comment="赞",type="int(11)")
    @TableField(value = "zan_number")

    private Integer zanNumber;


    /**
     * 踩
     */
    @ColumnInfo(comment="踩",type="int(11)")
    @TableField(value = "cai_number")

    private Integer caiNumber;


    /**
     * 制作教程
     */
    @ColumnInfo(comment="制作教程",type="longtext")
    @TableField(value = "recipe_content")

    private String recipeContent;


    /**
     * 逻辑删除
     */
    @ColumnInfo(comment="逻辑删除",type="int(11)")
    @TableField(value = "recipe_delete")

    private Integer recipeDelete;


    /**
     * 录入时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
    @ColumnInfo(comment="录入时间",type="timestamp")
    @TableField(value = "insert_time",fill = FieldFill.INSERT)

    private Date insertTime;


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
	 * 获取：食谱标题
	 */
    public String getRecipeName() {
        return recipeName;
    }
    /**
	 * 设置：食谱标题
	 */

    public void setRecipeName(String recipeName) {
        this.recipeName = recipeName;
    }
    /**
	 * 获取：食谱照片
	 */
    public String getRecipePhoto() {
        return recipePhoto;
    }
    /**
	 * 设置：食谱照片
	 */

    public void setRecipePhoto(String recipePhoto) {
        this.recipePhoto = recipePhoto;
    }
    /**
	 * 获取：食谱类型
	 */
    public Integer getRecipeTypes() {
        return recipeTypes;
    }
    /**
	 * 设置：食谱类型
	 */

    public void setRecipeTypes(Integer recipeTypes) {
        this.recipeTypes = recipeTypes;
    }
    /**
	 * 获取：所含热量
	 */
    public Integer getRecipeNum() {
        return recipeNum;
    }
    /**
	 * 设置：所含热量
	 */

    public void setRecipeNum(Integer recipeNum) {
        this.recipeNum = recipeNum;
    }
    /**
	 * 获取：食谱价格
	 */
    public java.math.BigDecimal getRecipePrice() {
        return recipePrice;
    }
    /**
	 * 设置：食谱价格
	 */

    public void setRecipePrice(java.math.BigDecimal recipePrice) {
        this.recipePrice = recipePrice;
    }
    /**
	 * 获取：赞
	 */
    public Integer getZanNumber() {
        return zanNumber;
    }
    /**
	 * 设置：赞
	 */

    public void setZanNumber(Integer zanNumber) {
        this.zanNumber = zanNumber;
    }
    /**
	 * 获取：踩
	 */
    public Integer getCaiNumber() {
        return caiNumber;
    }
    /**
	 * 设置：踩
	 */

    public void setCaiNumber(Integer caiNumber) {
        this.caiNumber = caiNumber;
    }
    /**
	 * 获取：制作教程
	 */
    public String getRecipeContent() {
        return recipeContent;
    }
    /**
	 * 设置：制作教程
	 */

    public void setRecipeContent(String recipeContent) {
        this.recipeContent = recipeContent;
    }
    /**
	 * 获取：逻辑删除
	 */
    public Integer getRecipeDelete() {
        return recipeDelete;
    }
    /**
	 * 设置：逻辑删除
	 */

    public void setRecipeDelete(Integer recipeDelete) {
        this.recipeDelete = recipeDelete;
    }
    /**
	 * 获取：录入时间
	 */
    public Date getInsertTime() {
        return insertTime;
    }
    /**
	 * 设置：录入时间
	 */

    public void setInsertTime(Date insertTime) {
        this.insertTime = insertTime;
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
        return "Recipe{" +
            ", id=" + id +
            ", recipeName=" + recipeName +
            ", recipePhoto=" + recipePhoto +
            ", recipeTypes=" + recipeTypes +
            ", recipeNum=" + recipeNum +
            ", zanNumber=" + zanNumber +
            ", caiNumber=" + caiNumber +
            ", recipeContent=" + recipeContent +
            ", recipeDelete=" + recipeDelete +
            ", insertTime=" + DateUtil.convertString(insertTime,"yyyy-MM-dd") +
            ", createTime=" + DateUtil.convertString(createTime,"yyyy-MM-dd") +
        "}";
    }
}
