package com.bdsoft.overrunTransport.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import java.sql.Blob;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 *  超限运输数据
 *
 * @author 刘雨晨
 * @since 2022-04-12
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("OVERRUN_TRANSPORT_CASE")
public class OverrunTransportCase implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 许可证编号
     */
    @TableId("TXZH")
    private String txzh;

    /**
     * 有效范围
     */
    @TableField("YXFW")
    private String yxfw;

    /**
     * 通行日期开始时间
     */
    @TableField("TXSTARTTIME")
    private Date txstarttime;

    /**
     * 有效期结束日期
     */
    @TableField("TXFINISHTIME")
    private Date txfinishtime;

    /**
     * 通行次数
     */
    @TableField("TXCS")
    private String txcs;

    /**
     * 承运单位
     */
    @TableField("PROPOSER")
    private String proposer;

    /**
     * 车牌号
     */
    @TableField("CARNUMBER")
    private String carnumber;

    /**
     * 车辆类型
     */
    @TableField("CARTYPE")
    private String cartype;

    /**
     * 货物名称
     */
    @TableField("GOODSNAME")
    private String goodsname;

    /**
     * 货物质量（吨）
     */
    @TableField("GOODSWEIGHT")
    private Double goodsweight;

    /**
     * 整备质量（吨）
     */
    @TableField("DEADWEIGHT")
    private Double deadweight;

    /**
     * 车货总质量（吨）
     */
    @TableField("LOAD")
    private Double load;

    /**
     * 车货总体外廓尺寸（米）长
     */
    @TableField("LOAD_LENGTH")
    private Double load_length;

    /**
     * 车货总体外廓尺寸（米）宽
     */
    @TableField("LOAD_WIDTH")
    private Double load_width;

    /**
     * 车货总体外廓尺寸（米）高
     */
    @TableField("LOAD_HEIGHT")
    private Double load_height;

    /**
     * 轴荷分布
     */
    @TableField("WHEELBASE")
    private String wheelbase;

    /**
     * 通行路线
     */
    @TableField("TXLX")
    private String txlx;

    /**
     * 备注
     */
    @TableField("BZ")
    private String bz;

    /**
     * 签发人
     */
    @TableField("CERTIFICATEPEOPLE")
    private String certificatepeople;

    /**
     * 发证单位
     */
    @TableField("FZDW")
    private String fzdw;

    /**
     * 发证日期
     */
    @TableField("CERTIFICATETIME")
    private String certificatetime;

    /**
     * 事项类型
     */
    @TableField("BUSINESS_TYPE")
    private String businesstype;

    /**
     * 事项等级
     */
    @TableField("BUSINESS_GRADE")
    private String businessgrade;

    /**
     * 办结时间
     */
    @TableField("END_TIME")
    private String end_time;

}
