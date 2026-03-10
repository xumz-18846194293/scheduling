package com.bdsoft.longdistancebusfare.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;
import java.util.Date;

/**
 * <p>
 * 长途客运排班表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-25
 */
@Data
public class LongdistanceBusFareModel  {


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
     * 上车站编号
     */
    @Alias("CARRYSTAID")
    private String carrystaid;

    /**
     * 不用，一般为空
     */
    @Alias("STA_CARRYSTAID")
    private String staCarrystaid;

    /**
     * 检票口编号
     */
    @Alias("PASSID")
    private String passid;

    /**
     * 售票方式编号：1.普通售票；2.报班可售
     */
    @Alias("SELLSTYLEID")
    private String sellstyleid;

    /**
     * 始发站编号
     */
    @Alias("STARTSTAID")
    private String startstaid;

    /**
     * 可售时间：到该时刻才可以卖车票
     */
    @Alias("CANSELLTIME")
    private Date canselltime;

    /**
     * 发车时间
     */
    @Alias("DRVTIME")
    private Date drvtime;

    /**
     * 夜班车标志
     */
    @Alias("NIGHTFLAG")
    private String nightflag;

    /**
     * 客运站停售标志
     */
    @Alias("STASTOPSELLFLAG")
    private String stastopsellflag;

    /**
     * 同步标志，系统用
     */
    @Alias("SYNFLAG")
    private String synflag;

    /**
     * 报班时间，相对于报班可售、报到时间
     */
    @Alias("BUSREGTIME")
    private Date busregtime;

    /**
     * 报班员姓名
     */
    @Alias("BUSMANNAME")
    private String busmanname;

    /**
     * 打单时间
     */
    @Alias("PRINTBILLTIME")
    private Date printbilltime;

    /**
     * 进站人数，从外地到北京的人数，不准
     */
    @Alias("INSTOPAMOUNT")
    private String instopamount;

    /**
     * 发车的行包数量
     */
    @Alias("LUGAMOUNT")
    private String lugamount;

    /**
     * 整车行包运价，不准
     */
    @Alias("LUGPRICE")
    private String lugprice;

    /**
     * 行车时间（单位：小时）
     */
    @Alias("RUNINTERVAL")
    private String runinterval;

    /**
     * 未知，不用
     */
    @Alias("WAITSPACE")
    private String waitspace;

    /**
     * 票价分组编号
     */
    @Alias("PRICEGROUPID")
    private String pricegroupid;

    /**
     * 开始检票时间
     */
    @Alias("CHKTKTIME")
    private Date chktktime;


}
