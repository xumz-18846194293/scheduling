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
 * 网约车企业信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-05-17
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ONLINE_CAR_HAILING_ENTERPRISE")
public class OnlineCarHailingEnterprise implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId("ID")
    private String id;

    /**
     * 平台名称
     */
    @TableField("NAME")
    private String name;

    /**
     * 平台简称
     */
    @TableField("SIMPLE_NAME")
    private String simpleName;

    /**
     * 是否已锁定
     */
    @TableField("IS_LOCKED")
    private String isLocked;

    /**
     * 业户许可证号
     */
    @TableField("LICENCE")
    private String licence;

    /**
     * 业户地址（家庭住址）
     */
    @TableField("ADDRESS")
    private String address;

    /**
     * 传真
     */
    @TableField("FAX")
    private String fax;

    /**
     * 邮编
     */
    @TableField("ZIP")
    private String zip;

    /**
     * 法人代表
     */
    @TableField("LEGAL")
    private String legal;

    /**
     * 法人代表身份证件类型
     */
    @TableField("LEGAL_IDCARD_TYPE")
    private String legalIdcardType;

    /**
     * 法人代表身份证件号
     */
    @TableField("LEGAL_IDCARD")
    private String legalIdcard;

    /**
     * 经营负责人
     */
    @TableField("MANAGER")
    private String manager;

    /**
     * 经营负责人电话
     */
    @TableField("MANAGER_PHONE")
    private String managerPhone;

    /**
     * 经营负责人身份证号
     */
    @TableField("MANAGER_IDCARD")
    private String managerIdcard;

    /**
     * 电子邮箱
     */
    @TableField("EMAIL")
    private String email;

    /**
     * 经办人
     */
    @TableField("JB_PERSON")
    private String jbPerson;

    /**
     * 经办人电话
     */
    @TableField("JB_PHONE")
    private String jbPhone;

    /**
     * 经办人手机
     */
    @TableField("JB_MOBILE")
    private String jbMobile;

    /**
     * 办理不需要校验（0：不可以，1：可以）
     */
    @TableField("HANDLE_WITHOUT_VALIDATE")
    private String handleWithoutValidate;

    /**
     * 办公场地（个体注册地址）
     */
    @TableField("OFFICE_ADDR")
    private String officeAddr;

    /**
     * 更新时间
     */
    @TableField("EDIT_TIME")
    private Date editTime;

    /**
     * 本期许可开始日期
     */
    @TableField("START_DATE")
    private Date startDate;

    /**
     * 本期许可结束日期
     */
    @TableField("END_DATE")
    private Date endDate;

    /**
     * 注册资金
     */
    @TableField("REGISTERED_CAPITAL")
    private String registeredCapital;

    /**
     * 组织机构代码
     */
    @TableField("ORGANIZATION_CODE")
    private String organizationCode;

    /**
     * 联系电话
     */
    @TableField("CONTACT_NUMBER")
    private String contactNumber;

    /**
     * 联系人
     */
    @TableField("CONTACT")
    private String contact;

    /**
     * 业户离行日期
     */
    @TableField("LH_DATE")
    private Date lhDate;

    /**
     * 业户离行原因
     */
    @TableField("LH_REASON")
    private String lhReason;

    /**
     * 备注
     */
    @TableField("REMARK")
    private String remark;

    /**
     * 是否备份过（0未备份 1已备份）
     */
    @TableField("IS_BACKUPED")
    private String isBackuped;

    /**
     * 业户管理人员数量
     */
    @TableField("STAFF_NUMBER")
    private String staffNumber;

    /**
     * 行业监管 是否可办理事项(1: 是 0:否)
     */
    @TableField("CAN_HANDLE")
    private String canHandle;

    /**
     * 开户行账号
     */
    @TableField("BANK_ACCOUNT")
    private String bankAccount;

    /**
     * 开户行名称
     */
    @TableField("BANK_NAME")
    private String bankName;

    /**
     * 停业原因
     */
    @TableField("TY_REASON")
    private String tyReason;

    /**
     * 注销时间
     */
    @TableField("ZX_TIME")
    private Date zxTime;

    /**
     * 注销原因
     */
    @TableField("ZX_REASON")
    private String zxReason;

    /**
     * 复业时间
     */
    @TableField("FY_TIME")
    private Date fyTime;

    /**
     * 复业原因
     */
    @TableField("FY_REASON")
    private String fyReason;

    /**
     * 停业起始时间
     */
    @TableField("TY_TIME_START")
    private Date tyTimeStart;

    /**
     * 停业截止时间
     */
    @TableField("TY_TIME_END")
    private Date tyTimeEnd;

    /**
     * 统一社会信用代码
     */
    @TableField("CREDIT_CODE")
    private String creditCode;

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
     * 立户号
     */
    @TableField("LHH")
    private String lhh;

    /**
     * 所属机构
     */
    @TableField("BELONG_ORG")
    private String belongOrg;

    /**
     * 经营状态
     */
    @TableField("STATUS")
    private String status;

    /**
     * 法人代表联系方式
     */
    @TableField("LEGAL_PHONE")
    private String legalPhone;

    /**
     * 经济类型
     */
    @TableField("ECONOMIC_TYPE")
    private String economicType;

    /**
     * 工商执照号（营业执照号）
     */
    @TableField("BUSINESS_LICENSE_NUMBER")
    private String businessLicenseNumber;

    /**
     * 办公场地面积
     */
    @TableField("WORK_AREA")
    private String workArea;

    /**
     * 停车场地面积
     */
    @TableField("PAKING_AREA")
    private String pakingArea;

    /**
     * 培训场地面积
     */
    @TableField("TRAIN_AREA")
    private String trainArea;

    /**
     * 服务器所在地址
     */
    @TableField("SERVER_ADDRESS")
    private String serverAddress;

    /**
     * 服务器物理地址
     */
    @TableField("SERVER_MAC")
    private String serverMac;

    /**
     * 服务器IP
     */
    @TableField("SERVER_IP")
    private String serverIp;

    /**
     * 研发部门人数
     */
    @TableField("DEVEL_PER_NUM")
    private String develPerNum;

    /**
     * 维护部门人数
     */
    @TableField("MAINT_PER_NUM")
    private String maintPerNum;

    /**
     * 支付方式
     */
    @TableField("PAY_TYPE")
    private String payType;

    /**
     * 丢失补办原因
     */
    @TableField("DSBB_REASON")
    private String dsbbReason;

    /**
     * 丢失补办正本（0：不补办正本，1：补办正本）
     */
    @TableField("DSBB_ZB")
    private String dsbbZb;

    /**
     * 丢失补办副本（0：不补办副本，1：补办副本）
     */
    @TableField("DSBB_FB")
    private String dsbbFb;

    /**
     * 服务器个数
     */
    @TableField("SERVER_COUNT")
    private String serverCount;

    /**
     * 办公地址邮编
     */
    @TableField("OFFICE_ZIP")
    private String officeZip;

    /**
     * 服务器来源0：自有，1：租赁
     */
    @TableField("SERVER_SOURCE")
    private String serverSource;

    /**
     * 是否分公司1为是0为否
     */
    @TableField("IS_FGS")
    private String isFgs;

    /**
     * 总公司名称
     */
    @TableField("ZGS_NAME")
    private String zgsName;

    /**
     * 总公司地址
     */
    @TableField("ZGS_ADDRESS")
    private String zgsAddress;

    /**
     * 总公司统一社会信用代码
     */
    @TableField("ZGS_CREDIT_CODE")
    private String zgsCreditCode;

    /**
     * 注册地区属
     */
    @TableField("ADDRESS_AREA")
    private String addressArea;

    /**
     * 办公地区属
     */
    @TableField("OFFICE_ADDR_AREA")
    private String officeAddrArea;

    /**
     * 总公司经营许可证开始时间
     */
    @TableField("ZGS_LICENSE_START_DATE")
    private Date zgsLicenseStartDate;

    /**
     * 总公司经营许可证截止时间
     */
    @TableField("ZGS_LICENSE_END_DATE")
    private Date zgsLicenseEndDate;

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
