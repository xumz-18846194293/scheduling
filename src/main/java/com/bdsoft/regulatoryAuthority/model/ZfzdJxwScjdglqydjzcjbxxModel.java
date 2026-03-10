package com.bdsoft.regulatoryAuthority.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import java.util.Date;


/**
 * <p>
 * 市场监管局商户数据model类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-15
 */
@Data
public class ZfzdJxwScjdglqydjzcjbxxModel {


    /**
     * 企业机构id
     */
    @Alias("REG_BUS_ENT_ID")
    private String regBusEntId;

    /**
     * 企业名称
     */
    @Alias("ENT_NAME")
    private String entName;

    /**
     * 统一社会信用代码
     */
    @Alias("UNI_SCID")
    private String uniScid;

    /**
     * 企业注册号
     */
    @Alias("REG_NO")
    private String regNo;

    /**
     * 企业类型
     */
    @Alias("ENT_TYPE")
    private String entType;

    /**
     * 企业状态
     */
    @Alias("ENT_STATE")
    private String entState;

    /**
     * 经营场所
     */
    @Alias("DOM")
    private String dom;

    /**
     * 法定代表人
     */
    @Alias("CORP_RPT")
    private String corpRpt;

    /**
     * 登记机关
     */
    @Alias("REG_ORG")
    private String regOrg;

    /**
     * 注册资本
     */
    @Alias("REG_CAP")
    private String regCap;

    /**
     * 成立日期
     */
    @Alias("EST_DATE")
    private String estDate;

    /**
     * 核准日期
     */
    @Alias("APPROVE_DATE")
    private String approveDate;

    /**
     * 注销日期
     */
    @Alias("CANCEL_DATE")
    private String cancelDate;

    /**
     * 吊销日期
     */
    @Alias("REVOKE_DATE")
    private String revokeDate;

    /**
     * 经营期限自
     */
    @Alias("OP_FROM")
    private String opFrom;

    /**
     * 经营(驻在)期限至
     */
    @Alias("OP_TO")
    private String opTo;

    /**
     * 经营范围
     */
    @Alias("BUSINESS_SCOPE")
    private String businessScope;

    /**
     * 行业代码
     */
    @Alias("INDUSTRY_CO")
    private String industryCo;

    /**
     * 币种
     */
    @Alias("CAP_CUR")
    private String capCur;

    /**
     * 国籍
     */
    @Alias("COUNTRY")
    private String country;

    /**
     * 国籍
     */
    @Alias("UPDATE_DATE")
    private String updateDate;



}
