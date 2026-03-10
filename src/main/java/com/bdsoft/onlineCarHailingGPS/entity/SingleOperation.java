package com.bdsoft.onlineCarHailingGPS.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 网约车单次运营
 * @author 徐明志
 * @since 2022-04-12
 * tableName online_car_single_operation
 */
@Data
public class SingleOperation implements Serializable {


    /**
     * uuid
     */
    private String uuid;

    /**
     * 订单号
     */
    private String orderNo;

    /**
     *司机姓名
     */
    private String driverName;

    /**
     *网约车驾驶员证号（即身份证号）
     */
    private String driverIdCode;

    /**
     *车牌号码
     */
    private String vehicleLicense;

    /**
     *车辆实际出发地点经度
     */
    private String realVehicleLon;

    /**
     *车辆实际出发地点纬度
     */
    private String  realVehicleLat;

    /**
     *车辆实际到达地点经度
     */
    private String destVehLon;

    /**
     *车辆实际到达地点纬度
     */
    private String  destVehLat;

    /**
     *乘客实际上车时间
     */
    private String onTime;

    /**
     *乘客实际下车时间
     */
    private String offTime;

    /**
     *乘客实际上车地点
     */
    private String  realOnLocation;

    /**
     * 乘客实际下车地点
     */
    private String realOffLocation;

    /**
     * 乘客电话
     */
    private String passengerTel;

    /**
     *空驶里程
     */
    private String  noneMil;

    /**
     * 调空里程
     */
    private String   waitMil;

    /**
     * 载客里程
     */
    private String passengerMil;

    /**
     * 载客时间
     */
    private String passengerTime;

    /**
     *  低速时长
     */
    private String lowSpeedTime;

    /**
     * 等候时间
     */
    private String waitingTime;

    /**
     * 现金支付金额
     */
    private String cash;

    /**
     * 电子支付金额
     */
    private String   elePay;

    /**
     * Pos机支付金额
     */
    private String posPay;

    /**
     * 优惠金额
     */
    private String  bargain;

    /**
     * 实收金额
     */
    private String paid;

    /**
     * 应收金额
     */
    private String receivable;

    /**
     * 电召费/预约服务费
     */
    private String callCharge;

    /**
     * 等候费用
     */
    private String waitingCharge;

    /**
     * 附加费
     */
    private String extraCharge;

    /**
     * 其他附加费用
     */
    private String  otherExtraCharge;

    /**
     * 时段加价金额
     */
    private String  rushAddCharge;

    /**
     * 保留字段
     */
    private String  nightAddCharge;

    /**
     * 动态加价金额
     */
    private String dynamicsAddCharge;

    /**
     * 订单加价倍数
     */
    private String  specialTimes;

    /**
     * 订单加价倍数说明
     */
    private String  specialTimesNote;

    /**
     * 司机实收金额
     */
    private String  driverIncome;

    /**
     * 司机应收金额
     */
    private String  driverReceivable;

    /**
     * 运价类型
     */
    private String  transPriceType;

    /**
     * Pos机收单机构
     */
    private String  posAgency;

    /**
     * 电子支付机构
     */
    private String   ePay;

    /**
     * 结算状态
     */
    private String calStatus;

    /**
     * 结算时间
     */
    private String  calTime;

    /**
     * 发票状态
     */
    private String  billStatus;

    /**
     * 订单时间
     */
    private String orderTime;

    /**
     * 专、快标识
     */
    private String operateFlag;

    /**
     *数据来源
     */
    private String dataSource;

    /**
     *接收时间
     */
    private String   receiveTime;

}
