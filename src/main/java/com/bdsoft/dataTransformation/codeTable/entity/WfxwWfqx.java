package com.bdsoft.dataTransformation.codeTable.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("WFXW_WFQX")
public class WfxwWfqx implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 职权类型
     */
    @TableField("POWER_TYPE")
    private String powerType;

    /**
     * 职权编码
     */
    @TableField("POWER_CODE")
    private String powerCode;

    /**
     * 职权名称
     */
    @TableField("POWER_NAME")
    private String powerName;

    /**
     * 行业板块编码
     */
    @TableField("HYBK_CODE")
    private String hybkCode;

    /**
     * 行业板块
     */
    @TableField("HYBK")
    private String hybk;

    /**
     * 行业类别
     */
    @TableField("HYLB_CODE")
    private String hylbCode;

    /**
     * 行业
     */
    @TableField("HYLB")
    private String hylb;

    /**
     * 处罚对象
     */
    @TableField("CFDX")
    private String cfdx;

    /**
     * 裁量基准编码
     */
    @TableField("CLJZBM")
    private String cljzbm;

    /**
     * 裁量基准
     */
    @TableField("CLJZ")
    private String cljz;

    /**
     * 违法行为编码
     */
    @TableField("WFXW_CODE")
    private String wfxwCode;

    /**
     * 违法情形编码
     */
    @TableField("WFQX_CODE")
    private String wfqxCode;

    /**
     * 违法行为
     */
    @TableField("WFXW")
    private String wfxw;

    /**
     * 违法情形
     */
    @TableField("WFQX")
    private String wfqx;

    /**
     * 法规规定
     */
    @TableField("FGGD")
    private String fggd;

    /**
     * 违法条款
     */
    @TableField("WFTK")
    private String wftk;

    /**
     * 处罚条款
     */
    @TableField("CFTK")
    private String cftk;

    /**
     * 违反条
     */
    @TableField("WFT")
    private String wft;

    /**
     * 违反款
     */
    @TableField("WFK")
    private String wfk;

    /**
     * 违反项
     */
    @TableField("WFX")
    private String wfx;

    /**
     * 处罚条
     */
    @TableField("CFT")
    private String cft;

    /**
     * 处罚款
     */
    @TableField("CFK")
    private String cfk;

    /**
     * 处罚项
     */
    @TableField("CFX")
    private String cfx;

    /**
     * 适用法律法规
     */
    @TableField("SYFLFG")
    private String syflfg;

    /**
     * 违反所用法律法规
     */
    @TableField("WFSYFLFG")
    private String wfsyflfg;

    /**
     * 处罚所用法律法规
     */
    @TableField("CFSYFLFG")
    private String cfsyflfg;

    /**
     * 是否处罚个人
     */
    @TableField("SFCFGR")
    private String sfcfgr;

    /**
     * 是否处罚企业
     */
    @TableField("SFCFQY")
    private String sfcfqy;

    /**
     * 个人处罚上限
     */
    @TableField("GRCFSX")
    private String grcfsx;

    /**
     * 个人处罚下限
     */
    @TableField("GRCFXX")
    private String grcfxx;

    /**
     * 企业处罚金额上限
     */
    @TableField("QYCFJESX")
    private String qycfjesx;

    /**
     * 企业处罚金额下限
     */
    @TableField("QYCFJEXX")
    private String qycfjexx;

    /**
     * 是否包含金额上限
     */
    @TableField("QYSFBHJESX")
    private String qysfbhjesx;

    /**
     * 是否包含金额下限
     */
    @TableField("QYSFBHJEXX")
    private String qysfbhjexx;

    /**
     * 违法行为分类
     */
    @TableField("WFXWFL")
    private String wfxwfl;

    /**
     * 处罚公示期限
     */
    @TableField("CFGSQX")
    private String cfgsqx;

    /**
     * 可依申请缩短公示期
     */
    @TableField("KYSQSDGSQ")
    private String kysqsdgsq;

    /**
     * 校验码
     */
    @TableField("JYM")
    private String jym;

    /**
     * 额外补充
     */
    @TableField("EWBC")
    private BigDecimal ewbc;

    /**
     * 处罚金额上限
     */
    @TableField("CFJESX")
    private String cfjesx;

    /**
     * 处罚金额下限
     */
    @TableField("CFJEXX")
    private String cfjexx;
    /**
     * 处罚金额下限
     */
    @TableField("GRSFBHJESX")
    private String grsfbhjesx;
    /**
     * 处罚金额下限
     */
    @TableField("GRSFBHJEXX")
    private String grsfbhjexx;

}
