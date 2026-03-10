package com.bdsoft.coachMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 教练员信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-07
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("BFAA03_DRVN_TRAINN_COACH")
public class Bfaa03DrvnTrainnCoach implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("IS_LOCKED")
    private String isLocked;

    @TableField("STATUS")
    private String status;

    @TableField("NAME")
    private String name;

    @TableField("SEX")
    private String sex;

    @TableField("BIRTHDAY")
    private Date birthday;

    @TableField("XUELI")
    private String xueli;

    @TableField("VOCATIONAL_SKILLS_EDUCATION")
    private String vocationalSkillsEducation;

    @TableField("ID_CARD")
    private String idCard;

    @TableField("COACHN_VEHIC_TYPE")
    private String coachnVehicType;

    @TableField("DRIVER_LICENSE_TIME")
    private Date driverLicenseTime;

    @TableField("COACHN_TYPE")
    private String coachnType;

    @TableField("COACHN_VEHIC_TYPE_EXP")
    private String coachnVehicTypeExp;

    @TableField("SAFE_DRIVING_EXP")
    private String safeDrivingExp;

    @TableField("REMARK")
    private String remark;

    @TableField("AGENT_NAME")
    private String agentName;

    @TableField("AGENT_PHONE")
    private String agentPhone;

    @TableField("AGENT_MOBILE")
    private String agentMobile;

    @TableField("SERVICE_UNIT")
    private String serviceUnit;

    @TableField("YEHU_ID")
    private String yehuId;

    @TableField("AREA")
    private String area;

    @TableField("YEHU_BELONG_ORG_ID")
    private String yehuBelongOrgId;

    @TableField("EDITOR_ID")
    private String editorId;

    @TableField("LOGOFF_TYPE")
    private String logoffType;

    @TableField("CREATE_TIME")
    private Date createTime;

    @TableField("UPDATE_TIME")
    private Date updateTime;

    @TableField("BUSINESS")
    private String business;

    @TableField("DRIVING_VEHIC_TYPE")
    private String drivingVehicType;

    @TableField("CREATE_DATE")
    private Date createDate;

    @TableField("UPDATE_DATE")
    private Date updateDate;


}
