package com.entity.vo;

import com.entity.UsershealthdataEntity;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;

/**
 * 体检记录
 * 手机端接口返回实体辅助类
 * （主要作用去除一些不必要的字段）
 */
@TableName("usershealthdata")
public class UsershealthdataVO implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 主键
     */

    @TableField(value = "id")
    private Integer id;


    /**
     * 用户
     */

    @TableField(value = "users_id")
    private Integer usersId;


    /**
     * 当前身高
     */

    @TableField(value = "usershealthdata_num")
    private Double usershealthdataNum;


    /**
     * 当前体重
     */

    @TableField(value = "tizhong_num")
    private Double tizhongNum;


    /**
     * 身体状况
     */

    @TableField(value = "shenti_types")
    private Integer shentiTypes;


    /**
     * 饮食照片
     */

    @TableField(value = "recipe_photo")
    private String recipePhoto;


    /**
     * 备注
     */

    @TableField(value = "usershealthdata_content")
    private String usershealthdataContent;


    /**
     * 下次体检时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat

    @TableField(value = "usershealthdata_time")
    private Date usershealthdataTime;


    /**
     * 逻辑删除
     */

    @TableField(value = "usershealthdata_delete")
    private Integer usershealthdataDelete;


    /**
     * 添加时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat

    @TableField(value = "insert_time")
    private Date insertTime;


    /**
     * 创建时间  show3 listShow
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
	 * 设置：当前身高
	 */
    public Double getUsershealthdataNum() {
        return usershealthdataNum;
    }


    /**
	 * 获取：当前身高
	 */

    public void setUsershealthdataNum(Double usershealthdataNum) {
        this.usershealthdataNum = usershealthdataNum;
    }
    /**
	 * 设置：当前体重
	 */
    public Double getTizhongNum() {
        return tizhongNum;
    }


    /**
	 * 获取：当前体重
	 */

    public void setTizhongNum(Double tizhongNum) {
        this.tizhongNum = tizhongNum;
    }
    /**
	 * 设置：身体状况
	 */
    public Integer getShentiTypes() {
        return shentiTypes;
    }


    /**
	 * 获取：身体状况
	 */

    public void setShentiTypes(Integer shentiTypes) {
        this.shentiTypes = shentiTypes;
    }
    /**
	 * 设置：饮食照片
	 */
    public String getRecipePhoto() {
        return recipePhoto;
    }


    /**
	 * 获取：饮食照片
	 */

    public void setRecipePhoto(String recipePhoto) {
        this.recipePhoto = recipePhoto;
    }
    /**
	 * 设置：备注
	 */
    public String getUsershealthdataContent() {
        return usershealthdataContent;
    }


    /**
	 * 获取：备注
	 */

    public void setUsershealthdataContent(String usershealthdataContent) {
        this.usershealthdataContent = usershealthdataContent;
    }
    /**
	 * 设置：下次体检时间
	 */
    public Date getUsershealthdataTime() {
        return usershealthdataTime;
    }


    /**
	 * 获取：下次体检时间
	 */

    public void setUsershealthdataTime(Date usershealthdataTime) {
        this.usershealthdataTime = usershealthdataTime;
    }
    /**
	 * 设置：逻辑删除
	 */
    public Integer getUsershealthdataDelete() {
        return usershealthdataDelete;
    }


    /**
	 * 获取：逻辑删除
	 */

    public void setUsershealthdataDelete(Integer usershealthdataDelete) {
        this.usershealthdataDelete = usershealthdataDelete;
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
	 * 设置：创建时间  show3 listShow
	 */
    public Date getCreateTime() {
        return createTime;
    }


    /**
	 * 获取：创建时间  show3 listShow
	 */

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

}
