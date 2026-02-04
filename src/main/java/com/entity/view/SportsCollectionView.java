package com.entity.view;

import org.apache.tools.ant.util.DateUtils;
import com.annotation.ColumnInfo;
import com.entity.SportsCollectionEntity;
import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
import java.util.Date;
import com.utils.DateUtil;

/**
* 运动教程收藏
* 后端返回视图实体辅助类
* （通常后端关联的表或者自定义的字段需要返回使用）
*/
@TableName("sports_collection")
public class SportsCollectionView extends SportsCollectionEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	//当前表
	/**
	* 类型的值
	*/
	@ColumnInfo(comment="类型的字典表值",type="varchar(200)")
	private String sportsCollectionValue;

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
	//级联表 运动教程
		/**
		* 标题
		*/

		@ColumnInfo(comment="标题",type="varchar(200)")
		private String sportsName;
		/**
		* 运动照片
		*/

		@ColumnInfo(comment="运动照片",type="varchar(200)")
		private String sportsPhoto;
		/**
		* 运动类型
		*/
		@ColumnInfo(comment="运动类型",type="int(11)")
		private Integer sportsTypes;
			/**
			* 运动类型的值
			*/
			@ColumnInfo(comment="运动类型的字典表值",type="varchar(200)")
			private String sportsValue;
		/**
		* 运动视频
		*/

		@ColumnInfo(comment="运动视频",type="varchar(200)")
		private String sportsVideo;
		/**
		* 消耗热量
		*/

		@ColumnInfo(comment="消耗热量",type="int(11)")
		private Integer sportsNum;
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
		* 运动介绍
		*/

		@ColumnInfo(comment="运动介绍",type="longtext")
		private String sportsContent;
		/**
		* 逻辑删除
		*/

		@ColumnInfo(comment="逻辑删除",type="int(11)")
		private Integer sportsDelete;



	public SportsCollectionView() {

	}

	public SportsCollectionView(SportsCollectionEntity sportsCollectionEntity) {
		try {
			BeanUtils.copyProperties(this, sportsCollectionEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}



	//当前表的
	/**
	* 获取： 类型的值
	*/
	public String getSportsCollectionValue() {
		return sportsCollectionValue;
	}
	/**
	* 设置： 类型的值
	*/
	public void setSportsCollectionValue(String sportsCollectionValue) {
		this.sportsCollectionValue = sportsCollectionValue;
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
	//级联表的get和set 运动教程

		/**
		* 获取： 标题
		*/
		public String getSportsName() {
			return sportsName;
		}
		/**
		* 设置： 标题
		*/
		public void setSportsName(String sportsName) {
			this.sportsName = sportsName;
		}

		/**
		* 获取： 运动照片
		*/
		public String getSportsPhoto() {
			return sportsPhoto;
		}
		/**
		* 设置： 运动照片
		*/
		public void setSportsPhoto(String sportsPhoto) {
			this.sportsPhoto = sportsPhoto;
		}
		/**
		* 获取： 运动类型
		*/
		public Integer getSportsTypes() {
			return sportsTypes;
		}
		/**
		* 设置： 运动类型
		*/
		public void setSportsTypes(Integer sportsTypes) {
			this.sportsTypes = sportsTypes;
		}


			/**
			* 获取： 运动类型的值
			*/
			public String getSportsValue() {
				return sportsValue;
			}
			/**
			* 设置： 运动类型的值
			*/
			public void setSportsValue(String sportsValue) {
				this.sportsValue = sportsValue;
			}

		/**
		* 获取： 运动视频
		*/
		public String getSportsVideo() {
			return sportsVideo;
		}
		/**
		* 设置： 运动视频
		*/
		public void setSportsVideo(String sportsVideo) {
			this.sportsVideo = sportsVideo;
		}

		/**
		* 获取： 消耗热量
		*/
		public Integer getSportsNum() {
			return sportsNum;
		}
		/**
		* 设置： 消耗热量
		*/
		public void setSportsNum(Integer sportsNum) {
			this.sportsNum = sportsNum;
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
		* 获取： 运动介绍
		*/
		public String getSportsContent() {
			return sportsContent;
		}
		/**
		* 设置： 运动介绍
		*/
		public void setSportsContent(String sportsContent) {
			this.sportsContent = sportsContent;
		}

		/**
		* 获取： 逻辑删除
		*/
		public Integer getSportsDelete() {
			return sportsDelete;
		}
		/**
		* 设置： 逻辑删除
		*/
		public void setSportsDelete(Integer sportsDelete) {
			this.sportsDelete = sportsDelete;
		}


	@Override
	public String toString() {
		return "SportsCollectionView{" +
			", sportsCollectionValue=" + sportsCollectionValue +
			", sportsName=" + sportsName +
			", sportsPhoto=" + sportsPhoto +
			", sportsVideo=" + sportsVideo +
			", sportsNum=" + sportsNum +
			", zanNumber=" + zanNumber +
			", caiNumber=" + caiNumber +
			", sportsContent=" + sportsContent +
			", sportsDelete=" + sportsDelete +
			", usersName=" + usersName +
			", usersPhoto=" + usersPhoto +
			", usersIdNumber=" + usersIdNumber +
			", usersPhone=" + usersPhone +
			", usersEmail=" + usersEmail +
			", usersDelete=" + usersDelete +
			"} " + super.toString();
	}
}
