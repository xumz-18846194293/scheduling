package com.bdsoft.regionalPeakIndex.model;

import cn.hutool.core.annotation.Alias;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

/**
 * @program: scheduling
 * @description: 区域高峰指数model
 * @author: gyq
 * @create: 2022-03-26 16:02
 **/
@Getter
@Setter
@ToString
public class RegionalPeakIndexModel {
    /**
     * ID
     */
    @Alias("ID")
    private String id;

    /**
     * 区域名称
     */
    @Alias("ZONE_NAME")
    private String zoneName;

    /**
     * 交通拥堵指数
     */
    @Alias("CONGESTION_INDEX")
    private String congestionIndex;

    /**
     * 拥堵等级
     */
    @Alias("CONGESTION_LEVEL")
    private String congestionLevel;

    /**
     * 统计时间
     */
    @Alias("CALCULATE_TIME")
    private Date calculateTime;

    /**
     * 平均速度
     */
    @Alias("AVERAGE_SPEED")
    private String averageSpeed;

    /**
     * 创建时间
     */
    @Alias("CREATE_DATE")
    private Date createDate;

    /**
     * 更新时间
     */
    @Alias("UPDATE_DATE")
    private Date updateDate;

    /**
     * 传送标识,Y为需要传送给网站的，N为已经传给网站的，S为从重复或错误文件中导入的，不传给网站
     */
    @Alias("TRANS_FLAG")
    private String transFlag;

    /**
     * 序列号
     */
    @Alias("SERIAL_NO")
    private String serialNo;

    public RegionalPeakIndexModel() {
    }
}
