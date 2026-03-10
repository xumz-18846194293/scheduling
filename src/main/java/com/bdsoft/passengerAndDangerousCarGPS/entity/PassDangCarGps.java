package com.bdsoft.passengerAndDangerousCarGPS.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

/**
 * 两客一危GPS
 * @author 徐明志
 * @since 2022-03-10
 * tableName  passenger_dangerous_car_gps
 */
@Setter
@Getter
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class PassDangCarGps implements Serializable {

    /**
     * uuid
     */
    private String uuid;

    /**
     *  数据类型
     *  LKYW 两客一危、HY货运
     */
    private String dataType;

    /**
     * 车牌号
     */
    private String numberPlates;

    /**
     * 车牌颜色编码
     * 1	蓝色	4	白色
     * 2	黄色	9	其他
     * 3	黑色
     */
    private String numberPlatesColorCode;

    /**
     * 车牌颜色
     */
    private String numberPlatesColor;

    /**
     * 行业类别编码
     * LY	旅游
     * SJ	省际
     * WX	危险品运输
     */
    private String industryCategoryCode;

    /**
     * 行业类别
     */
    private String industryCategory;

    /**
     * GPS时间
     * GPS生成时间,” yyyy-MM-dd HH:mm:ss”
     */
    private String gpsTime;

    /**
     * 经度
     */
    private String longitude;

    /**
     * 纬度
     */
    private String latitude;

    /**
     * 瞬时速度
     */
    private String instantaneousVelocity;

    /**
     * 计速器速度
     */
    private String speedometerSpeed;

    /**
     *定位状态
     */
    private String positioningStatus;

    /**
     * 点火状态
     */
    private String ignitionStatus;

    /**
     * 超速报警
     */
    private String speedAlarm;


     /**
     * 紧急报警
     */
    private String emergencyAlarm;

    /**
     * 疲劳驾驶报警
     */
    private String fatigueDrivingAlarm;

    /**
     * 方位角
     */
    private String azimuth;

    /**
     * 总里程
     */
    private String totalMileage;

}
