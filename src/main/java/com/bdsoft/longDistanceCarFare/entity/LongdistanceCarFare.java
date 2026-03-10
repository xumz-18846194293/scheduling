package com.bdsoft.longDistanceCarFare.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 长途汽车票务数据表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-13
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("LONGDISTANCE_CAR_FARE")
public class LongdistanceCarFare implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("TKUNITID")
    private String tkunitid;

    /**
     * 票号
     */
    @TableId("TICKETID")
    private String ticketid;

    /**
     * 车票状态编号
     */
    @TableField("TKSTATUSID")
    private String tkstatusid;

    /**
     * 车票类型编号
     */
    @TableField("TKTYPEID")
    private String tktypeid;

    /**
     * 座位类型编号
     */
    @TableField("SEATTYPEID")
    private String seattypeid;

    /**
     * 售票点编号
     */
    @TableField("TKSTAID")
    private String tkstaid;

    /**
     * 车次号
     */
    @TableField("SCHID")
    private String schid;

    /**
     * 出发日期
     */
    @TableField("DRVDATE")
    private String drvdate;

    /**
     * 乘车站编号
     */
    @TableField("CARRYSTAID")
    private String carrystaid;

    /**
     * 到达站编号
     */
    @TableField("STOPID")
    private String stopid;

    /**
     * 出发时间
     */
    @TableField("DRVTIME")
    private String drvtime;

    /**
     * 里程
     */
    @TableField("MILE")
    private String mile;

    /**
     * 站务费
     */
    @TableField("STABLDPRICE")
    private String stabldprice;

    /**
     * 票价
     */
    @TableField("PRICE")
    private String price;

    /**
     * 可结费用
     */
    @TableField("CANACCTPRICE2")
    private String canacctprice2;

    /**
     * 到达站名称
     */
    @TableField("STOPNAME")
    private String stopname;

    /**
     * 座位号
     */
    @TableField("SEATNUM")
    private String seatnum;

    /**
     * 外站可售标志
     */
    @TableField("OUTSELLFLAG")
    private String outsellflag;

    /**
     * 售票时间
     */
    @TableField("DEALTIME")
    private String dealtime;

    /**
     * 售票员编号
     */
    @TableField("OPERID")
    private String operid;

    /**
     * 检票标志 0 未检1 已检
     */
    @TableField("PASSFLAG")
    private String passflag;

    /**
     * 并班号
     */
    @TableField("MERGEID")
    private String mergeid;

    /**
     * 检票人编号
     */
    @TableField("CHKMANID")
    private String chkmanid;

    /**
     * 检票时间
     */
    @TableField("CHKTKTIME")
    private String chktktime;

    /**
     * 结算单号
     */
    @TableField("SCHBILLID")
    private String schbillid;

    /**
     * 车次所属客运站编
     */
    @TableField("SCHSBDSTAID")
    private String schsbdstaid;

    /**
     * 检票车次
     */
    @TableField("CHKSCHID")
    private String chkschid;

    /**
     * 折扣
     */
    @TableField("REBATE")
    private String rebate;

    /**
     * 计划票价
     */
    @TableField("PLANPRICE")
    private String planprice;

    /**
     * 打单时间
     */
    @TableField("PRINTBILLTIME")
    private String printbilltime;

    /**
     * 售票类型  2：代理点售票;3:400售票; 4:站内网站售票; 其他 ：站内售票
     */
    @TableField("TKSELLTYPEID")
    private String tkselltypeid;

    /**
     * 身份证件号码
     */
    @TableField("SN")
    private String sn;

    /**
     * 乘客姓名
     */
    @TableField("USERNAME")
    private String username;

    /**
     * 是否带小孩
     */
    @TableField("WITHCHILD")
    private String withchild;

    /**
     * 创建时间
     */
    @TableField("CREATE_DATE")
    private String createDate;

    /**
     * 更新时间
     */
    @TableField("UPDATE_DATE")
    private String updateDate;


}
