package com.bdsoft.TeamMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 旅游电子行程单 游客信息表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("YK_LIST")
public class YkList implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 编号
     */
    @TableId("ID")
    private String id;

    /**
     * 游客姓名
     */
    @TableField("XM")
    private String xm;

    /**
     * 游客性别
     */
    @TableField("XB")
    private String Xb;

    /**
     * 证件号码
     */
    @TableField("ZJHM")
    private String Zjhm;

    /**
     * 联系方式
     */
    @TableField("MOBILE")
    private String Mobile;

    /**
     * 出生日期
     */
    @TableField("BIRTH")
    private Date Birth;

    /**
     * 团队编号
     */
    @TableField("M_ID")
    private String mId;

    /**
     * 国籍
     */
    @TableField("ZJHM_GJ")
    private String zjhmGj;

    /**
     * 证件类型
     */
    @TableField("ZJHM_LX")
    private String zjhmLx;


}
