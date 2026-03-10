package com.bdsoft.passengerFlow.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 出租车客流
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TAXI_PASSENGER_FLOW")
public class TaxiPassengerFlow implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 车牌号
     */
    @TableId("UUID")
    private String uuid;
    /**
     * 车牌号
     */
    @TableField("CAR_NUMBER")
    private String carNumber;

    /**
     * 数据时间
     */
    @TableField("DATA_TIME")
    private String dataTime;

    /**
     * 上车场站（null代表上车位置不在场站范围）
     */
    @TableField("BOARDING_STATION")
    private String boardingStation;

    /**
     * 下车场站（null代表下车位置不在场站范围）
     */
    @TableField("ALIGHTING_STATION")
    private String alightingStation;

    /**
     * 上车时间
     */
    @TableField("BOARDING_TIME")
    private String boardingTime;

    /**
     * 下车时间
     */
    @TableField("ALIGHTING_TIME")
    private String alightingTime;

    /**
     * 里程
     */
    @TableField("MLIEAGE")
    private String mlieage;


}
