package com.bdsoft.hbase.model;

import lombok.Data;

/**
 * 查询excel中的车辆指定时间的GPS数据；excel对应实体对象
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName GPSTempExcel.java
 * @createTime 2023年07月20日 10:24:00
 */
@Data
public class GPSTempExcel {
    /**
     * 收费广场
     */
    private String payAddress;

    /**
     * 车牌号
     */
    private String plateNum;

    /**
     * 定位时间
     */
    private String gpsTime;

    /**
     * 纬度
     */
    private String lat;

    /**
     * 经度
     */
    private String lon;
}
