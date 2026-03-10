package com.bdsoft.onlineCarHailing.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 网约车企业信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-05-17
 */
@Data
public class OnlineCarHailingEnterpriseModel implements Serializable {


    /**
     * ID
     */
    @Alias("ID")
    private String id;

    /**
     * 平台名称
     */
    @Alias("NAME")
    private String name;

    /**
     * 平台简称
     */
    @Alias("SIMPLE_NAME")
    private String simpleName;

    /**
     * 是否已锁定
     */
    @Alias("IS_LOCKED")
    private String isLocked;

    /**
     * 业户许可证号
     */
    @Alias("LICENCE")
    private String licence;

    /**
     * 业户地址（家庭住址）
     */
    @Alias("ADDRESS")
    private String address;

    /**
     * 传真
     */
    @Alias("FAX")
    private String fax;

    /**
     * 邮编
     */
    @Alias("ZIP")
    private String zip;

    /**
     * 法人代表
     */
    @Alias("LEGAL")
    private String legal;

    /**
     * 法人代表身份证件类型
     */
    @Alias("LEGAL_IDCARD_TYPE")
    private String legalIdcardType;

    /**
     * 法人代表身份证件号
     */
    @Alias("LEGAL_IDCARD")
    private String legalIdcard;

    /**
     * 经营负责人
     */
    @Alias("MANAGER")
    private String manager;

    /**
     * 经营负责人电话
     */
    @Alias("MANAGER_PHONE")
    private String managerPhone;

    /**
     * 经营负责人身份证号
     */
    @Alias("MANAGER_IDCARD")
    private String managerIdcard;

    /**
     * 电子邮箱
     */
    @Alias("EMAIL")
    private String email;

    /**
     * 经办人
     */
    @Alias("JB_PERSON")
    private String jbPerson;

    /**
     * 经办人电话
     */
    @Alias("JB_PHONE")
    private String jbPhone;

    /**
     * 经办人手机
     */
    @Alias("JB_MOBILE")
    private String jbMobile;

    /**
     * 办理不需要校验（0：不可以，1：可以）
     */
    @Alias("HANDLE_WITHOUT_VALIDATE")
    private String handleWithoutValidate;

    /**
     * 办公场地（个体注册地址）
     */
    @Alias("OFFICE_ADDR")
    private String officeAddr;

    /**
     * 更新时间
     */
    @Alias("EDIT_TIME")
    private String editTime;

    /**
     * 本期许可开始日期
     */
    @Alias("START_DATE")
    private String startDate;

    /**
     * 本期许可结束日期
     */
    @Alias("END_DATE")
    private String endDate;

    /**
     * 注册资金
     */
    @Alias("REGISTERED_CAPITAL")
    private String registeredCapital;

    /**
     * 组织机构代码
     */
    @Alias("ORGANIZATION_CODE")
    private String organizationCode;

    /**
     * 联系电话
     */
    @Alias("CONTACT_NUMBER")
    private String contactNumber;

    /**
     * 联系人
     */
    @Alias("CONTACT")
    private String contact;

    /**
     * 业户离行日期
     */
    @Alias("LH_DATE")
    private String lhDate;

    /**
     * 业户离行原因
     */
    @Alias("LH_REASON")
    private String lhReason;

    /**
     * 备注
     */
    @Alias("REMARK")
    private String remark;

    /**
     * 是否备份过（0未备份 1已备份）
     */
    @Alias("IS_BACKUPED")
    private String isBackuped;

    /**
     * 业户管理人员数量
     */
    @Alias("STAFF_NUMBER")
    private String staffNumber;

    /**
     * 行业监管 是否可办理事项(1: 是 0:否)
     */
    @Alias("CAN_HANDLE")
    private String canHandle;

    /**
     * 开户行账号
     */
    @Alias("BANK_ACCOUNT")
    private String bankAccount;

    /**
     * 开户行名称
     */
    @Alias("BANK_NAME")
    private String bankName;

    /**
     * 停业原因
     */
    @Alias("TY_REASON")
    private String tyReason;

    /**
     * 注销时间
     */
    @Alias("ZX_TIME")
    private String zxTime;

