package com.entity.view;

import org.apache.tools.ant.util.DateUtils;
import com.annotation.ColumnInfo;
import com.entity.UsershealthdataEntity;
import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
import java.util.Date;
import com.utils.DateUtil;

/**
* 体检记录
* 后端返回视图实体辅助类
* （通常后端关联的表或者自定义的字段需要返回使用）
*/
@TableName("usershealthdata")
public class UsershealthdataView extends UsershealthdataEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	//当前表
	/**
	* 身体状况的值
	*/
	@ColumnInfo(comment="身体状况的字典表值",type="varchar(200)")
	private String shentiValue;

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



	public UsershealthdataView() {

	}

	public UsershealthdataView(UsershealthdataEntity usershealthdataEntity) {
		try {
			BeanUtils.copyProperties(this, usershealthdataEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}



	//当前表的
	/**
	* 获取： 身体状况的值
	*/
	public String getShentiValue() {
		return shentiValue;
	}
	/**
	* 设置： 身体状况的值
	*/
	public void setShentiValue(String shentiValue) {
		this.shentiValue = shentiValue;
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
		return "UsershealthdataView{" +
			", shentiValue=" + shentiValue +
			", usersName=" + usersName +
			", usersPhoto=" + usersPhoto +
			", usersIdNumber=" + usersIdNumber +
			", usersPhone=" + usersPhone +
			", usersEmail=" + usersEmail +
			", usersDelete=" + usersDelete +
			"} " + super.toString();
	}
}
