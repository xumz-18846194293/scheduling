package com.bdsoft.cruiseCarOrder.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 巡游车订单表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-04-06
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("CRUISE_CAR_ORDER")
public class CruiseCarOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @TableId("ID")
    private String id;

    /**
     * 交易类型
     */
    @TableField("DEAL_TYPE")
    private String dealType;

    /**
     * 交易金额
     */
    @TableField("TRANS_AMOUNT")
    private String transAmount;

    /**
     * 交易时间=下车时间
     */
    @TableField("DEAL_TIME")
    private String dealTime;

    /**
     * （包中）记录序号
     */
    @TableField("RECORD_NUM")
    private String recordNum;

    /**
     * 应收金额,单位：元*100
     */
    @TableField("AMOUNT_REC")
    private String amountRec;

    /**
     * 等候时间, 单位：分
     */
    @TableField("WAIT_TIME")
    private String waitTime;

    /**
     * 行驶里程, 单位：公里*10
     */
    @TableField("TRAVEL_MIL")
    private String travelMil;

    /**
     * 空驶里程,单位：公里*10
     */
    @TableField("UNTRAVEL_MIL")
    private String untravelMil;

    /**
     * 司机标志
     */
    @TableField("DRIVERS_FLAG")
    private String driversFlag;

    /**
     * 上车天数,1为跨天
     */
    @TableField("DAY_NUM")
    private String dayNum;

    /**
     * 上车时间,8位时间数字格式 ：hhmiss
     */
    @TableField("DAY_TIME")
    private String dayTime;

    /**
     * 车牌号
     */
    @TableField("CAR_CODE")
    private String carCode;

    /**
     * 证号
     */
    @TableField("DRIVER_LICENSE")
    private String driverLicense;

    /**
     * 单价, 单位 :元*100
     */
    @TableField("PRICE")
    private String price;

    /**
     * 车队编号,
     */
    @TableField("TEAM_CODE")
    private String teamCode;

    /**
     * 采集员编号
     */
    @TableField("PICKERS")
    private String pickers;

    /**
     * TAC版本
     */
    @TableField("TAC_TYPE")
    private String tacType;

    /**
     * 创建时间
     */
    @TableField("CREATEDATE")
    private String createdate;

    /**
     * 更新时间
     */
    @TableField("UPDATEDATE")
    private String updatedate;

    /**
     * 入库时间
     */
    @TableField("IN_DATE")
    private String inDAte;


}
