package com.bdsoft.dataTransformation.punish.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 违法行为违法情形表-网约车系统
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-12-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("WFXW_WFQX_WYC")
public class WfxwWfqxWyc implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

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
     * 主体
     */
    @TableField("ZT")
    private String zt;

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
     * 职权编码
     */
    @TableField("POWERS_NUM")
    private String powersNum;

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
     * 违章情形
     */
    @TableField("WFQX")
    private String wfqx;

    /**
     * 裁量基准
     */
    @TableField("CLJZ")
    private String cljz;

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
     * 是否包含处罚金额上限
     */
    @TableField("SFBHCFJESX")
    private String sfbhcfjesx;

    /**
     * 是否包含处罚金额下限
     */
    @TableField("SFBHCFJEXX")
    private String sfbhcfjexx;

    /**
     * 主要适用法律法规
     */
    @TableField("ZYSYFLFG")
    private String zysyflfg;

    /**
     * 主要违法条
     */
    @TableField("ZYWFT")
    private String zywft;

    /**
     * 主要违法款
     */
    @TableField("ZTWFK")
    private String ztwfk;

    /**
     * 主要违法项
     */
    @TableField("ZYWFX")
    private String zywfx;

    /**
     * 主要处罚条
     */
    @TableField("ZYCFT")
    private String zycft;

    /**
     * 主要处罚款
     */
    @TableField("ZYCFK")
    private String zycfk;

    /**
     * 主要处罚项
     */
    @TableField("ZYCFX")
    private String zycfx;

    /**
     * 其他适用法律法规
     */
    @TableField("QTSYFLFG")
    private String qtsyflfg;

    /**
     * 其他违法条
     */
    @TableField("QTWFT")
    private String qtwft;

    /**
     * 其他违法款
     */
    @TableField("QTWFK")
    private String qtwfk;

    /**
     * 其他违法项
     */
    @TableField("QTWFX")
    private String qtwfx;

    /**
     * 其他处罚条
     */
    @TableField("QTCFT")
    private String qtcft;

    /**
     * 其他处罚款
     */
    @TableField("QTCFK")
    private String qtcfk;

    /**
     * 其他处罚项
     */
    @TableField("QTCFX")
    private String qtcfx;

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
     * 裁量基准编码
     */
    @TableField("CLJZBM")
    private String cljzbm;

    /**
     * 违法行为分类
     */
    @TableField("WFXWFL")
    private String wfxwfl;

    /**
     * 校验码
     */
    @TableField("CHECK_CODE")
    private String checkCode;

    /**
     * 职权描述
     */
    @TableField("POWER_NAME")
    private String powerName;


}
