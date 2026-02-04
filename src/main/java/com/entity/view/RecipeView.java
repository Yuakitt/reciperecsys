package com.entity.view;

import org.apache.tools.ant.util.DateUtils;
import com.annotation.ColumnInfo;
import com.entity.RecipeEntity;
import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
import java.util.Date;
import com.utils.DateUtil;

/**
* 健康食谱
* 后端返回视图实体辅助类
* （通常后端关联的表或者自定义的字段需要返回使用）
*/
@TableName("recipe")
public class RecipeView extends RecipeEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	//当前表
	/**
	* 食谱类型的值
	*/
	@ColumnInfo(comment="食谱类型的字典表值",type="varchar(200)")
	private String recipeValue;




	public RecipeView() {

	}

	public RecipeView(RecipeEntity recipeEntity) {
		try {
			BeanUtils.copyProperties(this, recipeEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}



	//当前表的
	/**
	* 获取： 食谱类型的值
	*/
	public String getRecipeValue() {
		return recipeValue;
	}
	/**
	* 设置： 食谱类型的值
	*/
	public void setRecipeValue(String recipeValue) {
		this.recipeValue = recipeValue;
	}




	@Override
	public String toString() {
		return "RecipeView{" +
			", recipeValue=" + recipeValue +
			"} " + super.toString();
	}
}
