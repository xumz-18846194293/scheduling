package com.bdsoft.roadBlockMessage.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * 公路阻断信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-15
 */
@Data
public class RoadBlockModel  {


    /**
     * 主键
     */
    @Alias("ID")
    private String id;

    /**
     * 发现时间
     */
    @Alias("BEGIN_TIME")
    private String beginTime;

    /**
     * 预计解除时间
     */
    @Alias("OVER_TIME")
    private String overTime;

    /**
     * 经度
     */
    @Alias("LON")
    private String lon;

    /**
     * 纬度
     */
    @Alias("LAT")
    private String lat;

    /**
     * 更新时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;

    /**
     * 阻断情况
     */
    @Alias("STATUS")
    private String status;


}
