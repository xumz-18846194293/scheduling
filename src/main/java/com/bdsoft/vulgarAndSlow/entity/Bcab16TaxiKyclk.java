package com.bdsoft.vulgarAndSlow.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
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
 * @since 2023-02-21
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("BCAB16_TAXI_KYCLK")
public class Bcab16TaxiKyclk implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("ID")
    private String id;

    @TableField("CPH")
    private String cph;

    @TableField("RY_MC")
    private String ryMc;

    @TableField("RY_SFZH")
    private String rySfzh;

    @TableField("RY_ZJZH")
    private String ryZjzh;

    @TableField("YH_MC")
    private String yhMc;

    @TableField("YXBZ")
    private String yxbz;

    @TableField("RKSJ")
    private Date rksj;

    @TableField("RKSM")
    private String rksm;

    @TableField("CKSJ")
    private Date cksj;

    @TableField("CKSM")
    private String cksm;

    @TableField("KYK_LX")
    private String kykLx;

    @TableField("KYX_BMS")
    private String kyxBms;

    @TableField("KYX_MCS")
    private String kyxMcs;

    @TableField("ADK_WFXW")
    private String adkWfxw;

    @TableField("CL_ID")
    private String clId;

    @TableField("YH_ID")
    private String yhId;

    @TableField("RY_ID")
    private String ryId;

    @TableField("CREATE_DATE")
    private Date createDate;

    @TableField("UPDATE_DATE")
    private Date updateDate;

    @TableField("CZY")
    private String czy;

    @TableField("TYPE")
    private String type;

    @TableField("CKBS")
    private Integer ckbs;


}
