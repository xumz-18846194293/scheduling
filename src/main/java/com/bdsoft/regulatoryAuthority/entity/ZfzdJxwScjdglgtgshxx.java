package com.bdsoft.regulatoryAuthority.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * <p>
 * 市场监管局人员
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFZD_JXW_SCJDGLGTGSHXX")
public class ZfzdJxwScjdglgtgshxx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 字号名称
     */
    @TableField("INDI_NAME")
    private String indiName;

    /**
     * 注册号
     */
    @TableField("REG_NO")
    private String regNo;

    /**
     * 个体统一社会信用代码
     */
    @TableField("UNI_SCID")
    private String uniScid;

    /**
     * 个体类型
     */
    @TableField("INDI_TYPE")
    private String indiType;

    /**
     * 经营场所
     */
    @TableField("OP_LOC")
    private String opLoc;

    /**
     * 经营范围
     */
    @TableField("BUSINESS_SCOPE")
    private String businessScope;

    /**
     * 经营者姓名
     */
    @TableField("OPER")
    private String oper;

    /**
     * 成立日期
     */
    @TableField("EST_DATE")
    private String estDate;

    /**
     * 登记机关
     */
    @TableField("REG_ORG")
    private String regOrg;

    /**
     * 核准日期
     */
    @TableField("APPROVE_DATE")
    private String approveDate;

    /**
     * 注销日期
     */
    @TableField("CANCEL_DATE")
    private String cancelDate;

    /**
     * 吊销日期
     */
    @TableField("REVOKE_DATE")
    private String revokeDate;

    /**
     * 个体户状态
     */
    @TableField("INDIVI_STATE")
    private String indiviState;

    /**
     * 个体工商基本ID
     */
    @TableId("REG_INDIV_BASE_ID")
    private String regIndivBaseId;

    /**
     * 行业代码
     */
    @TableField("INDUSTRY_CO")
    private String industryCo;

    /**
     * 操作时间
     */
    @TableField("OPERATION_DATE")
    private String operationDate;

    @TableField("EXCHANGETIME")
    private String exchangetime;


}
