package com.bdsoft.onlineCarHailingGPS.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.io.Serializable;

/**
 * 网约车GPS
 * @author 徐明志
 * @since 2022-03-10
 * tableName online_car_hailing_gps
 */
@Setter
@Getter
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class OnlineCarHailingGPS implements Serializable {


    /**
     * uuid
     */
    private String uuid;

    /**
     *  司机姓名
     */
    private String driverName;

    /**
     * 网约车驾驶员证号（即身份证号）18位身份证号码
     */
    private String driverIdCode;

    /**
     * 车牌号码（含省级信息，字母大写，无空格，8位新能源车牌号，如：京AA12347；7位普通车牌号，如：京NR3524）
     */
    private String vehicleLicense;

    /**
     * GPS时间（yyyy-MM-dd HH:mm:ss）
     */
    private String gpsTime;


    /**
     * 经度 Double（BD02），精确至小数点后6位
     */
    private String lon;

    /**
     * 纬度 Double（BD02），精确至小数点后6位
     */
    private String lat;

    /**
     * 瞬时速度 Double，单位：km/h，精确至小数点后2位
     */
    private String speed;

    /**
     *  运营状态 （EMPTY空载；HALT停运；DISPATCH调度中；PASSENGER载客）
     */
    private String operateType;

    /**
     *  运营状态 （EMPTY空载；HALT停运；DISPATCH调度中；PASSENGER载客）
     */
    private String operateTypeName;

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

    private String positionTypeName;

    /**
     * 方位角
     * （取值：0.0-179.0之间
     * 0.0代表正北
     * 每刻度为2度，顺时针）
     */
    private String azimuth;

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
     * 坐标加密标识
     * (1：GCJ-02 测绘局标准
     * 2：WGS84 GPS标准
     * 3：BD-09 百度标准
     * 0：其他)
     */
    private String enCode;

    private String enCodeName;

}
