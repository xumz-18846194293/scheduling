package com.bdsoft.hbase.vo;

import lombok.Data;

/**
 * 描述
 *行业轨迹信息 轨迹查询 查询条件
 * @author lyc
 * @version 1.0
 * @date 2022/04/14 14:38:50
 */
@Data
public class TrackVo {
    //查询类型（轨迹：track 、定位：coord）
    private String type;
    //行业类型
    private String industryType;
    //车牌号
    private String vehicleLicense;
    //开始时间
    private String startDate;
    //结束时间
    private String endDate;

}
