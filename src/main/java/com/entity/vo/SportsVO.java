package com.entity.vo;

import com.entity.SportsEntity;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.annotations.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.util.Date;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;

/**
 * 运动教程
 * 手机端接口返回实体辅助类
 * （主要作用去除一些不必要的字段）
 */
@TableName("sports")
public class SportsVO implements Serializable {
    private static final long serialVersionUID = 1L;


    /**
     * 主键
     */

    @TableField(value = "id")
    private Integer id;


    /**
     * 标题
     */

    @TableField(value = "sports_name")
    private String sportsName;


    /**
     * 运动照片
     */

    @TableField(value = "sports_photo")
    private String sportsPhoto;


    /**
     * 运动类型
     */

    @TableField(value = "sports_types")
    private Integer sportsTypes;


    /**
     * 运动视频
     */

    @TableField(value = "sports_video")
    private String sportsVideo;


    /**
     * 消耗热量
     */

    @TableField(value = "sports_num")
    private Integer sportsNum;


    /**
     * 赞
     */

    @TableField(value = "zan_number")
    private Integer zanNumber;


    /**
     * 踩
     */

    @TableField(value = "cai_number")
    private Integer caiNumber;


    /**
     * 运动介绍
     */

    @TableField(value = "sports_content")
    private String sportsContent;


    /**
     * 逻辑删除
     */

    @TableField(value = "sports_delete")
    private Integer sportsDelete;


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
	 * 设置：标题
	 */
    public String getSportsName() {
        return sportsName;
    }


    /**
	 * 获取：标题
	 */

    public void setSportsName(String sportsName) {
        this.sportsName = sportsName;
    }
    /**
	 * 设置：运动照片
	 */
    public String getSportsPhoto() {
        return sportsPhoto;
    }


    /**
	 * 获取：运动照片
	 */

    public void setSportsPhoto(String sportsPhoto) {
        this.sportsPhoto = sportsPhoto;
    }
    /**
	 * 设置：运动类型
	 */
    public Integer getSportsTypes() {
        return sportsTypes;
    }


    /**
	 * 获取：运动类型
	 */

    public void setSportsTypes(Integer sportsTypes) {
        this.sportsTypes = sportsTypes;
    }
    /**
	 * 设置：运动视频
	 */
    public String getSportsVideo() {
        return sportsVideo;
    }


    /**
	 * 获取：运动视频
	 */

    public void setSportsVideo(String sportsVideo) {
        this.sportsVideo = sportsVideo;
    }
    /**
	 * 设置：消耗热量
	 */
    public Integer getSportsNum() {
        return sportsNum;
    }


    /**
	 * 获取：消耗热量
	 */

    public void setSportsNum(Integer sportsNum) {
        this.sportsNum = sportsNum;
    }
    /**
	 * 设置：赞
	 */
    public Integer getZanNumber() {
        return zanNumber;
    }


    /**
	 * 获取：赞
	 */

    public void setZanNumber(Integer zanNumber) {
        this.zanNumber = zanNumber;
    }
    /**
	 * 设置：踩
	 */
    public Integer getCaiNumber() {
        return caiNumber;
    }


    /**
	 * 获取：踩
	 */

    public void setCaiNumber(Integer caiNumber) {
        this.caiNumber = caiNumber;
    }
    /**
	 * 设置：运动介绍
	 */
    public String getSportsContent() {
        return sportsContent;
    }


    /**
	 * 获取：运动介绍
	 */

    public void setSportsContent(String sportsContent) {
        this.sportsContent = sportsContent;
    }
    /**
	 * 设置：逻辑删除
	 */
    public Integer getSportsDelete() {
        return sportsDelete;
    }


    /**
	 * 获取：逻辑删除
	 */

    public void setSportsDelete(Integer sportsDelete) {
        this.sportsDelete = sportsDelete;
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
