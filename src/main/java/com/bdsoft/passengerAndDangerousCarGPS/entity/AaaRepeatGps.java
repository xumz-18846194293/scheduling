package com.bdsoft.passengerAndDangerousCarGPS.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 
 * </p>
 *
 * @author 徐明志
 * @since 2023-09-18
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("AAA_REPEAT_GPS")
public class AaaRepeatGps implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId
    private String uuid;

    @TableField("dataType")
    private String dataType;

    @TableField("numberPlates")
    private String numberPlates;

    @TableField("numberPlatesColorCode")
    private String numberPlatesColorCode;

    @TableField("numberPlatesColor")
    private String numberPlatesColor;

    @TableField("industryCategoryCode")
    private String industryCategoryCode;

    @TableField("industryCategory")
    private String industryCategory;

    @TableField("gpsTime")
    private String gpsTime;

    private String longitude;

    private String latitude;

    @TableField("instantaneousVelocity")
    private String instantaneousVelocity;

    @TableField("speedometerSpeed")
    private String speedometerSpeed;

    @TableField("positioningStatus")
    private String positioningStatus;

    @TableField("ignitionStatus")
    private String ignitionStatus;

    @TableField("speedAlarm")
    private String speedAlarm;

    @TableField("emergencyAlarm")
    private String emergencyAlarm;

    @TableField("fatigueDrivingAlarm")
    private String fatigueDrivingAlarm;

    private String azimuth;

    @TableField("totalMileage")
    private String totalMileage;


}
