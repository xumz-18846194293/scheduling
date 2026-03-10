package com.bdsoft.longdistancebus.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import java.util.Date;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 长途客运报班表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-25
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("LONGDISTANCE_BUS")
public class LongdistanceBus implements Serializable {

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
    private Date drvdate;

    /**
     * 线路编号
     */
    @TableField("ROUTEID")
    private String routeid;

    /**
     * 车型编号
     */
    @TableField("BUSTYPEID")
    private String bustypeid;

    /**
     * 票价类型编号
     */
    @TableField("PRICETYPEID")
    private String pricetypeid;

    /**
     * 客运公司编号
     */
    @TableField("MOTCARRIERID")
    private String motcarrierid;

    /**
     * 班次类型：0，普通，1流水
     */
    @TableField("SCHTYPEID")
    private String schtypeid;

    /**
     * 始发站编号
     */
    @TableField("STARTSTAID")
    private String startstaid;

    /**
     * 终点站编号
     */
    @TableField("ENDSTAID")
    private String endstaid;

    /**
     * 可售座位数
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
     * 开检标志
     */
    @TableField("PASSSCHFLAG")
    private String passschflag;

    /**
     * 同步标志，系统用
     */
    @TableField("SYNFLAG")
    private String synflag;

    /**
     * 终点站名称
     */
    @TableField("ENDADDRESS")
    private String endaddress;

    /**
     * 里程
     */
    @TableField("MILE")
    private String mile;

    /**
     * 数据站编号
     */
    @TableField("SCHSBDSTAID")
    private String schsbdstaid;

    /**
     * 车次的带字母显示，一般不用
     */
    @TableField("SCHVIEW")
    private String schview;

    /**
     * 班次类型名称
     */
    @TableField("SCHTYPENAME")
    private String schtypename;

    /**
     * 线路名称
     */
    @TableField("ROUTENAME")
    private String routename;

    /**
     * 车型名称
     */
    @TableField("BUSTYPENAME")
    private String bustypename;

    /**
     * 运输企业名称
     */
    @TableField("MOTCARRIERNAME")
    private String motcarriername;

    /**
     * 并班车次号
     */
    @TableField("MERGEID")
    private String mergeid;

    /**
     * 无意义，空
     */
    @TableField("SCHSTOPID")
    private String schstopid;

    /**
     * 无意义，空
     */
    @TableField("OTHERDESC")
    private String otherdesc;

    /**
     * 计划车牌号
     */
    @TableField("BUSLICENSE")
    private String buslicense;

    /**
     * 座位范围类型
     */
    @TableField("SEATRANGEID")
    private String seatrangeid;

    /**
     * 进站人数，从外地到北京的人数，不准
     */
    @TableField("INSTOPAMOUNT")
    private String instopamount;

    /**
     * 实际车牌号
     */
    @TableField("REALBUSLICENSE")
    private String realbuslicense;

    /**
     * 余票数，为0时可能为售光了或还没开始卖票
     */
    @TableField("SEATAMOUNT")
    private String seatamount;


}
