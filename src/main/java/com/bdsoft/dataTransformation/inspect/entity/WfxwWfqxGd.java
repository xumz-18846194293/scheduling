package com.bdsoft.dataTransformation.inspect.entity;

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
 * @since 2023-02-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("WFXW_WFQX_GD")
public class WfxwWfqxGd implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("POWER_CODE")
    private String powerCode;

    @TableField("POWER_NAME")
    private String powerName;

    @TableField("WFLB")
    private String wflb;

    @TableField("CFLB")
    private String cflb;

    @TableField("POWER_TYPE")
    private String powerType;

    @TableField("CLJZBM")
    private String cljzbm;

    @TableField("WFXW_CODE")
    private String wfxwCode;

    @TableField("HYBK_CODE")
    private String hybkCode;

    @TableField("HYLB_CODE")
    private String hylbCode;

    @TableField("WFQX_CODE")
    private String wfqxCode;

    @TableField("HYBK")
    private String hybk;

    @TableField("HYLB")
    private String hylb;

    @TableField("CFDX")
    private String cfdx;

    @TableField("WFXW")
    private String wfxw;

    @TableField("WFQX")
    private String wfqx;

    @TableField("WFTK")
    private String wftk;

    @TableField("CFTK")
    private String cftk;

    @TableField("FGGD")
    private String fggd;

    @TableField("CLJZ")
    private String cljz;

    @TableField("GRCFSX")
    private String grcfsx;

    @TableField("GRCFXX")
    private String grcfxx;

    @TableField("DWCFSX")
    private String dwcfsx;

    @TableField("DWCFXX")
    private String dwcfxx;

    @TableField("FZRCFSX")
    private String fzrcfsx;

    @TableField("FZRCFXX")
    private String fzrcfxx;

    @TableField("QYCFJESX")
    private String qycfjesx;

    @TableField("QYCFJEXX")
    private String qycfjexx;

    @TableField("SFBHJESX")
    private String sfbhjesx;

    @TableField("SFBHJEXX")
    private String sfbhjexx;

    @TableField("WFXWFL")
    private String wfxwfl;

    @TableField("CFGSQX")
    private String cfgsqx;

    @TableField("KYSQSDGSQ")
    private String kysqsdgsq;

    @TableField("EWBC")
    private String ewbc;

    @TableField("SFCFGR")
    private String sfcfgr;

    @TableField("SFCFQY")
    private String sfcfqy;

    /**
     * 违反所用法律法规
     */
    @TableField("WFSYFLFG")
    private String wfsyflfg;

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
     * 处罚所用法律法规
     */
    @TableField("CFSYFLFG")
    private String cfsyflfg;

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

    @TableField("JYM")
    private String jym;


}
