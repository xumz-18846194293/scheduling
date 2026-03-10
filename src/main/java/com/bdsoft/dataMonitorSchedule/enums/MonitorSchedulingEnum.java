package com.bdsoft.dataMonitorSchedule.enums;

/**
 * 描述.TODO
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName MonitorSchedulingEnum.java
 * @createTime 2022年12月16日 10:43:00
 */
public enum MonitorSchedulingEnum {

    TAXI_PASSENGER_FLOW("出租车客流", 1),
    CRUISE_CAR_ORDER("巡游车订单表", 1);

    /**
     * 接口名
     */
    private String interfaceName;

    /**
     * 类型
     * 1：一天或者多天调用一次的；2：一天内调用多次的
     */
    private Integer type;

    MonitorSchedulingEnum(String interfaceName, Integer type){}

    public String getInterfaceName(){
        return this.interfaceName;
    }

    public Integer getType(){
        return this.type;
    }
}
