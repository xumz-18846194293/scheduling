package com.bdsoft.passengerAndDangerousCarGPS.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 外埠进京车辆GPS
 * </p>
 *
 * @author 徐明志
 * @since 2022-07-27
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("FOREIGN_CAR_GPS")
public class ForeignCarGps implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId
    private String uuid;

    /**
     * 数据类型LKYW 两客一危、HY货运
     */
    @TableField("dataType")
    private String dataType;

    /**
     * 车牌号
     */
    @TableField("numberPlates")
    private String numberPlates;

    /**
     * 车牌颜色编码
     */
    @TableField("numberPlatesColorCode")
    private String numberPlatesColorCode;

    /**
     * 车牌颜色
     */
    @TableField("numberPlatesColor")
    private String numberPlatesColor;

    /**
     * 行业类别编码
     */
    @TableField("industryCategoryCode")
    private String industryCategoryCode;

    /**
     * 行业类别
     */
    @TableField("industryCategory")
    private String industryCategory;

    /**
     * GPS时间
     */
    @TableField("gpsTime")
    private String gpsTime;

    /**
     * 经度
     */
    @TableField("longitude")
    private String longitude;

    /**
     * 纬度
     */
    @TableField("latitude")
    private String latitude;

    /**
     * 瞬时速度
     */
    @TableField("instantaneousVelocity")
    private String instantaneousVelocity;

    /**
     * 计速器速度
     */
    @TableField("speedometerSpeed")
    private String speedometerSpeed;

    /**
     * 定位状态
     */
    @TableField("positioningStatus")
    private String positioningStatus;

    /**
     * 点火状态
     */
    @TableField("ignitionStatus")
    private String ignitionStatus;

    /**
     * 超速报警
     */
    @TableField("speedAlarm")
    private String speedAlarm;

    /**
     * 紧急报警
     */
    @TableField("emergencyAlarm")
    private String emergencyAlarm;

    /**
     * 疲劳驾驶报警
     */
    @TableField("fatigueDrivingAlarm")
    private String fatigueDrivingAlarm;

    /**
     * 方位角
     */
    @TableField("azimuth")
    private String azimuth;

    /**
     * 总里程
     */
    @TableField("totalMileage")
    private String totalMileage;


}
