package com.bdsoft.passengerFlow.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 轨道客流数据
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-05-16
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TRACK_PASSENGER_FLOW")
public class TrackPassengerFlow implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 场站名称
     */
    @TableField("TRAINNAME")
    private String trainname;

    /**
     * 线路名称
     */
    @TableField("LINENAME")
    private String linename;

    /**
     * 站点名称
     */
    @TableField("STAITONNAME")
    private String staitonname;

    /**
     * 进站客流
     */
    @TableField("INFLOW")
    private String inflow;

    /**
     * 出站客流
     */
    @TableField("OUTFLOW")
    private String outflow;


    @TableField("UPDATE_DATE")
    private String updateDate;
}
