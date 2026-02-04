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
 * 用户
 *
 * @author 
 * @email
 */
@TableName("users")
public class UsersEntity<T> implements Serializable {
    private static final long serialVersionUID = 1L;


	public UsersEntity() {

	}

	public UsersEntity(T t) {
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
     * 账户
     */
    @ColumnInfo(comment="账户",type="varchar(200)")
    @TableField(value = "username")

    private String username;


    /**
     * 密码
     */
    @ColumnInfo(comment="密码",type="varchar(200)")
    @TableField(value = "password")

    private String password;


    /**
     * 用户姓名
     */
    @ColumnInfo(comment="用户姓名",type="varchar(200)")
    @TableField(value = "users_name")

    private String usersName;


    /**
     * 性别
     */
    @ColumnInfo(comment="性别",type="int(11)")
    @TableField(value = "sex_types")

    private Integer sexTypes;


    /**
     * 头像
     */
    @ColumnInfo(comment="头像",type="varchar(200)")
    @TableField(value = "users_photo")

    private String usersPhoto;


    /**
     * 身份证号
     */
    @ColumnInfo(comment="身份证号",type="varchar(200)")
    @TableField(value = "users_id_number")

    private String usersIdNumber;


    /**
     * 联系方式
     */
    @ColumnInfo(comment="联系方式",type="varchar(200)")
    @TableField(value = "users_phone")

    private String usersPhone;


    /**
     * 电子邮箱
     */
    @ColumnInfo(comment="电子邮箱",type="varchar(200)")
    @TableField(value = "users_email")

    private String usersEmail;


    /**
     * 逻辑删除
     */
    @ColumnInfo(comment="逻辑删除",type="int(11)")
    @TableField(value = "users_delete")

    private Integer usersDelete;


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
	 * 获取：账户
	 */
    public String getUsername() {
        return username;
    }
    /**
	 * 设置：账户
	 */

    public void setUsername(String username) {
        this.username = username;
    }
    /**
	 * 获取：密码
	 */
    public String getPassword() {
        return password;
    }
    /**
	 * 设置：密码
	 */

    public void setPassword(String password) {
        this.password = password;
    }
    /**
	 * 获取：用户姓名
	 */
    public String getUsersName() {
        return usersName;
    }
    /**
	 * 设置：用户姓名
	 */

    public void setUsersName(String usersName) {
        this.usersName = usersName;
    }
    /**
	 * 获取：性别
	 */
    public Integer getSexTypes() {
        return sexTypes;
    }
    /**
	 * 设置：性别
	 */

    public void setSexTypes(Integer sexTypes) {
        this.sexTypes = sexTypes;
    }
    /**
	 * 获取：头像
	 */
    public String getUsersPhoto() {
        return usersPhoto;
    }
    /**
	 * 设置：头像
	 */

    public void setUsersPhoto(String usersPhoto) {
        this.usersPhoto = usersPhoto;
    }
    /**
	 * 获取：身份证号
	 */
    public String getUsersIdNumber() {
        return usersIdNumber;
    }
    /**
	 * 设置：身份证号
	 */

    public void setUsersIdNumber(String usersIdNumber) {
        this.usersIdNumber = usersIdNumber;
    }
    /**
	 * 获取：联系方式
	 */
    public String getUsersPhone() {
        return usersPhone;
    }
    /**
	 * 设置：联系方式
	 */

    public void setUsersPhone(String usersPhone) {
        this.usersPhone = usersPhone;
    }
    /**
	 * 获取：电子邮箱
	 */
    public String getUsersEmail() {
        return usersEmail;
    }
    /**
	 * 设置：电子邮箱
	 */

    public void setUsersEmail(String usersEmail) {
        this.usersEmail = usersEmail;
    }
    /**
	 * 获取：逻辑删除
	 */
    public Integer getUsersDelete() {
        return usersDelete;
    }
    /**
	 * 设置：逻辑删除
	 */

    public void setUsersDelete(Integer usersDelete) {
        this.usersDelete = usersDelete;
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
        return "Users{" +
            ", id=" + id +
            ", username=" + username +
            ", password=" + password +
            ", usersName=" + usersName +
            ", sexTypes=" + sexTypes +
            ", usersPhoto=" + usersPhoto +
            ", usersIdNumber=" + usersIdNumber +
            ", usersPhone=" + usersPhone +
            ", usersEmail=" + usersEmail +
            ", usersDelete=" + usersDelete +
            ", createTime=" + DateUtil.convertString(createTime,"yyyy-MM-dd") +
        "}";
    }
}
