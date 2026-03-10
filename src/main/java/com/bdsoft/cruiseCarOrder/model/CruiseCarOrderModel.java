package com.bdsoft.cruiseCarOrder.model;

import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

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
public class CruiseCarOrderModel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @Alias("ID")
    private String id;

    /**
     * 交易类型
     */
    @Alias("DEAL_TYPE")
    private String dealType;

    /**
     * 交易金额
     */
    @Alias("TRANS_AMOUNT")
    private String transAmount;

    /**
     * 交易时间=下车时间
     */
    @Alias("DEAL_TIME")
    private String dealTime;

    /**
     * （包中）记录序号
     */
    @Alias("RECORD_NUM")
    private String recordNum;

    /**
     * 应收金额,单位：元*100
     */
    @Alias("AMOUNT_REC")
    private String amountRec;

    /**
     * 等候时间, 单位：分
     */
    @Alias("WAIT_TIME")
    private String waitTime;

    /**
     * 行驶里程, 单位：公里*10
     */
    @Alias("TRAVEL_MIL")
    private String travelMil;

    /**
     * 空驶里程,单位：公里*10
     */
    @Alias("UNTRAVEL_MIL")
    private String untravelMil;

    /**
     * 司机标志
     */
    @Alias("DRIVERS_FLAG")
    private String driversFlag;

    /**
     * 上车天数,1为跨天
     */
    @Alias("DAY_NUM")
    private String dayNum;

    /**
     * 上车时间,8位时间数字格式 ：hhmiss
     */
    @Alias("DAY_TIME")
    private String dayTime;

    /**
     * 车牌号
     */
    @Alias("CAR_CODE")
    private String carCode;

    /**
     * 证号
     */
    @Alias("DRIVER_LICENSE")
    private String driverLicense;

    /**
     * 单价, 单位 :元*100
     */
    @Alias("PRICE")
    private String price;

    /**
     * 车队编号,
     */
    @Alias("TEAM_CODE")
    private String teamCode;

    /**
     * 采集员编号
     */
    @Alias("PICKERS")
    private String pickers;

    /**
     * TAC版本
     */
    @Alias("TAC_TYPE")
    private String tacType;

    /**
     * 创建时间
     */
    @Alias("CREATEDATE")
    private String createdate;

    /**
     * 更新时间
     */
    @Alias("UPDATEDATE")
    private String updatedate;

    /**
     * 入库时间
     */
    @Alias("IN_DATE")
    private String inDAte;


}
