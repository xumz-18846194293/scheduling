package com.bdsoft.onlineCarHailing.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 网约车驾驶人信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-05-17
 */
@Data
public class OnlineCarHailingPeopleModel implements Serializable {


    /**
     * 主键
     */
    @Alias("ID")
    private String id;

    /**
     * 身份证号
     */
    @Alias("ID_CARD")
    private String idCard;

    /**
     * 姓名
     */
    @Alias("NAME")
    private String name;

    /**
     * 出生日期
     */
    @Alias("BIRTHDAY")
    private String birthday;

    /**
     * 性别
     */
    @Alias("SEX")
    private String sex;

    /**
     * 民族（数据字典）
     */
    @Alias("NATION")
    private String nation;

    /**
     * 所属机构（居住地）
     */
    @Alias("RESIDENT_BELONG_ORG")
    private String residentBelongOrg;

    /**
     * 所属机构（家庭）
     */
    @Alias("FAMILY_BELONG_ORG")
    private String familyBelongOrg;

    /**
     * 所属机构（行政）
     */
    @Alias("CIVIL_BELONG_ORG")
    private String civilBelongOrg;

    /**
     * 学历（数据字典）
     */
    @Alias("XUELI")
    private String xueli;

    /**
     * 驾驶证号
     */
    @Alias("DRIVER_LICENSE_NO")
    private String driverLicenseNo;

    /**
     * 驾驶证初领时间
     */
    @Alias("DRIVER_LICENSE_TIME")
    private String driverLicenseTime;

    /**
     * 准驾车型（数据字典，多个车型通过","做分隔
     */
    @Alias("QUASI_DRIVING")
    private String quasiDriving;

    /**
     * 现住址（联系地址）
     */
    @Alias("CURRENT_ADD")
    private String currentAdd;

    /**
     * 家庭地址
     */
    @Alias("FAMILY_ADDR")
    private String familyAddr;

    /**
     * 联系电话
     */
    @Alias("PHONE")
    private String phone;

    /**
     * 联系手机
     */
    @Alias("MOBILE")
    private String mobile;

    /**
     * 合同类型（1劳动合同 2协议）
     */
    @Alias("CONTRACT_TYPE")
    private String contractType;

    /**
     * 合同签订日期（暂时无用，来源于巡游车表，字段先不删，实体中属性已经删除）
     */
    @Alias("CONTRACT_AWARD_TIME")
    private String contractAwardTime;

    /**
     * 合同到期日期（暂时无用，来源于巡游车表，字段先不删，实体中属性已经删除）
     */
    @Alias("CONTRACT_INSURE_TIME")
    private String contractInsureTime;

    /**
     * 初次上岗日期
     */
    @Alias("FIRST_TIME")
    private String firstTime;

    /**
     * 本次上岗合同开始日期（暂时无用，被BASIC_WYCPLATSTAFF_RELATION中字段替代，字段先不删，实体中属性已经删除）
     */
    @Alias("BEGIN_TIME")
    private String beginTime;

    /**
     * 本次上岗合同结束日期（暂时无用，被BASIC_WYCPLATSTAFF_RELATION中字段替代，字段先不删，实体中属性已经删除）
     */
    @Alias("END_TIME")
    private String endTime;

    /**
     * 本次离岗原因
     */
    @Alias("DEVIATE_REASON")
    private String deviateReason;

    /**
     * 本次离岗日期
     */
    @Alias("DEVIATE_TIME")
    private String deviateTime;

    /**
     * 准驾证号
     */
    @Alias("LICENSE_NO")
    private String licenseNo;

    /**
     * 政治面貌
     */
    @Alias("POLITICAL")
    private String political;

    /**
     * 是否已锁定（0：未锁定，1：已锁定）
     */
    @Alias("IS_LOCKED")
    private String isLocked;

    /**
     * 人员状态（0：未上岗，1：在岗，2：离岗）
     */
    @Alias("STATUS")
    private String status;

    /**
     * 初领从业资格证日期
     */
    @Alias("CLCYZGZ_TIME")
    private String clcyzgzTime;

    /**
     * 岗前考试合格开始时间
     */
    @Alias("EXAM_PASS_START_TIME")
    private String examPassStartTime;

    /**
     * 岗前考试合格结束时间
     */
    @Alias("EXAM_PASS_END_TIME")
    private String examPassEndTime;

    /**
     * 额外的增加时间
     */
    @Alias("ADDOTHERTIME")
    private String addothertime;

    /**
     * 额外的编辑时间
     */
    @Alias("EDITOTHERTIME")
    private String editothertime;

    /**
     * 车辆
     */
    @Alias("BASIC_WYCVEHICLE_ID")
    private String basicWycvehicleId;

    /**
     * 平台公司
     */
    @Alias("BASIC_WYCPLAT_ID")
    private String basicWycplatId;

    /**
     * 创建时间
     */
    @Alias("CREATE_TIME")
    private String createTime;

    /**
     * 更新时间
     */
    @Alias("UPDATE_TIME")
    private String updateTime;

    /**
     * 证件类型
     */
    @Alias("CERT_TYPE")
    private String certType;

    /**
     * 考试表人员ID
     */
    @Alias("PSN")
    private String psn;

    /**
     * 是否备份过（0未备份 1已备份），与考试中心数据对接用
     */
    @Alias("IS_BACKUPED")
    private String isBackuped;

    /**
     * 驾驶证档案编号
     */
    @Alias("DRIVER_LICENSE_FILE_NO")
    private String driverLicenseFileNo;

    /**
     * 资格证状态0：无效1：有效
     */
    @Alias("CERTIFICATE_STATUS")
    private String certificateStatus;

    /**
     * 资格证编号
     */
    @Alias("CERTIFICATE_NO")
    private String certificateNo;

    /**
     * 户口类型1农业2非农业
     */
    @Alias("ACCOUNT_TYPE")
    private String accountType;

    @Alias("CREATE_DATE")
    private String createDate;

    @Alias("UPDATE_DATE")
    private String updateDate;


}
