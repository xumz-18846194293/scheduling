package com.bdsoft.trackStopKeliu.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 轨道站点客流
 * </p>
 *
 * @author ouo
 * @since 2022-03-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TRACK_STOP_KELIU")
public class TrackStopKeliu implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId("ID")
    private String id;

    /**
     * 出站量
     */
    @TableField("OUT_STA_NUM")
    private String outStaNum;

    /**
     * 线路ID
     */
    @TableField("LINE_ID")
    private String lineId;

    /**
     * 开始时间
     */
    @TableField("START_TIME")
    private String startTime;

    /**
     * 结束时间
     */
    @TableField("END_TIME")
    private String endTime;

    /**
     * 更新时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;

    @TableField("ROW_FLG")
    private String rowFlg;

    /**
     * 日期
     */
    @TableField("DATA_DATE")
    private Date dataDate;

    /**
     * 进站量
     */
    @TableField("IN_STA_NUM")
    private String inStaNum;

    /**
     * 车站ID
     */
    @TableField("STATION_ID")
    private String stationId;


}
