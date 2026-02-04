package com.entity.model;

import com.entity.MedicineEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;


/**
 * 药品信息
 * 接收传参的实体类
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 */
public class MedicineModel implements Serializable {
    private static final long serialVersionUID = 1L;




    /**
     * 主键
     */
    private Integer id;


    /**
     * 药品名称
     */
    private String medicineName;


    /**
     * 药品照片
     */
    private String medicinePhoto;


    /**
     * 药品类型
     */
    private Integer medicineTypes;


    /**
     * 药品作用
     */
    private String medicineZuoyng;


    /**
     * 药品成分
     */
    private String medicineChengfen;


    /**
     * 药品详情
     */
    private String medicineContent;


    /**
     * 逻辑删除
     */
    private Integer medicineDelete;


    /**
     * 录入时间
     */
    @JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
    private Date insertTime;


    /**
     * 创建时间  show1 show2 photoShow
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
	 * 获取：创建时间  show1 show2 photoShow
	 */
    public Date getCreateTime() {
        return createTime;
    }


    /**
	 * 设置：创建时间  show1 show2 photoShow
	 */
    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    }
