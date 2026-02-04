package com.entity.view;

import org.apache.tools.ant.util.DateUtils;
import com.annotation.ColumnInfo;
import com.entity.MedicineEntity;
import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
import java.util.Date;
import com.utils.DateUtil;

/**
* 药品信息
* 后端返回视图实体辅助类
* （通常后端关联的表或者自定义的字段需要返回使用）
*/
@TableName("medicine")
public class MedicineView extends MedicineEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	//当前表
	/**
	* 药品类型的值
	*/
	@ColumnInfo(comment="药品类型的字典表值",type="varchar(200)")
	private String medicineValue;




	public MedicineView() {

	}

	public MedicineView(MedicineEntity medicineEntity) {
		try {
			BeanUtils.copyProperties(this, medicineEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}



	//当前表的
	/**
	* 获取： 药品类型的值
	*/
	public String getMedicineValue() {
		return medicineValue;
	}
	/**
	* 设置： 药品类型的值
	*/
	public void setMedicineValue(String medicineValue) {
		this.medicineValue = medicineValue;
	}




	@Override
	public String toString() {
		return "MedicineView{" +
			", medicineValue=" + medicineValue +
			"} " + super.toString();
	}
}
