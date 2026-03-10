package com.bdsoft.hbase.constant;

/**
 * GPS数据运单数据类型描述
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName DataTypeConstant.java
 * @createTime 2022年07月19日 11:43:00
 */
public class DataTypeConstant {
//
//    /**
//     * 网约车；两客一危GPS数据是否存入hbase
//     */
//    public static boolean isSaveOnlineCarHailingGPS = true;
//
//    /**
//     * 网约车GPS数据书否发送到MQ
//     */
//    public static boolean isMQEnable = true;


    /**
     * 网约车GPS数据
     */
    public static final String ONLINE_CAR_HAILING_GPS = "online_car_hailing_gps";

    /**
     * 网约车运营信息表名
     */
    public static final String ONLINE_CAR_SINGLE_OPERATION = "online_car_single_operation";


    /**
     * 两客一危GPS数据总量
     */
    public static final String PASSENGER_DANGEROUS_CAR_GPS = "passenger_dangerous_car_gps";

    /**
     * 两客一危GPS数据(危险品WX)
     */
    public static final String PASSENGER_DANGEROUS_CAR_GPS_WX = "passenger_dangerous_car_gps_wx";

    /**
     * 两客一危GPS数据(省际SJ)
     */
    public static final String PASSENGER_DANGEROUS_CAR_GPS_SJ = "passenger_dangerous_car_gps_sj";

    /**
     * 两客一危GPS数据(旅游LY)
     */
    public static final String PASSENGER_DANGEROUS_CAR_GPS_LY = "passenger_dangerous_car_gps_ly";


    /**
     * mqGPS数据勤务
     */
    public static final String PASSENGER_DANGEROUS_MQ_GPS_QW = "passenger_dangerous_mq_gps_qw";
    /**
     * mqGPS数据公用
     */
    public static final String PASSENGER_DANGEROUS_MQ_GPS_PUBLIC = "passenger_dangerous_mq_gps_public";
    /**
     * mqGPS数据 省际客运的违法识别模型 queue 裴工
     */
    public static final String PASSENGER_DANGEROUS_MQ_GPS_SJKYWF = "passenger_dangerous_mq_gps_sjkywf";








    /**
     * 在0时保存计数数据
     */
    public static final int INSERT_HOUR = 15;

    /**
     * 在0分保存计数数据
     */
    public static final int INSERT_MINUTE = 1;

    /**
     * 在0秒保存计数数据
     */
    public static final int INSERT_SECOND = 0;

//    public static boolean isIsSaveOnlineCarHailingGPS() {
//        return isSaveOnlineCarHailingGPS;
//    }
//
//    public static void setIsSaveOnlineCarHailingGPS(boolean isSaveOnlineCarHailingGPS) {
//        DataTypeConstant.isSaveOnlineCarHailingGPS = isSaveOnlineCarHailingGPS;
//    }
//
//    public static boolean isIsMQEnable() {
//        return isMQEnable;
//    }
//
//    public static void setIsMQEnable(boolean isMQEnable) {
//        DataTypeConstant.isMQEnable = isMQEnable;
//    }
}
