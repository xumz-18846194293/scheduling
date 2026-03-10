package com.bdsoft.trackStopKeliu.model;


import cn.hutool.core.annotation.Alias;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

/**
 * @program: scheduling
 * @description: 轨道站点客流
 * @author: gyq
 * @create: 2022-03-26 11:10
 **/
@Getter
@Setter
@ToString
public class TrackStopKeliuModel {

    /**
     * 主键ID
     */
    @Alias("ID")
    private String id;

    /**
     * 出站量
     */
    @Alias("OUT_STA_NUM")
    private String outStaNum;

    /**
     * 线路ID
     */
    @Alias("LINE_ID")
    private String lineId;

    /**
     * 开始时间
     */
    @Alias("START_TIME")
    private String startTime;

    /**
     * 结束时间
     */
    @Alias("END_TIME")
    private String endTime;

    /**
     * 更新时间
     */
    @Alias("UPDATE_DATE")
    private Date updateDate;

    @Alias("ROW_FLG")
    private String rowFlg;

    /**
     * 日期
     */
    @Alias("DATA_DATE")
    private Date dataDate;

    /**
     * 进站量
     */
    @Alias("IN_STA_NUM")
    private String inStaNum;

    /**
     * 车站ID
     */
    @Alias("STATION_ID")
    private String stationId;


    public TrackStopKeliuModel() {
    }
}
