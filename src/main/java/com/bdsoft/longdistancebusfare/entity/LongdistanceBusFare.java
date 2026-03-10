package com.bdsoft.longdistancebusfare.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 长途客运排班表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-25
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("LONGDISTANCE_BUS_FARE")
public class LongdistanceBusFare implements Serializable {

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
     * 上车站编号
     */
    @TableField("CARRYSTAID")
    private String carrystaid;

    /**
     * 不用，一般为空
     */
    @TableField("STA_CARRYSTAID")
    private String staCarrystaid;

    /**
     * 检票口编号
     */
    @TableField("PASSID")
    private String passid;

    /**
     * 售票方式编号：1.普通售票；2.报班可售
     */
    @TableField("SELLSTYLEID")
    private String sellstyleid;

    /**
     * 始发站编号
     */
    @TableField("STARTSTAID")
    private String startstaid;

    /**
     * 可售时间：到该时刻才可以卖车票
     */
    @TableField("CANSELLTIME")
    private Date canselltime;

    /**
     * 发车时间
     */
    @TableField("DRVTIME")
    private Date drvtime;

    /**
     * 夜班车标志
     */
    @TableField("NIGHTFLAG")
    private String nightflag;

    /**
     * 客运站停售标志
     */
    @TableField("STASTOPSELLFLAG")
    private String stastopsellflag;

    /**
     * 同步标志，系统用
     */
    @TableField("SYNFLAG")
    private String synflag;

    /**
     * 报班时间，相对于报班可售、报到时间
     */
    @TableField("BUSREGTIME")
    private Date busregtime;

    /**
     * 报班员姓名
     */
    @TableField("BUSMANNAME")
    private String busmanname;

    /**
     * 打单时间
     */
    @TableField("PRINTBILLTIME")
    private Date printbilltime;

    /**
     * 进站人数，从外地到北京的人数，不准
     */
    @TableField("INSTOPAMOUNT")
    private String instopamount;

    /**
     * 发车的行包数量
     */
    @TableField("LUGAMOUNT")
    private String lugamount;

    /**
     * 整车行包运价，不准
     */
    @TableField("LUGPRICE")
    private String lugprice;

    /**
     * 行车时间（单位：小时）
     */
    @TableField("RUNINTERVAL")
    private String runinterval;

    /**
     * 未知，不用
     */
    @TableField("WAITSPACE")
    private String waitspace;

    /**
     * 票价分组编号
     */
    @TableField("PRICEGROUPID")
    private String pricegroupid;

    /**
     * 开始检票时间
     */
    @TableField("CHKTKTIME")
    private Date chktktime;


}