    /**
     * 注销原因
     */
    @Alias("ZX_REASON")
    private String zxReason;

    /**
     * 复业时间
     */
    @Alias("FY_TIME")
    private String fyTime;

    /**
     * 复业原因
     */
    @Alias("FY_REASON")
    private String fyReason;

    /**
     * 停业起始时间
     */
    @Alias("TY_TIME_START")
    private String tyTimeStart;

    /**
     * 停业截止时间
     */
    @Alias("TY_TIME_END")
    private String tyTimeEnd;

    /**
     * 统一社会信用代码
     */
    @Alias("CREDIT_CODE")
    private String creditCode;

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
     * 立户号
     */
    @Alias("LHH")
    private String lhh;

    /**
     * 所属机构
     */
    @Alias("BELONG_ORG")
    private String belongOrg;

    /**
     * 经营状态
     */
    @Alias("STATUS")
    private String status;

    /**
     * 法人代表联系方式
     */
    @Alias("LEGAL_PHONE")
    private String legalPhone;

    /**
     * 经济类型
     */
    @Alias("ECONOMIC_TYPE")
    private String economicType;

    /**
     * 工商执照号（营业执照号）
     */
    @Alias("BUSINESS_LICENSE_NUMBER")
    private String businessLicenseNumber;

    /**
     * 办公场地面积
     */
    @Alias("WORK_AREA")
    private String workArea;

    /**
     * 停车场地面积
     */
    @Alias("PAKING_AREA")
    private String pakingArea;

    /**
     * 培训场地面积
     */
    @Alias("TRAIN_AREA")
    private String trainArea;

    /**
     * 服务器所在地址
     */
    @Alias("SERVER_ADDRESS")
    private String serverAddress;

    /**
     * 服务器物理地址
     */
    @Alias("SERVER_MAC")
    private String serverMac;

    /**
     * 服务器IP
     */
    @Alias("SERVER_IP")
    private String serverIp;

    /**
     * 研发部门人数
     */
    @Alias("DEVEL_PER_NUM")
    private String develPerNum;

    /**
     * 维护部门人数
     */
    @Alias("MAINT_PER_NUM")
    private String maintPerNum;

    /**
     * 支付方式
     */
    @Alias("PAY_TYPE")
    private String payType;

    /**
     * 丢失补办原因
     */
    @Alias("DSBB_REASON")
    private String dsbbReason;

    /**
     * 丢失补办正本（0：不补办正本，1：补办正本）
     */
    @Alias("DSBB_ZB")
    private String dsbbZb;

    /**
     * 丢失补办副本（0：不补办副本，1：补办副本）
     */
    @Alias("DSBB_FB")
    private String dsbbFb;

    /**
     * 服务器个数
     */
    @Alias("SERVER_COUNT")
    private String serverCount;

    /**
     * 办公地址邮编
     */
    @Alias("OFFICE_ZIP")
    private String officeZip;

    /**
     * 服务器来源0：自有，1：租赁
     */
    @Alias("SERVER_SOURCE")
    private String serverSource;

    /**
     * 是否分公司1为是0为否
     */
    @Alias("IS_FGS")
    private String isFgs;

    /**
     * 总公司名称
     */
    @Alias("ZGS_NAME")
    private String zgsName;

    /**
     * 总公司地址
     */
    @Alias("ZGS_ADDRESS")
    private String zgsAddress;

    /**
     * 总公司统一社会信用代码
     */
    @Alias("ZGS_CREDIT_CODE")
    private String zgsCreditCode;

    /**
     * 注册地区属
     */
    @Alias("ADDRESS_AREA")
    private String addressArea;

    /**
     * 办公地区属
     */
    @Alias("OFFICE_ADDR_AREA")
    private String officeAddrArea;

    /**
     * 总公司经营许可证开始时间
     */
    @Alias("ZGS_LICENSE_START_DATE")
    private String zgsLicenseStartDate;

    /**
     * 总公司经营许可证截止时间
     */
    @Alias("ZGS_LICENSE_END_DATE")
    private String zgsLicenseEndDate;

    @Alias("CREATE_DATE")
    private String createDate;

    @Alias("UPDATE_DATE")
    private String updateDate;


}
