package com.bdsoft.regulatoryAuthority.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * 市场监管局人员Model类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-04
 */
@Data
public class ZfzdJxwScjdglgtgshxxModel {

    /**
     * 字号名称
     */
    @Alias("INDI_NAME")
    private String indiName;

    /**
     * 注册号
     */
    @Alias("REG_NO")
    private String regNo;

    /**
     * 个体统一社会信用代码
     */
    @Alias("UNI_SCID")
    private String uniScid;

    /**
     * 个体类型
     */
    @Alias("INDI_TYPE")
    private String indiType;

    /**
     * 经营场所
     */
    @Alias("OP_LOC")
    private String opLoc;

    /**
     * 经营范围
     */
    @Alias("BUSINESS_SCOPE")
    private String businessScope;

    /**
     * 经营者姓名
     */
    @Alias("OPER")
    private String oper;

    /**
     * 成立日期
     */
    @Alias("EST_DATE")
    private String estDate;

    /**
     * 登记机关
     */
    @Alias("REG_ORG")
    private String regOrg;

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
     * 个体户状态
     */
    @Alias("INDIVI_STATE")
    private String indiviState;

    /**
     * 个体工商基本ID
     */
    @Alias("REG_INDIV_BASE_ID")
    private String regIndivBaseId;

    /**
     * 行业代码
     */
    @Alias("INDUSTRY_CO")
    private String industryCo;

    /**
     * 操作时间
     */
    @Alias("OPERATION_DATE")
    private String operationDate;

    @Alias("EXCHANGETIME")
    private String exchangetime;


}
