package com.bdsoft.longDistanceCar.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 长途汽车班次线路表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-13
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("LONGDISTANCE_CAR")
public class LongdistanceCar implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId("ID")
    private String id;

    /**
     * 车次
     */
    @TableField("SCHID")
    private String schid;

    /**
     * 发车日期
     */
    @TableField("DRVDATE")
    private String drvdate;

    /**
     * 发车时间
     */
    @TableField("DRVTIME")
    private String drvtime;

    /**
     * 售票方式编号
     */
    @TableField("SELLSTYLEID")
    private String sellstyleid;

    /**
     * 始发站编号
     */
    @TableField("STARTSTAID")
    private String startstaid;

    /**
     * 始发站名称
     */
    @TableField("CARRYSTANAME")
    private String carrystaname;

    /**
     * 夜班车标志
     */
    @TableField("NIGHTFLAG")
    private String nightflag;

    /**
     * 报班时间
     */
    @TableField("BUSREGTIME")
    private String busregtime;

    /**
     * 行车时间(小时)
     */
    @TableField("RUNINTERVAL")
    private String runinterval;

    /**
     * 路线编号
     */
    @TableField("ROUTEID")
    private String routeid;

    /**
     * 线路名称
     */
    @TableField("ROUTENAME")
    private String routename;

    /**
     * 车型编号
     */
    @TableField("BUSTYPEID")
    private String bustypeid;

    /**
     * 车型名称
     */
    @TableField("BUSTYPENAME")
    private String bustypename;

    /**
     * 客运公司编号
     */
    @TableField("MOTCARRIERID")
    private String motcarrierid;

    /**
     * 运输企业名称
     */
    @TableField("MOTCARRIERNAME")
    private String motcarriername;

    /**
     * 班次类型（0 普通，1流水）
     */
    @TableField("SCHTYPEID")
    private String schtypeid;

    /**
     * 班次类型名称
     */
    @TableField("SCHTYPENAME")
    private String schtypename;

    /**
     * 终点站编号
     */
    @TableField("ENDSTAID")
    private String endstaid;

    /**
     * 终点站名称
     */
    @TableField("ENDADDRESS")
    private String endaddress;

    /**
     * 可售座位号
     */
    @TableField("SEATS")
    private String seats;

    /**
     * 班次停售标志
     */
    @TableField("SCHSTOPFLAG")
    private String schstopflag;

    /**
     * 加班标志
     */
    @TableField("EXTRASCHFLAG")
    private String extraschflag;

    /**
     * 里程
     */
    @TableField("MILE")
    private String mile;

    /**
     * 车次的带字母显示，一般不用
     */
    @TableField("SCHVIEW")
    private String schview;

    /**
     * 并班车次号-如果与车次号不同则说明与本车次与并班车次合并了
     */
    @TableField("MERGEID")
    private String mergeid;

    /**
     * 计划车牌号
     */
    @TableField("BUSLICENSE")
    private String buslicense;

    /**
     * 实际车牌号
     */
    @TableField("REALBUSLICENSE")
    private String realbuslicense;

    /**
     * 余票数(为0时)可能为售光了或还没开始卖票
     */
    @TableField("SEATAMOUNT")
    private String seatamount;

    /**
     * 创建时间
     */
    @TableField("CREATEDATE")
    private String createdate;

    /**
     * 更新时间
     */
    @TableField("UPDATE_DATE")
    private String updateDate;


}
