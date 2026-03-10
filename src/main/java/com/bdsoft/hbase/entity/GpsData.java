package com.bdsoft.hbase.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * GPS数据传输实体类
 *
 * @author 徐明志
 * @since 2022-04-25
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class GpsData implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * uuid
     */
    private String uuid;

    /**
     * 数据类型
     * WX：化危、SJ：省级、LY：旅游、WYC：网约车
     */
    private String dataType;



    /**
     * 车牌号码（含省级信息，字母大写，无空格，8位新能源车牌号，如：京AA12347；7位普通车牌号，如：京NR3524）
     */
    private String vehicleLicense;

    /**
     * 车牌颜色编码
     * 1	蓝色	4	白色
     * 2	黄色	9	其他
     * 3	黑色
     */
    private String vehicleLicenseColorCode;

    /**
     * 车牌颜色
     */
    private String vehicleLicenseColor;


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
     * 瞬时速度  单位：km/h，精确至小数点后2位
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

    /**
     * 坐标加密标识
     * (1：GCJ-02 测绘局标准
     * 2：WGS84 GPS标准
     * 3：BD-09 百度标准
     * 0：其他)
     */
    private String enCode;

    /**
     * 坐标加密标识
     */
    private String enCodeName;

    /**
     * 报警状态
     * (0：否
     * 1：是)
     */
    private String warnStatus;

    /**
     * 预警状态
     */
    private String alarmStatus;

    /**
     * 行政区划编号
     */
    private String adminCode;

    /**
     *  运营状态 （EMPTY空载；HALT停运；DISPATCH调度中；PASSENGER载客）
     */
    private String operateType;

    /**
     *  运营状态 （EMPTY空载；HALT停运；DISPATCH调度中；PASSENGER载客）
     */
    private String operateTypeName;

    /**
     * 订单编号
     * （运营状态为“载客”时上传订单编号，其他状态不上传）
     */
    private String orderNo;

    /**
     * 海拔高度
     */
    private String altitude;

    /**
     * 车辆状态
     */
    private String vehStatus;

    /**
     *  位置类型
     *  （SJSB:司机上班
     * SJXB:司机下班
     * CKSC:乘客上车
     * CKXC:乘客下车
     * AUTO:定时上传
     * DDPD：订单派单(订单与车辆绑定时刻)）
     */
    private String positionType;
    /**
     *  位置类型
     */
    private String positionTypeName;


    /**
     *  司机姓名
     */
    private String driverName;

    /**
     * 网约车驾驶员证号（即身份证号）18位身份证号码
     */
    private String driverIdCode;


}
