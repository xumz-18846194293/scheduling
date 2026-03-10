package com.bdsoft.regulatoryAuthority.entity;

import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 市场监管局企业信息
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFZD_JXW_SCJDGLQYDJZCJBXX")
public class ZfzdJxwScjdglqydjzcjbxx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 企业机构id
     */
    @TableId("REG_BUS_ENT_ID")
    private String regBusEntId;

    /**
     * 企业名称
     */
    @TableField("ENT_NAME")
    private String entName;

    /**
     * 统一社会信用代码
     */
    @TableField("UNI_SCID")
    private String uniScid;

    /**
     * 企业注册号
     */
    @TableField("REG_NO")
    private String regNo;

    /**
     * 企业类型
     */
    @TableField("ENT_TYPE")
    private String entType;

    /**
     * 企业状态
     */
    @TableField("ENT_STATE")
    private String entState;

    /**
     * 经营场所
     */
    @TableField("DOM")
    private String dom;

    /**
     * 法定代表人
     */
    @TableField("CORP_RPT")
    private String corpRpt;

    /**
     * 登记机关
     */
    @TableField("REG_ORG")
    private String regOrg;

    /**
     * 注册资本
     */
    @TableField("REG_CAP")
    private String regCap;

    /**
     * 成立日期
     */
    @TableField("EST_DATE")
    private String estDate;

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
     * 经营期限自
     */
    @TableField("OP_FROM")
    private String opFrom;

    /**
     * 经营(驻在)期限至
     */
    @TableField("OP_TO")
    private String opTo;

    /**
     * 经营范围
     */
    @TableField("BUSINESS_SCOPE")
    private String businessScope;

    /**
     * 行业代码
     */
    @TableField("INDUSTRY_CO")
    private String industryCo;

    /**
     * 币种
     */
    @TableField("CAP_CUR")
    private String capCur;

    /**
     * 国籍
     */
    @TableField("COUNTRY")
    private String country;

    /**
     * 国籍
     */
    @TableField("UPDATE_DATE")
    private String updateDate;

}
