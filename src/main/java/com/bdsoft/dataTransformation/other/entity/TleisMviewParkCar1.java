package com.bdsoft.dataTransformation.other.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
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
@TableName("TLEIS_MVIEW_PARK_CAR1")
public class TleisMviewParkCar1 implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ZKCBH")
    private String zkcbh;

    @TableField("TCCID")
    private String tccid;

    @TableField("JCBH")
    private String jcbh;

    @TableField("TCCMC")
    private String tccmc;

    @TableField("FDJH")
    private String fdjh;

    @TableField("CJH")
    private String cjh;

    @TableField("CCXZ")
    private String ccxz;

    @TableField("RKSJ")
    private String rksj;

    @TableField("CKSJ")
    private String cksj;

    @TableField("JTSJ")
    private String jtsj;

    @TableField("YSSJ")
    private String yssj;

    @TableField("CLZK")
    private String clzk;

    @TableField("CX")
    private String cx;

    @TableField("CLZT")
    private Integer clzt;

    @TableField("ZFDDBH")
    private String zfddbh;

    @TableField("CSZS")
    private String cszs;

    @TableField("CLPH")
    private String clph;

    @TableField("CZ")
    private String cz;

    @TableField("DSR")
    private String dsr;

    @TableField("DWMC")
    private String dwmc;

    @TableField("SFZK")
    private Integer sfzk;

    @TableField("ZKLB")
    private String zklb;

    @TableField("LBNR")
    private String lbnr;

    @TableField("JDSSJ")
    private String jdssj;

    @TableField("FCLX")
    private String fclx;

    @TableField("TBZT")
    private String tbzt;

    @TableField("TBSJ")
    private String tbsj;


}
