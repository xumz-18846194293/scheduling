package com.bdsoft.passengerFlow.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 公交客流数据
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-05-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("BUS_PASSENGER_FLOW")
public class BusPassengerFlow implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 线路名称
     */
    @TableField("LINE_NAME")
    private String lineName;

    /**
     * 方向
     */
    @TableField("DIRECTION")
    private String direction;

    /**
     * 站点序号
     */
    @TableField("BUS_STATION_NUM")
    private String busStationNum;

    /**
     * 站点名称
     */
    @TableField("BUS_STATION_NAME")
    private String busStationName;

    /**
     * 登量
     */
    @TableField("UP_FLOW")
    private String upFlow;

    /**
     * 降量
     */
    @TableField("DOWN_FLOW")
    private String downFlow;

    /**
     * 数据小时
     */
    @TableField("DATA_HOUR")
    private String dataHour;


}
