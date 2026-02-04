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
 * 药品信息
 *
 * @author 
 * @email
 */
@TableName("medicine")
public class MedicineEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


	public MedicineEntity() {

	}

	public MedicineEntity(T t) {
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
     * 药品名称
     */
    @ColumnInfo(comment="药品名称",type="varchar(200)")
    @TableField(value = "medicine_name")

    private String medicineName;


    /**
     * 药品照片
     */
    @ColumnInfo(comment="药品照片",type="varchar(200)")
    @TableField(value = "medicine_photo")

    private String medicinePhoto;


    /**
     * 药品类型
     */
    @ColumnInfo(comment="药品类型",type="int(11)")
    @TableField(value = "medicine_types")

    private Integer medicineTypes;


    /**
     * 药品作用
     */
    @ColumnInfo(comment="药品作用",type="varchar(200)")
    @TableField(value = "medicine_zuoyng")

    private String medicineZuoyng;


    /**
     * 药品成分
     */
    @ColumnInfo(comment="药品成分",type="varchar(200)")
    @TableField(value = "medicine_chengfen")

    private String medicineChengfen;


    /**
     * 药品详情
     */
    @ColumnInfo(comment="药品详情",type="longtext")
    @TableField(value = "medicine_content")

    private String medicineContent;


    /**
     * 逻辑删除
     */
    @ColumnInfo(comment="逻辑删除",type="int(11)")
    @TableField(value = "medicine_delete")

    private Integer medicineDelete;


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
	 * 获取：药品名称
	 */
    public String getMedicineName() {
        return medicineName;
    }
    /**
	 * 设置：药品名称
	 */

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }
    /**
	 * 获取：药品照片
	 */
    public String getMedicinePhoto() {
        return medicinePhoto;
    }
    /**
	 * 设置：药品照片
	 */

    public void setMedicinePhoto(String medicinePhoto) {
        this.medicinePhoto = medicinePhoto;
    }
    /**
	 * 获取：药品类型
	 */
    public Integer getMedicineTypes() {
        return medicineTypes;
    }
    /**
	 * 设置：药品类型
	 */

    public void setMedicineTypes(Integer medicineTypes) {
        this.medicineTypes = medicineTypes;
    }
    /**
	 * 获取：药品作用
	 */
    public String getMedicineZuoyng() {
        return medicineZuoyng;
    }
    /**
	 * 设置：药品作用
	 */

    public void setMedicineZuoyng(String medicineZuoyng) {
        this.medicineZuoyng = medicineZuoyng;
    }
    /**
	 * 获取：药品成分
	 */
    public String getMedicineChengfen() {
        return medicineChengfen;
    }
    /**
	 * 设置：药品成分
	 */

    public void setMedicineChengfen(String medicineChengfen) {
        this.medicineChengfen = medicineChengfen;
    }
    /**
	 * 获取：药品详情
	 */
    public String getMedicineContent() {
        return medicineContent;
    }
    /**
	 * 设置：药品详情
	 */

    public void setMedicineContent(String medicineContent) {
        this.medicineContent = medicineContent;
    }
    /**
	 * 获取：逻辑删除
	 */
    public Integer getMedicineDelete() {
        return medicineDelete;
    }
    /**
	 * 设置：逻辑删除
	 */

    public void setMedicineDelete(Integer medicineDelete) {
        this.medicineDelete = medicineDelete;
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
        return "Medicine{" +
            ", id=" + id +
            ", medicineName=" + medicineName +
            ", medicinePhoto=" + medicinePhoto +
            ", medicineTypes=" + medicineTypes +
            ", medicineZuoyng=" + medicineZuoyng +
            ", medicineChengfen=" + medicineChengfen +
            ", medicineContent=" + medicineContent +
            ", medicineDelete=" + medicineDelete +
            ", insertTime=" + DateUtil.convertString(insertTime,"yyyy-MM-dd") +
            ", createTime=" + DateUtil.convertString(createTime,"yyyy-MM-dd") +
        "}";
    }
}
