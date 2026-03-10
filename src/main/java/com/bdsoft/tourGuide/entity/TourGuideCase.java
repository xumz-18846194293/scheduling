package com.bdsoft.tourGuide.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 导游基本信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-24
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TOUR_GUIDE_CASE")
public class TourGuideCase implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("UUID")
    private  String uuid;

    /**
     * 身份证号
     */
    @TableField("ZJHM")
    private String zjhm;

    /**
     * 导游证号
     */
    @TableField("DYZH")
    private String dyzh;

    /**
     * 姓名
     */
    @TableField("XM")
    private String xm;

    /**
     * 性别
     */
    @TableField("XB")
    private String xb;

    /**
     * 语种
     */
    @TableField("YUZHONG")
    private String yuzhong;

    /**
     * 资格证号
     */
    @TableField("ZIGEZHENGHAO")
    private String zigezhenghao;

    /**
     * 出生日期
     */
    @TableField("CHUSHENGRIQI")
    private String chushengriqi;

    /**
     * 学历
     */
    @TableField("XUELI")
    private String xueli;

    /**
     * 民族
     */
    @TableField("MINZU")
    private String minzu;

    /**
     * 毕业院校
     */
    @TableField("SCHOOL")
    private String school;

    /**
     * 等级
     */
    @TableField("LEVEL")
    private String level;

    /**
     * 等级证号
     */
    @TableField("LEVEL_CARD")
    private String levelCard;

    /**
     * 联系电话
     */
    @TableField("MOBILE")
    private String mobile;

    /**
     * 是否为赴台领队（0否1是）
     */
    @TableField("IS_TW_ESCORT")
    private String isTwEscort;

    /**
     * 是否为出境领队（0否1是）
     */
    @TableField("IS_OVERSEAS_ESCORT")
    private String isOverseasEscort;

    /**
     * 全职
     */
    @TableField("FULLTIME")
    private String fulltime;

    /**
     * 所属旅行社
     */
    @TableField("REGISTRATION_AUTHORITY")
    private String registrationAuthority;

    /**
     * 发证机构
     */
    @TableField("REGISTRATION_GOV")
    private String registrationGov;

    /**
     * 0行业协会1旅游公司
     */
    @TableField("REGISTRATION_TYPE")
    private String registrationType;

    /**
     * 有效期开始日期
     */
    @TableField("VALIDITY_BEGIN")
    private Date validityBegin;

    /**
     * 有效期截止日期
     */
    @TableField("VALIDITY_END")
    private Date validityEnd;

    /**
     * 特长
     */
    @TableField("SPECIALITY")
    private String speciality;

    /**
     * 评分
     */
    @TableField("STAR_LEVEL")
    private String starLevel;

    /**
     * 照片
     */
    @TableField("PIC_AVATAR")
    private String picAvatar;

    /**
     * 创建时间
     */
    @TableField("CREATE_DATE")
    private Date createDate;


}
