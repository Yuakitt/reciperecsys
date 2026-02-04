package com.entity.vo;

import com.entity.RecipeCollectionEntity;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;

/**
 * 健康食谱收藏
 * 手机端接口返回实体辅助类
 * （主要作用去除一些不必要的字段）
 */
@TableName("recipe_collection")
public class RecipeCollectionVO implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 主键
     */

    @TableField(value = "id")
    private Integer id;


    /**
     * 健康食谱
     */

    @TableField(value = "recipe_id")
    private Integer recipeId;


    /**
     * 用户
     */

    @TableField(value = "users_id")
    private Integer usersId;


    /**
     * 类型
     */

    @TableField(value = "recipe_collection_types")
    private Integer recipeCollectionTypes;


    /**
     * 收藏时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat

    @TableField(value = "insert_time")
    private Date insertTime;


    /**
     * 创建时间 show3 photoShow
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
	 * 设置：健康食谱
	 */
    public Integer getRecipeId() {
        return recipeId;
    }


    /**
	 * 获取：健康食谱
	 */

    public void setRecipeId(Integer recipeId) {
        this.recipeId = recipeId;
    }
    /**
	 * 设置：用户
	 */
    public Integer getUsersId() {
        return usersId;
    }


    /**
	 * 获取：用户
	 */

    public void setUsersId(Integer usersId) {
        this.usersId = usersId;
    }
    /**
	 * 设置：类型
	 */
    public Integer getRecipeCollectionTypes() {
        return recipeCollectionTypes;
    }


    /**
	 * 获取：类型
	 */

    public void setRecipeCollectionTypes(Integer recipeCollectionTypes) {
        this.recipeCollectionTypes = recipeCollectionTypes;
    }
    /**
	 * 设置：收藏时间
	 */
    public Date getInsertTime() {
        return insertTime;
    }


    /**
	 * 获取：收藏时间
	 */

    public void setInsertTime(Date insertTime) {
        this.insertTime = insertTime;
    }
    /**
	 * 设置：创建时间 show3 photoShow
	 */
    public Date getCreateTime() {
        return createTime;
    }


    /**
	 * 获取：创建时间 show3 photoShow
	 */

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

}
