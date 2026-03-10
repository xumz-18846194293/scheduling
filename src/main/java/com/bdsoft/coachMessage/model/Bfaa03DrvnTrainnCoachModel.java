package com.bdsoft.coachMessage.model;

import cn.hutool.core.annotation.Alias;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

/**
 * @author Zhao
 * @create 2022-02-28-14:13
 * 教练员信息
 */
@Getter
@Setter
@ToString
public class Bfaa03DrvnTrainnCoachModel implements Serializable {

    @Alias("ID")
    private String id;

    @Alias("IS_LOCKED")
    private String isLocked;

    @Alias("STATUS")
    private String status;

    @Alias("NAME")
    private String name;

    @Alias("SEX")
    private String sex;

    @Alias("BIRTHDAY")
    private String birthday;

    @Alias("XUELI")
    private String xueli;

    @Alias("VOCATIONAL_SKILLS_EDUCATION")
    private String vocationalSkillsEducation;

    @Alias("ID_CARD")
    private String idCard;

    @Alias("COACHN_VEHIC_TYPE")
    private String coachnVehicType;

    @Alias("DRIVER_LICENSE_TIME")
    private String driverLicenseTime;

    @Alias("COACHN_TYPE")
    private String coachnType;

    @Alias("COACHN_VEHIC_TYPE_EXP")
    private String coachnVehicTypeExp;

    @Alias("SAFE_DRIVING_EXP")
    private String safeDrivingExp;

    @Alias("REMARK")
    private String remark;

    @Alias("AGENT_NAME")
    private String agentName;

    @Alias("AGENT_PHONE")
    private String agentPhone;

    @Alias("AGENT_MOBILE")
    private String agentMobile;

    @Alias("SERVICE_UNIT")
    private String serviceUnit;

    @Alias("YEHU_ID")
    private String yehuId;

    @Alias("AREA")
    private String area;

    @Alias("YEHU_BELONG_ORG_ID")
    private String yehuBelongOrgId;

    @Alias("EDITOR_ID")
    private String editorId;

    @Alias("LOGOFF_TYPE")
    private String logoffType;

    @Alias("CREATE_TIME")
    private String createTime;

    @Alias("UPDATE_TIME")
    private String updateTime;

    @Alias("BUSINESS")
    private String business;

    @Alias("DRIVING_VEHIC_TYPE")
    private String drivingVehicType;

    @Alias("CREATE_DATE")
    private String createDate;

    @Alias("UPDATE_DATE")
    private String updateDate;
}
