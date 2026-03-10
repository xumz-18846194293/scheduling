package com.bdsoft.passengerFlow.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 公交客流数据
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-05-16
 */
@Data
public class BusPassengerFlowModel implements Serializable {


    /**
     * 主键
     */
    @Alias("ID")
    private String id;

    /**
     * 线路名称
     */
    @Alias("LINE_NAME")
    private String lineName;

    /**
     * 方向
     */
    @Alias("DIRECTION")
    private String direction;

    /**
     * 站点序号
     */
    @Alias("BUS_STATION_NUM")
    private String busStationNum;

    /**
     * 站点名称
     */
    @Alias("BUS_STATION_NAME")
    private String busStationName;

    /**
     * 登量
     */
    @Alias("UP_FLOW")
    private String upFlow;

    /**
     * 降量
     */
    @Alias("DOWN_FLOW")
    private String downFlow;

    /**
     * 数据小时
     */
    @Alias("DATA_HOUR")
    private String dataHour;


}
