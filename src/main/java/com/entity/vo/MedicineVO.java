package com.entity.vo;

import com.entity.MedicineEntity;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;

/**
 * 药品信息
 * 手机端接口返回实体辅助类
 * （主要作用去除一些不必要的字段）
 */
@TableName("medicine")
public class MedicineVO implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 主键
     */

    @TableField(value = "id")
    private Integer id;


    /**
     * 药品名称
     */

    @TableField(value = "medicine_name")
    private String medicineName;


    /**
     * 药品照片
     */

    @TableField(value = "medicine_photo")
    private String medicinePhoto;


    /**
     * 药品类型
     */

    @TableField(value = "medicine_types")
    private Integer medicineTypes;


    /**
     * 药品作用
     */

    @TableField(value = "medicine_zuoyng")
    private String medicineZuoyng;


    /**
     * 药品成分
     */

    @TableField(value = "medicine_chengfen")
    private String medicineChengfen;


    /**
     * 药品详情
     */

    @TableField(value = "medicine_content")
    private String medicineContent;


    /**
     * 逻辑删除
     */

    @TableField(value = "medicine_delete")
    private Integer medicineDelete;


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
	 * 设置：药品名称
	 */
    public String getMedicineName() {
        return medicineName;
    }


    /**
	 * 获取：药品名称
	 */

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }
    /**
	 * 设置：药品照片
	 */
    public String getMedicinePhoto() {
        return medicinePhoto;
    }


    /**
	 * 获取：药品照片
	 */

    public void setMedicinePhoto(String medicinePhoto) {
        this.medicinePhoto = medicinePhoto;
    }
    /**
	 * 设置：药品类型
	 */
    public Integer getMedicineTypes() {
        return medicineTypes;
    }


    /**
	 * 获取：药品类型
	 */

    public void setMedicineTypes(Integer medicineTypes) {
        this.medicineTypes = medicineTypes;
    }
    /**
	 * 设置：药品作用
	 */
    public String getMedicineZuoyng() {
        return medicineZuoyng;
    }


    /**
	 * 获取：药品作用
	 */

    public void setMedicineZuoyng(String medicineZuoyng) {
        this.medicineZuoyng = medicineZuoyng;
    }
    /**
	 * 设置：药品成分
	 */
    public String getMedicineChengfen() {
        return medicineChengfen;
    }


    /**
	 * 获取：药品成分
	 */

    public void setMedicineChengfen(String medicineChengfen) {
        this.medicineChengfen = medicineChengfen;
    }
    /**
	 * 设置：药品详情
	 */
    public String getMedicineContent() {
        return medicineContent;
    }


    /**
	 * 获取：药品详情
	 */

    public void setMedicineContent(String medicineContent) {
        this.medicineContent = medicineContent;
    }
    /**
	 * 设置：逻辑删除
	 */
    public Integer getMedicineDelete() {
        return medicineDelete;
    }


    /**
	 * 获取：逻辑删除
	 */

    public void setMedicineDelete(Integer medicineDelete) {
        this.medicineDelete = medicineDelete;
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
