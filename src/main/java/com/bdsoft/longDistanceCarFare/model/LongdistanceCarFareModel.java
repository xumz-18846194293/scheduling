package com.bdsoft.longDistanceCarFare.model;


import cn.hutool.core.annotation.Alias;
import lombok.Data;


/**
 * <p>
 * 长途汽车票务数据表model类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-13
 */
@Data
public class LongdistanceCarFareModel  {


    @Alias("TKUNITID")
    private String tkunitid;

    /**
     * 票号
     */
    @Alias("TICKETID")
    private String ticketid;

    /**
     * 车票状态编号
     */
    @Alias("TKSTATUSID")
    private String tkstatusid;

    /**
     * 车票类型编号
     */
    @Alias("TKTYPEID")
    private String tktypeid;

    /**
     * 座位类型编号
     */
    @Alias("SEATTYPEID")
    private String seattypeid;

    /**
     * 售票点编号
     */
    @Alias("TKSTAID")
    private String tkstaid;

    /**
     * 车次号
     */
    @Alias("SCHID")
    private String schid;

    /**
     * 出发日期
     */
    @Alias("DRVDATE")
    private String drvdate;

    /**
     * 乘车站编号
     */
    @Alias("CARRYSTAID")
    private String carrystaid;

    /**
     * 到达站编号
     */
    @Alias("STOPID")
    private String stopid;

    /**
     * 出发时间
     */
    @Alias("DRVTIME")
    private String drvtime;

    /**
     * 里程
     */
    @Alias("MILE")
    private String mile;

    /**
     * 站务费
     */
    @Alias("STABLDPRICE")
    private String stabldprice;

    /**
     * 票价
     */
    @Alias("PRICE")
    private String price;

    /**
     * 可结费用
     */
    @Alias("CANACCTPRICE2")
    private String canacctprice2;

    /**
     * 到达站名称
     */
    @Alias("STOPNAME")
    private String stopname;

    /**
     * 座位号
     */
    @Alias("SEATNUM")
    private String seatnum;

    /**
     * 外站可售标志
     */
    @Alias("OUTSELLFLAG")
    private String outsellflag;

    /**
     * 售票时间
     */
    @Alias("DEALTIME")
    private String dealtime;

    /**
     * 售票员编号
     */
    @Alias("OPERID")
    private String operid;

    /**
     * 检票标志 0 未检1 已检
     */
    @Alias("PASSFLAG")
    private String passflag;

    /**
     * 并班号
     */
    @Alias("MERGEID")
    private String mergeid;

    /**
     * 检票人编号
     */
    @Alias("CHKMANID")
    private String chkmanid;

    /**
     * 检票时间
     */
    @Alias("CHKTKTIME")
    private String chktktime;

    /**
     * 结算单号
     */
    @Alias("SCHBILLID")
    private String schbillid;

    /**
     * 车次所属客运站编
     */
    @Alias("SCHSBDSTAID")
    private String schsbdstaid;

    /**
     * 检票车次
     */
    @Alias("CHKSCHID")
    private String chkschid;

    /**
     * 折扣
     */
    @Alias("REBATE")
    private String rebate;

    /**
     * 计划票价
     */
    @Alias("PLANPRICE")
    private String planprice;

    /**
     * 打单时间
     */
    @Alias("PRINTBILLTIME")
    private String printbilltime;

    /**
     * 售票类型  2：代理点售票;3:400售票; 4:站内网站售票; 其他 ：站内售票
     */
    @Alias("TKSELLTYPEID")
    private String tkselltypeid;

    /**
     * 身份证件号码
     */
    @Alias("SN")
    private String sn;

    /**
     * 乘客姓名
     */
    @Alias("USERNAME")
    private String username;

    /**
     * 是否带小孩
     */
    @Alias("WITHCHILD")
    private String withchild;

    /**
     * 创建时间
     */
    @Alias("CREATE_DATE")
    private String createDate;

    /**
     * 更新时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;


}
