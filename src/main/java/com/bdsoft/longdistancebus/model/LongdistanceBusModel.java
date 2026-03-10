package com.bdsoft.longdistancebus.model;

import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 长途客运报班表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-25
 */
@Data

public class LongdistanceBusModel  {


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
    private Date drvdate;

    /**
     * 线路编号
     */
    @Alias("ROUTEID")
    private String routeid;

    /**
     * 车型编号
     */
    @Alias("BUSTYPEID")
    private String bustypeid;

    /**
     * 票价类型编号
     */
    @Alias("PRICETYPEID")
    private String pricetypeid;

    /**
     * 客运公司编号
     */
    @Alias("MOTCARRIERID")
    private String motcarrierid;

    /**
     * 班次类型：0，普通，1流水
     */
    @Alias("SCHTYPEID")
    private String schtypeid;

    /**
     * 始发站编号
     */
    @Alias("STARTSTAID")
    private String startstaid;

    /**
     * 终点站编号
     */
    @Alias("ENDSTAID")
    private String endstaid;

    /**
     * 可售座位数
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
     * 开检标志
     */
    @Alias("PASSSCHFLAG")
    private String passschflag;

    /**
     * 同步标志，系统用
     */
    @Alias("SYNFLAG")
    private String synflag;

    /**
     * 终点站名称
     */
    @Alias("ENDADDRESS")
    private String endaddress;

    /**
     * 里程
     */
    @Alias("MILE")
    private String mile;

    /**
     * 数据站编号
     */
    @Alias("SCHSBDSTAID")
    private String schsbdstaid;

    /**
     * 车次的带字母显示，一般不用
     */
    @Alias("SCHVIEW")
    private String schview;

    /**
     * 班次类型名称
     */
    @Alias("SCHTYPENAME")
    private String schtypename;

    /**
     * 线路名称
     */
    @Alias("ROUTENAME")
    private String routename;

    /**
     * 车型名称
     */
    @Alias("BUSTYPENAME")
    private String bustypename;

    /**
     * 运输企业名称
     */
    @Alias("MOTCARRIERNAME")
    private String motcarriername;

    /**
     * 并班车次号
     */
    @Alias("MERGEID")
    private String mergeid;

    /**
     * 无意义，空
     */
    @Alias("SCHSTOPID")
    private String schstopid;

    /**
     * 无意义，空
     */
    @Alias("OTHERDESC")
    private String otherdesc;

    /**
     * 计划车牌号
     */
    @Alias("BUSLICENSE")
    private String buslicense;

    /**
     * 座位范围类型
     */
    @Alias("SEATRANGEID")
    private String seatrangeid;

    /**
     * 进站人数，从外地到北京的人数，不准
     */
    @Alias("INSTOPAMOUNT")
    private String instopamount;

    /**
     * 实际车牌号
     */
    @Alias("REALBUSLICENSE")
    private String realbuslicense;

    /**
     * 余票数，为0时可能为售光了或还没开始卖票
     */
    @Alias("SEATAMOUNT")
    private String seatamount;


}
