package com.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 自选菜食谱
 */
@TableName("custom_dish_recipe")
public class CustomDishRecipeEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    public CustomDishRecipeEntity() {
    }

    public CustomDishRecipeEntity(T t) {
        try {
            org.apache.commons.beanutils.BeanUtils.copyProperties(this, t);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 主键
     */
    @TableId
    private Integer id;

    /**
     * 菜名
     */
    private String dishName;

    /**
     * 菜品照片
     */
    private String dishPhoto;

    /**
     * 克重(g)
     */
    private BigDecimal dishWeight;

    /**
     * 单价(元)
     */
    private BigDecimal dishPrice;

    /**
     * 热量(卡路里)
     */
    private Integer dishCalories;

    /**
     * 收藏量
     */
    private Integer collectionNumber;

    /**
     * 点击量
     */
    private Integer clickNumber;

    /**
     * 菜品详情
     */
    private String dishContent;

    /**
     * 逻辑删除
     */
    private Integer dishDelete;

    /**
     * 录入时间
     */
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date insertTime;

    /**
     * 创建时间
     */
    @JsonFormat(locale = "zh", timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat
    private Date createTime;

    // Getters and Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDishName() {
        return dishName;
    }

    public void setDishName(String dishName) {
        this.dishName = dishName;
    }

    public String getDishPhoto() {
        return dishPhoto;
    }

    public void setDishPhoto(String dishPhoto) {
        this.dishPhoto = dishPhoto;
    }

    public BigDecimal getDishWeight() {
        return dishWeight;
    }

    public void setDishWeight(BigDecimal dishWeight) {
        this.dishWeight = dishWeight;
    }

    public BigDecimal getDishPrice() {
        return dishPrice;
    }

    public void setDishPrice(BigDecimal dishPrice) {
        this.dishPrice = dishPrice;
    }

    public Integer getDishCalories() {
        return dishCalories;
    }

    public void setDishCalories(Integer dishCalories) {
        this.dishCalories = dishCalories;
    }

    public Integer getCollectionNumber() {
        return collectionNumber;
    }

    public void setCollectionNumber(Integer collectionNumber) {
        this.collectionNumber = collectionNumber;
    }

    public Integer getClickNumber() {
        return clickNumber;
    }

    public void setClickNumber(Integer clickNumber) {
        this.clickNumber = clickNumber;
    }

    public String getDishContent() {
        return dishContent;
    }

    public void setDishContent(String dishContent) {
        this.dishContent = dishContent;
    }

    public Integer getDishDelete() {
        return dishDelete;
    }

    public void setDishDelete(Integer dishDelete) {
        this.dishDelete = dishDelete;
    }

    public Date getInsertTime() {
        return insertTime;
    }

    public void setInsertTime(Date insertTime) {
        this.insertTime = insertTime;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    @Override
    public String toString() {
        return "CustomDishRecipeEntity{" +
                "id=" + id +
                ", dishName='" + dishName + '\'' +
                ", dishPhoto='" + dishPhoto + '\'' +
                ", dishWeight=" + dishWeight +
                ", dishPrice=" + dishPrice +
                ", dishCalories=" + dishCalories +
                ", collectionNumber=" + collectionNumber +
                ", clickNumber=" + clickNumber +
                ", dishContent='" + dishContent + '\'' +
                ", dishDelete=" + dishDelete +
                ", insertTime=" + insertTime +
                ", createTime=" + createTime +
                '}';
    }
}
