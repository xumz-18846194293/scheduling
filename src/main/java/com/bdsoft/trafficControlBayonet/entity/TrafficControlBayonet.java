package com.bdsoft.trafficControlBayonet.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 交管卡口数据
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-05
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TRAFFIC_CONTROL_BAYONET")
public class TrafficControlBayonet implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * uuid
     */
    @TableId("UUID")
    private String uuid;
    /**
     * 卡口编号
     */
    @TableField("BAYONET_NUMBER")
    private String bayonetNumber;

    /**
     * 卡口名称
     */
    @TableField("BAYONET_NAME")
    private String bayonetName;

    /**
     * 车牌号
     */
    @TableField("CAR_NUMBER")
    private String carNumber;

    /**
     * 车辆类型
     */
    @TableField("VEHICLE_TYPE")
    private String vehicleType;

    /**
     * GPS时间
     */
    @TableField("GPS_DATE")
    private String gpsDate;

    /**
     * 卡口经度
     */
    @TableField("BAYONET_LONGITUDE")
    private String bayonetLongitude;

    /**
     * 卡口纬度
     */
    @TableField("BAYONET_LATITUDE")
    private String bayonetLatitude;


}
