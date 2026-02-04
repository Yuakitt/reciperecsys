package com.entity.view;

import org.apache.tools.ant.util.DateUtils;
import com.annotation.ColumnInfo;
import com.entity.RecipeCollectionEntity;
import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
import java.util.Date;
import com.utils.DateUtil;

/**
* 健康食谱收藏
* 后端返回视图实体辅助类
* （通常后端关联的表或者自定义的字段需要返回使用）
*/
@TableName("recipe_collection")
public class RecipeCollectionView extends RecipeCollectionEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	//当前表
	/**
	* 类型的值
	*/
	@ColumnInfo(comment="类型的字典表值",type="varchar(200)")
	private String recipeCollectionValue;

	//级联表 健康食谱
		/**
		* 食谱标题
		*/

		@ColumnInfo(comment="食谱标题",type="varchar(200)")
		private String recipeName;
		/**
		* 食谱照片
		*/

		@ColumnInfo(comment="食谱照片",type="varchar(200)")
		private String recipePhoto;
		/**
		* 食谱类型
		*/
		@ColumnInfo(comment="食谱类型",type="int(11)")
		private Integer recipeTypes;
			/**
			* 食谱类型的值
			*/
			@ColumnInfo(comment="食谱类型的字典表值",type="varchar(200)")
			private String recipeValue;
		/**
		* 所含热量
		*/

		@ColumnInfo(comment="所含热量",type="int(11)")
		private Integer recipeNum;
		/**
		* 赞
		*/

		@ColumnInfo(comment="赞",type="int(11)")
		private Integer zanNumber;
		/**
		* 踩
		*/

		@ColumnInfo(comment="踩",type="int(11)")
		private Integer caiNumber;
		/**
		* 制作教程
		*/

		@ColumnInfo(comment="制作教程",type="longtext")
		private String recipeContent;
		/**
		* 逻辑删除
		*/

		@ColumnInfo(comment="逻辑删除",type="int(11)")
		private Integer recipeDelete;
	//级联表 用户
		/**
		* 用户姓名
		*/

		@ColumnInfo(comment="用户姓名",type="varchar(200)")
		private String usersName;
		/**
		* 头像
		*/

		@ColumnInfo(comment="头像",type="varchar(200)")
		private String usersPhoto;
		/**
		* 身份证号
		*/

		@ColumnInfo(comment="身份证号",type="varchar(200)")
		private String usersIdNumber;
		/**
		* 联系方式
		*/

		@ColumnInfo(comment="联系方式",type="varchar(200)")
		private String usersPhone;
		/**
		* 电子邮箱
		*/

		@ColumnInfo(comment="电子邮箱",type="varchar(200)")
		private String usersEmail;
		/**
		* 逻辑删除
		*/

		@ColumnInfo(comment="逻辑删除",type="int(11)")
		private Integer usersDelete;



	public RecipeCollectionView() {

	}

	public RecipeCollectionView(RecipeCollectionEntity recipeCollectionEntity) {
		try {
			BeanUtils.copyProperties(this, recipeCollectionEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}



	//当前表的
	/**
	* 获取： 类型的值
	*/
	public String getRecipeCollectionValue() {
		return recipeCollectionValue;
	}
	/**
	* 设置： 类型的值
	*/
	public void setRecipeCollectionValue(String recipeCollectionValue) {
		this.recipeCollectionValue = recipeCollectionValue;
	}


	//级联表的get和set 健康食谱

		/**
		* 获取： 食谱标题
		*/
		public String getRecipeName() {
			return recipeName;
		}
		/**
		* 设置： 食谱标题
		*/
		public void setRecipeName(String recipeName) {
			this.recipeName = recipeName;
		}

		/**
		* 获取： 食谱照片
		*/
		public String getRecipePhoto() {
			return recipePhoto;
		}
		/**
		* 设置： 食谱照片
		*/
		public void setRecipePhoto(String recipePhoto) {
			this.recipePhoto = recipePhoto;
		}
		/**
		* 获取： 食谱类型
		*/
		public Integer getRecipeTypes() {
			return recipeTypes;
		}
		/**
		* 设置： 食谱类型
		*/
		public void setRecipeTypes(Integer recipeTypes) {
			this.recipeTypes = recipeTypes;
		}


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

		/**
		* 获取： 所含热量
		*/
		public Integer getRecipeNum() {
			return recipeNum;
		}
		/**
		* 设置： 所含热量
		*/
		public void setRecipeNum(Integer recipeNum) {
			this.recipeNum = recipeNum;
		}

		/**
		* 获取： 赞
		*/
		public Integer getZanNumber() {
			return zanNumber;
		}
		/**
		* 设置： 赞
		*/
		public void setZanNumber(Integer zanNumber) {
			this.zanNumber = zanNumber;
		}

		/**
		* 获取： 踩
		*/
		public Integer getCaiNumber() {
			return caiNumber;
		}
		/**
		* 设置： 踩
		*/
		public void setCaiNumber(Integer caiNumber) {
			this.caiNumber = caiNumber;
		}

		/**
		* 获取： 制作教程
		*/
		public String getRecipeContent() {
			return recipeContent;
		}
		/**
		* 设置： 制作教程
		*/
		public void setRecipeContent(String recipeContent) {
			this.recipeContent = recipeContent;
		}

		/**
		* 获取： 逻辑删除
		*/
		public Integer getRecipeDelete() {
			return recipeDelete;
		}
		/**
		* 设置： 逻辑删除
		*/
		public void setRecipeDelete(Integer recipeDelete) {
			this.recipeDelete = recipeDelete;
		}
	//级联表的get和set 用户

		/**
		* 获取： 用户姓名
		*/
		public String getUsersName() {
			return usersName;
		}
		/**
		* 设置： 用户姓名
		*/
		public void setUsersName(String usersName) {
			this.usersName = usersName;
		}

		/**
		* 获取： 头像
		*/
		public String getUsersPhoto() {
			return usersPhoto;
		}
		/**
		* 设置： 头像
		*/
		public void setUsersPhoto(String usersPhoto) {
			this.usersPhoto = usersPhoto;
		}

		/**
		* 获取： 身份证号
		*/
		public String getUsersIdNumber() {
			return usersIdNumber;
		}
		/**
		* 设置： 身份证号
		*/
		public void setUsersIdNumber(String usersIdNumber) {
			this.usersIdNumber = usersIdNumber;
		}

		/**
		* 获取： 联系方式
		*/
		public String getUsersPhone() {
			return usersPhone;
		}
		/**
		* 设置： 联系方式
		*/
		public void setUsersPhone(String usersPhone) {
			this.usersPhone = usersPhone;
		}

		/**
		* 获取： 电子邮箱
		*/
		public String getUsersEmail() {
			return usersEmail;
		}
		/**
		* 设置： 电子邮箱
		*/
		public void setUsersEmail(String usersEmail) {
			this.usersEmail = usersEmail;
		}

		/**
		* 获取： 逻辑删除
		*/
		public Integer getUsersDelete() {
			return usersDelete;
		}
		/**
		* 设置： 逻辑删除
		*/
		public void setUsersDelete(Integer usersDelete) {
			this.usersDelete = usersDelete;
		}


	@Override
	public String toString() {
		return "RecipeCollectionView{" +
			", recipeCollectionValue=" + recipeCollectionValue +
			", recipeName=" + recipeName +
			", recipePhoto=" + recipePhoto +
			", recipeNum=" + recipeNum +
			", zanNumber=" + zanNumber +
			", caiNumber=" + caiNumber +
			", recipeContent=" + recipeContent +
			", recipeDelete=" + recipeDelete +
			", usersName=" + usersName +
			", usersPhoto=" + usersPhoto +
			", usersIdNumber=" + usersIdNumber +
			", usersPhone=" + usersPhone +
			", usersEmail=" + usersEmail +
			", usersDelete=" + usersDelete +
			"} " + super.toString();
	}
}
