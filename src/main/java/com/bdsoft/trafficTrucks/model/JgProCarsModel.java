package com.bdsoft.trafficTrucks.model;

import cn.hutool.core.annotation.Alias;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 交管货车基础信息
 * @author Zhao
 * @create 2022-03-04-14:28
 */
@Getter
@Setter
@ToString
public class JgProCarsModel {

    /**
     * 序号
     */
    @Alias("XH")
    private String id;

    /**
     * 号牌号码
     */
    @Alias("HPHM")
    private String hphm;

    /**
     * 车辆类型
     */
    @Alias("CLLX")
    private String cllx;

    /**
     * 车辆型号
     */
    @Alias("CLXH")
    private String clxh;

    /**
     * 使用性质
     */
    @Alias("SYXZ")
    private String syxz;

    /**
     * 行政区划
     */
    @Alias("XZQH")
    private String xzqh;

    /**
     * 初次初次登记日期
     */
    @Alias("CCDJRQ")
    private String ccdjrq;

    /**
     * 住所详细地址
     */
    @Alias("ZSXXDZ")
    private String zsxxdz;

    /**
     * 总质量
     */
    @Alias("ZZL")
    private String zzl;

    /**
     * 排量
     */
    @Alias("PL")
    private String pl;

    /**
     * 功率
     */
    @Alias("GL")
    private String gl;

    /**
     * 燃料种类
     */
    @Alias("RLZL")
    private String rlzl;

    /**
     * 核定载重量
     */
    @Alias("HDZZL")
    private String hdzzl;

    /**
     * 发证日期
     */
    @Alias("FZRQ")
    private String fzrq;

    /**
     * 所有人
     */
    @Alias("SYR")
    private String syr;

    /**
     * 车外廓长
     */
    @Alias("CWKC")
    private String cwkc;

    @Alias("CWKK")
    private String cwkk;

    @Alias("CWKG")
    private String cwkg;

    @Alias("ZQYZL")
    private String zqyzl;

    @Alias("CLPP1")
    private String clpp1;

    @Alias("HDZK")
    private String hdzk;

    @Alias("CSYS")
    private String csys;

    @Alias("ZJ")
    private String zj;

    @Alias("CLSBDH")
    private String clsbdh;

    @Alias("FDJH")
    private String fdjh;

    @Alias("CCRQ")
    private String ccrq;

    @Alias("YXQZ")
    private String yxqz;

    @Alias("ZT")
    private String zt;
}
