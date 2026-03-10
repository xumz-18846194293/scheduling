package com.bdsoft.busLineStopMessage.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;

/**
 * @program: scheduling
 * @description: 公交线路站点线程
 * @author: gyq
 * @create: 2022-03-25 10:00
 **/
@Data
public class BusLineStopThread {

    /**
     * 仓库线路ID
     */
    @Alias("CKXLID")
    private String ckxlid;

    /**
     * 线路名称
     */
    @Alias("XLMC")
    private String xlmc;

    /**
     * 上下行标识：0 上行、1下行、2内环、3外环、4环形
     */
    @Alias("SXXBS")
    private String sxxbs;

    /**
     * 仓库线路站点ID
     */
    @Alias("CKXLZDID")
    private String ckxlzdid;

    /**
     * 站名
     */
    @Alias("ZM")
    private String zm;

    /**
     * 线路站点序号
     */
    @Alias("XLZDXH")
    private String xlzdxh;

    /**
     * 站点经度
     */
    @Alias("ZDJD")
    private String zdjd;

    /**
     * 站点纬度
     */
    @Alias("ZDWD")
    private String zdwd;

    /**
     * 更新时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;
}
