package com.bdsoft.onlineCarHailing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 网约车驾驶人信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-05-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ONLINE_CAR_HAILING_PEOPLE")
public class OnlineCarHailingPeople implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 身份证号
     */
    @TableField("ID_CARD")
    private String idCard;

    /**
     * 姓名
     */
    @TableField("NAME")
    private String name;

    /**
     * 出生日期
     */
    @TableField("BIRTHDAY")
    private Date birthday;

    /**
     * 性别
     */
    @TableField("SEX")
    private String sex;

    /**
     * 民族（数据字典）
     */
    @TableField("NATION")
    private String nation;

    /**
     * 所属机构（居住地）
     */
    @TableField("RESIDENT_BELONG_ORG")
    private String residentBelongOrg;

    /**
     * 所属机构（家庭）
     */
    @TableField("FAMILY_BELONG_ORG")
    private String familyBelongOrg;

    /**
     * 所属机构（行政）
     */
    @TableField("CIVIL_BELONG_ORG")
    private String civilBelongOrg;

    /**
     * 学历（数据字典）
     */
    @TableField("XUELI")
    private String xueli;

    /**
     * 驾驶证号
     */
    @TableField("DRIVER_LICENSE_NO")
    private String driverLicenseNo;

    /**
     * 驾驶证初领时间
     */
    @TableField("DRIVER_LICENSE_TIME")
    private Date driverLicenseTime;

    /**
     * 准驾车型（数据字典，多个车型通过","做分隔
     */
    @TableField("QUASI_DRIVING")
    private String quasiDriving;

    /**
     * 现住址（联系地址）
     */
    @TableField("CURRENT_ADD")
    private String currentAdd;

    /**
     * 家庭地址
     */
    @TableField("FAMILY_ADDR")
    private String familyAddr;

    /**
     * 联系电话
     */
    @TableField("PHONE")
    private String phone;

    /**
     * 联系手机
     */
    @TableField("MOBILE")
    private String mobile;

    /**
     * 合同类型（1劳动合同 2协议）
     */
    @TableField("CONTRACT_TYPE")
    private String contractType;

    /**
     * 合同签订日期（暂时无用，来源于巡游车表，字段先不删，实体中属性已经删除）
     */
    @TableField("CONTRACT_AWARD_TIME")
    private Date contractAwardTime;

    /**
     * 合同到期日期（暂时无用，来源于巡游车表，字段先不删，实体中属性已经删除）
     */
    @TableField("CONTRACT_INSURE_TIME")
    private Date contractInsureTime;

    /**
     * 初次上岗日期
     */
    @TableField("FIRST_TIME")
    private Date firstTime;

    /**
     * 本次上岗合同开始日期（暂时无用，被BASIC_WYCPLATSTAFF_RELATION中字段替代，字段先不删，实体中属性已经删除）
     */
    @TableField("BEGIN_TIME")
    private Date beginTime;

    /**
     * 本次上岗合同结束日期（暂时无用，被BASIC_WYCPLATSTAFF_RELATION中字段替代，字段先不删，实体中属性已经删除）
     */
    @TableField("END_TIME")
    private Date endTime;

    /**
     * 本次离岗原因
     */
    @TableField("DEVIATE_REASON")
    private String deviateReason;

    /**
     * 本次离岗日期
     */
    @TableField("DEVIATE_TIME")
    private Date deviateTime;

    /**
     * 准驾证号
     */
    @TableField("LICENSE_NO")
    private String licenseNo;

    /**
     * 政治面貌
     */
    @TableField("POLITICAL")
    private String political;

    /**
     * 是否已锁定（0：未锁定，1：已锁定）
     */
    @TableField("IS_LOCKED")
    private String isLocked;

    /**
     * 人员状态（0：未上岗，1：在岗，2：离岗）
     */
    @TableField("STATUS")
    private String status;

    /**
     * 初领从业资格证日期
     */
    @TableField("CLCYZGZ_TIME")
    private Date clcyzgzTime;

    /**
     * 岗前考试合格开始时间
     */
    @TableField("EXAM_PASS_START_TIME")
    private Date examPassStartTime;

    /**
     * 岗前考试合格结束时间
     */
    @TableField("EXAM_PASS_END_TIME")
    private Date examPassEndTime;

    /**
     * 额外的增加时间
     */
    @TableField("ADDOTHERTIME")
    private Date addothertime;

    /**
     * 额外的编辑时间
     */
    @TableField("EDITOTHERTIME")
    private Date editothertime;

    /**
     * 车辆
     */
    @TableField("BASIC_WYCVEHICLE_ID")
    private String basicWycvehicleId;

    /**
     * 平台公司
     */
    @TableField("BASIC_WYCPLAT_ID")
    private String basicWycplatId;

    /**
     * 创建时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;

    /**
     * 更新时间
     */
    @TableField("UPDATE_TIME")
    private Date updateTime;

    /**
     * 证件类型
     */
    @TableField("CERT_TYPE")
    private String certType;

    /**
     * 考试表人员ID
     */
    @TableField("PSN")
    private String psn;

    /**
     * 是否备份过（0未备份 1已备份），与考试中心数据对接用
     */
    @TableField("IS_BACKUPED")
    private String isBackuped;

    /**
     * 驾驶证档案编号
     */
    @TableField("DRIVER_LICENSE_FILE_NO")
    private String driverLicenseFileNo;

    /**
     * 资格证状态0：无效1：有效
     */
    @TableField("CERTIFICATE_STATUS")
    private String certificateStatus;

    /**
     * 资格证编号
     */
    @TableField("CERTIFICATE_NO")
    private String certificateNo;

    /**
     * 户口类型1农业2非农业
     */
    @TableField("ACCOUNT_TYPE")
    private String accountType;

    @TableField("CREATE_DATE")
    private Date createDate;

    @TableField("UPDATE_DATE")
    private Date updateDate;

    /**
     * 入库时间
     */
    @TableField("WAREHOUSING_TIME")
    private Date warehousingTime;

}
