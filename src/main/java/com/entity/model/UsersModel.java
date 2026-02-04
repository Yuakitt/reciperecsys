package com.entity.model;

import com.entity.UsersEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;
import java.io.Serializable;


/**
 * 用户
 * 接收传参的实体类
 *（实际开发中配合移动端接口开发手动去掉些没用的字段， 后端一般用entity就够用了）
 * 取自ModelAndView 的model名称
 */
public class UsersModel implements Serializable {
    private static final long serialVersionUID = 1L;




    /**
     * 主键
     */
    private Integer id;


    /**
     * 账户
     */
    private String username;


    /**
     * 密码
     */
    private String password;


    /**
     * 用户姓名
     */
    private String usersName;


    /**
     * 性别
     */
    private Integer sexTypes;


    /**
     * 头像
     */
    private String usersPhoto;


    /**
     * 身份证号
     */
    private String usersIdNumber;


    /**
     * 联系方式
     */
    private String usersPhone;


    /**
     * 电子邮箱
     */
    private String usersEmail;


    /**
     * 逻辑删除
     */
    private Integer usersDelete;


    /**
     * 创建时间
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

    }
