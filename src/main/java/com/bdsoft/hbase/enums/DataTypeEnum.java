package com.bdsoft.hbase.enums;

import com.bdsoft.hbase.constant.DataTypeConstant;

/**
 * GPS数据运单数据类型描述
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName DataTypeEnum.java
 * @createTime 2022年07月19日 11:46:00
 */
public enum DataTypeEnum {
    
    ONLINE_CAR_HAILING_GPS(DataTypeConstant.ONLINE_CAR_HAILING_GPS, "网约车GPS数据"),
    ONLINE_CAR_SINGLE_OPERATION(DataTypeConstant.ONLINE_CAR_SINGLE_OPERATION,"网约车运营信息"),

    PASSENGER_DANGEROUS_CAR_GPS(DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS,"两客一危GPS数据总量"),
    PASSENGER_DANGEROUS_CAR_GPS_WX(DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS_WX,"化学危险品GPS数据总量"),
    PASSENGER_DANGEROUS_CAR_GPS_SJ(DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS_SJ,"省际客运GPS数据总量"),
    PASSENGER_DANGEROUS_CAR_GPS_LY(DataTypeConstant.PASSENGER_DANGEROUS_CAR_GPS_LY,"旅游GPS数据总量"),

    PASSENGER_DANGEROUS_MQ_GPS_QW(DataTypeConstant.PASSENGER_DANGEROUS_MQ_GPS_QW,"勤务发送到mq数据量"),
    PASSENGER_DANGEROUS_MQ_GPS_PUBLIC(DataTypeConstant.PASSENGER_DANGEROUS_MQ_GPS_PUBLIC,"公用mq数据量"),
    PASSENGER_DANGEROUS_MQ_GPS_SJKYWF(DataTypeConstant.PASSENGER_DANGEROUS_MQ_GPS_SJKYWF,"省际客运的违法识别模型mq数据总量");


    private String type;
    private String name;

    DataTypeEnum(String type, String name){
        this.type = type;
        this.name = name;
    }

    public String getType(){
        return this.type;
    }

    public String getName(){
        return this.name;
    }
}
