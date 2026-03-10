package com.bdsoft.dataToGxsjsj.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;

/**
 * 企业基本信息表
 */
@Data
@TableName("ARCHIVE_ENTERPRISE_BASE")
public class ArchiveEnterpriseBase implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 企业名称
     */
    private String name;

    /**
     * 企业统一信用代码
     */
    @TableField("CREDIT_CODE")
    private String creditCode;

    /**
     * 法人
     */
    @TableField("LEGAL_PERSON")
    private String legalPerson;

    /**
     * 注册机构
     */
    @TableField("REGIST_ORG")
    private String registOrg;

    /**
     * 成立日期
     */
    @TableField("ESTABLISH_DATE")
    private String establishDate;

    /**
     * 经营状态
     */
    @TableField("BUSINESS_STATUS")
    private String businessStatus;

    /**
     * 经营范围
     */
    @TableField("BUSINESS_CONTENT")
    private String businessContent;

    /**
     * 所属行业
     */
    private String industry;

    /**
     * 注册地址
     */
    @TableField("REGIST_ADDRESS")
    private String registAddress;

    /**
     * 经营地址
     */
    @TableField("BUSINESS_ADDRESS")
    private String businessAddress;

    /**
     * 经营有效日期
     */
    @TableField("EXPIRATION_DATE")
    private String expirationDate;

    /**
     * 法人电话
     */
    @TableField("LEGAL_PERSON_PHONE")
    private String legalPersonPhone;
}