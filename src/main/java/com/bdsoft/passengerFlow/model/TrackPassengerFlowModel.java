package com.bdsoft.passengerFlow.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 轨道客流数据
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-05-16
 */
@Data
public class TrackPassengerFlowModel implements Serializable {


    /**
     * 主键
     */
    @Alias("ID")
    private String id;

    /**
     * 场站名称
     */
    @Alias("TRAINNAME")
    private String trainname;

    /**
     * 线路名称
     */
    @Alias("LINENAME")
    private String linename;

    /**
     * 站点名称
     */
    @Alias("STAITONNAME")
    private String staitonname;

    /**
     * 进站客流
     */
    @Alias("INFLOW")
    private String inflow;

    /**
     * 出站客流
     */
    @Alias("OUTFLOW")
    private String outflow;

    @Alias("UPDATE_DATE")
    private String updateDate;
}
