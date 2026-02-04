package com.entity.vo;

import com.entity.RecipeEntity;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;

/**
 * 健康食谱
 * 手机端接口返回实体辅助类
 * （主要作用去除一些不必要的字段）
 */
@TableName("recipe")
public class RecipeVO implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 主键
     */

    @TableField(value = "id")
    private Integer id;


    /**
     * 食谱标题
     */

    @TableField(value = "recipe_name")
    private String recipeName;


    /**
     * 食谱照片
     */

    @TableField(value = "recipe_photo")
    private String recipePhoto;


    /**
     * 食谱类型
     */

    @TableField(value = "recipe_types")
    private Integer recipeTypes;


    /**
     * 所含热量
     */

    @TableField(value = "recipe_num")
    private Integer recipeNum;


    /**
     * 赞
     */

    @TableField(value = "zan_number")
    private Integer zanNumber;


    /**
     * 踩
     */

    @TableField(value = "cai_number")
    private Integer caiNumber;


    /**
     * 制作教程
     */

    @TableField(value = "recipe_content")
    private String recipeContent;


    /**
     * 逻辑删除
     */

    @TableField(value = "recipe_delete")
    private Integer recipeDelete;


    /**
     * 录入时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat

    @TableField(value = "insert_time")
    private Date insertTime;


    /**
     * 创建时间  show1 show2 photoShow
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
	 * 设置：食谱标题
	 */
    public String getRecipeName() {
        return recipeName;
    }


    /**
	 * 获取：食谱标题
	 */

    public void setRecipeName(String recipeName) {
        this.recipeName = recipeName;
    }
    /**
	 * 设置：食谱照片
	 */
    public String getRecipePhoto() {
        return recipePhoto;
    }


    /**
	 * 获取：食谱照片
	 */

    public void setRecipePhoto(String recipePhoto) {
        this.recipePhoto = recipePhoto;
    }
    /**
	 * 设置：食谱类型
	 */
    public Integer getRecipeTypes() {
        return recipeTypes;
    }


    /**
	 * 获取：食谱类型
	 */

    public void setRecipeTypes(Integer recipeTypes) {
        this.recipeTypes = recipeTypes;
    }
    /**
	 * 设置：所含热量
	 */
    public Integer getRecipeNum() {
        return recipeNum;
    }


    /**
	 * 获取：所含热量
	 */

    public void setRecipeNum(Integer recipeNum) {
        this.recipeNum = recipeNum;
    }
    /**
	 * 设置：赞
	 */
    public Integer getZanNumber() {
        return zanNumber;
    }


    /**
	 * 获取：赞
	 */

    public void setZanNumber(Integer zanNumber) {
        this.zanNumber = zanNumber;
    }
    /**
	 * 设置：踩
	 */
    public Integer getCaiNumber() {
        return caiNumber;
    }


    /**
	 * 获取：踩
	 */

    public void setCaiNumber(Integer caiNumber) {
        this.caiNumber = caiNumber;
    }
    /**
	 * 设置：制作教程
	 */
    public String getRecipeContent() {
        return recipeContent;
    }


    /**
	 * 获取：制作教程
	 */

    public void setRecipeContent(String recipeContent) {
        this.recipeContent = recipeContent;
    }
    /**
	 * 设置：逻辑删除
	 */
    public Integer getRecipeDelete() {
        return recipeDelete;
    }


    /**
	 * 获取：逻辑删除
	 */

    public void setRecipeDelete(Integer recipeDelete) {
        this.recipeDelete = recipeDelete;
    }
    /**
	 * 设置：录入时间
	 */
    public Date getInsertTime() {
        return insertTime;
    }


    /**
	 * 获取：录入时间
	 */

    public void setInsertTime(Date insertTime) {
        this.insertTime = insertTime;
    }
    /**
	 * 设置：创建时间  show1 show2 photoShow
	 */
    public Date getCreateTime() {
        return createTime;
    }


    /**
	 * 获取：创建时间  show1 show2 photoShow
	 */

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

}
