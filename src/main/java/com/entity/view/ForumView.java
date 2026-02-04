package com.entity.view;

import org.apache.tools.ant.util.DateUtils;
import com.annotation.ColumnInfo;
import com.entity.ForumEntity;
import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
import java.util.Date;
import com.utils.DateUtil;

/**
* 论坛
* 后端返回视图实体辅助类
* （通常后端关联的表或者自定义的字段需要返回使用）
*/
@TableName("forum")
public class ForumView extends ForumEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	//当前表
	/**
	* 帖子状态的值
	*/
	@ColumnInfo(comment="帖子状态的字典表值",type="varchar(200)")
	private String forumStateValue;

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
	//级联表 管理员
		/**
		* 用户名
		*/
		@ColumnInfo(comment="用户名",type="varchar(100)")
		private String uusername;
		/**
		* 密码
		*/
		@ColumnInfo(comment="密码",type="varchar(100)")
		private String upassword;
		/**
		* 角色
		*/
		@ColumnInfo(comment="角色",type="varchar(100)")
		private String urole;
		/**
		* 新增时间
		*/
		@ColumnInfo(comment="新增时间",type="timestamp")
		private Date uaddtime;



	public ForumView() {

	}

	public ForumView(ForumEntity forumEntity) {
		try {
			BeanUtils.copyProperties(this, forumEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}



	//当前表的
	/**
	* 获取： 帖子状态的值
	*/
	public String getForumStateValue() {
		return forumStateValue;
	}
	/**
	* 设置： 帖子状态的值
	*/
	public void setForumStateValue(String forumStateValue) {
		this.forumStateValue = forumStateValue;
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
	//级联表的get和set 管理员
		/**
		* 获取： 用户名
		*/
		public String getUusername() {
			return uusername;
		}
		/**
		* 设置： 用户名
		*/
		public void setUusername(String uusername) {
			this.uusername = uusername;
		}
		/**
		* 获取： 密码
		*/
		public String getUpassword() {
			return upassword;
		}
		/**
		* 设置： 密码
		*/
		public void setUpassword(String upassword) {
			this.upassword = upassword;
		}
		/**
		* 获取： 角色
		*/
		public String getUrole() {
			return urole;
		}
		/**
		* 设置： 角色
		*/
		public void setUrole(String urole) {
			this.urole = urole;
		}
		/**
		* 获取： 新增时间
		*/
		public Date getUaddtime() {
			return uaddtime;
		}
		/**
		* 设置： 新增时间
		*/
		public void setUaddtime(Date uaddtime) {
			this.uaddtime = uaddtime;
		}


	@Override
	public String toString() {
		return "ForumView{" +
			", forumStateValue=" + forumStateValue +
			", usersName=" + usersName +
			", usersPhoto=" + usersPhoto +
			", usersIdNumber=" + usersIdNumber +
			", usersPhone=" + usersPhone +
			", usersEmail=" + usersEmail +
			", usersDelete=" + usersDelete +
			"} " + super.toString();
	}
}
