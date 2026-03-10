package com.bdsoft.trafficTrucks.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 交管货车基础信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("JG_PRO_CARS")
public class JgProCars implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 序号
     */
    @TableField("ID")
    private String id;

    /**
     * 号牌号码
     */
    @TableField("HPHM")
    private String hphm;

    /**
     * 车辆类型
     */
    @TableField("CLLX")
    private String cllx;

    /**
     * 车辆型号
     */
    @TableField("CLXH")
    private String clxh;

    /**
     * 使用性质
     */
    @TableField("SYXZ")
    private String syxz;

    /**
     * 行政区划
     */
    @TableField("XZQH")
    private String xzqh;

    /**
     * 初次初次登记日期
     */
    @TableField("CCDJRQ")
    private String ccdjrq;

    /**
     * 住所详细地址
     */
    @TableField("ZSXXDZ")
    private String zsxxdz;

    /**
     * 总质量
     */
    @TableField("ZZL")
    private String zzl;

    /**
     * 排量
     */
    @TableField("PL")
    private String pl;

    /**
     * 功率
     */
    @TableField("GL")
    private String gl;

    /**
     * 燃料种类
     */
    @TableField("RLZL")
    private String rlzl;

    /**
     * 核定载重量
     */
    @TableField("HDZZL")
    private String hdzzl;

    /**
     * 发证日期
     */
    @TableField("FZRQ")
    private String fzrq;

    /**
     * 所有人
     */
    @TableField("SYR")
    private String syr;

    /**
     * 车外廓长
     */
    @TableField("CWKC")
    private String cwkc;

    @TableField("CWKK")
    private String cwkk;

    @TableField("CWKG")
    private String cwkg;

    @TableField("ZQYZL")
    private String zqyzl;

    @TableField("CLPP1")
    private String clpp1;

    @TableField("HDZK")
    private String hdzk;

    @TableField("CSYS")
    private String csys;

    @TableField("ZJ")
    private String zj;

    @TableField("CLSBDH")
    private String clsbdh;

    @TableField("FDJH")
    private String fdjh;

    @TableField("CCRQ")
    private String ccrq;

    @TableField("YXQZ")
    private String yxqz;

    @TableField("ZT")
    private String zt;


}
