package com.bdsoft.longDistanceCar.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

/**
 * 描述
 *
 * @author aa
 * @version 1.0
 * @date 2022/04/13 11:22:17
 */
@Data
public class LongdistanceCarModel {

    /**
     * id
     */
    @Alias("ID")
    private String id;

    /**
     * 车次
     */
    @Alias("SCHID")
    private String schid;

    /**
     * 发车日期
     */
    @Alias("DRVDATE")
    private String drvdate;

    /**
     * 发车时间
     */
    @Alias("DRVTIME")
    private String drvtime;

    /**
     * 售票方式编号
     */
    @Alias("SELLSTYLEID")
    private String sellstyleid;

    /**
     * 始发站编号
     */
    @Alias("STARTSTAID")
    private String startstaid;

    /**
     * 始发站名称
     */
    @Alias("CARRYSTANAME")
    private String carrystaname;

    /**
     * 夜班车标志
     */
    @Alias("NIGHTFLAG")
    private String nightflag;

    /**
     * 报班时间
     */
    @Alias("BUSREGTIME")
    private String busregtime;

    /**
     * 行车时间(小时)
     */
    @Alias("RUNINTERVAL")
    private String runinterval;

    /**
     * 路线编号
     */
    @Alias("ROUTEID")
    private String routeid;

    /**
     * 线路名称
     */
    @Alias("ROUTENAME")
    private String routename;

    /**
     * 车型编号
     */
    @Alias("BUSTYPEID")
    private String bustypeid;

    /**
     * 车型名称
     */
    @Alias("BUSTYPENAME")
    private String bustypename;

    /**
     * 客运公司编号
     */
    @Alias("MOTCARRIERID")
    private String motcarrierid;

    /**
     * 运输企业名称
     */
    @Alias("MOTCARRIERNAME")
    private String motcarriername;

    /**
     * 班次类型（0 普通，1流水）
     */
    @Alias("SCHTYPEID")
    private String schtypeid;

    /**
     * 班次类型名称
     */
    @Alias("SCHTYPENAME")
    private String schtypename;

    /**
     * 终点站编号
     */
    @Alias("ENDSTAID")
    private String endstaid;

    /**
     * 终点站名称
     */
    @Alias("ENDADDRESS")
    private String endaddress;

    /**
     * 可售座位号
     */
    @Alias("SEATS")
    private String seats;

    /**
     * 班次停售标志
     */
    @Alias("SCHSTOPFLAG")
    private String schstopflag;

    /**
     * 加班标志
     */
    @Alias("EXTRASCHFLAG")
    private String extraschflag;

    /**
     * 里程
     */
    @Alias("MILE")
    private String mile;

    /**
     * 车次的带字母显示，一般不用
     */
    @Alias("SCHVIEW")
    private String schview;

    /**
     * 并班车次号-如果与车次号不同则说明与本车次与并班车次合并了
     */
    @Alias("MERGEID")
    private String mergeid;

    /**
     * 计划车牌号
     */
    @Alias("BUSLICENSE")
    private String buslicense;

    /**
     * 实际车牌号
     */
    @Alias("REALBUSLICENSE")
    private String realbuslicense;

    /**
     * 余票数(为0时)可能为售光了或还没开始卖票
     */
    @Alias("SEATAMOUNT")
    private String seatamount;

    /**
     * 创建时间
     */
    @Alias("CREATEDATE")
    private String createdate;

    /**
     * 更新时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;

}
