package com.bdsoft.carBasicsMessage.model;

import cn.hutool.core.annotation.Alias;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

/**
 * @author Zhao
 * @create 2022-03-03-17:25
 */
@Getter
@Setter
@ToString
public class SdCdcxsjClijcxxbModel {

    /**
     * 数据仓库车辆ID
     */
    @Alias("CKCLID")
    private String ckclid;

    /**
     * 基础数据库车型表仓库车型ID
     */
    @Alias("CKCXID")
    private String ckcxid;

    /**
     * 车辆自编号
     */
    @Alias("CLZBH")
    private String clzbh;

    /**
     * 牌照号
     */
    @Alias("PZH")
    private String pzh;

    /**
     * 使用机构ID：（使用所属）
     */
    @Alias("CKSYJGID")
    private String cksyjgid;

    /**
     * 创建时间
     */
    @Alias("UPDATE_DATE")
    private String createtime;

    /**
     * 时间戳
     */
    @Alias("SJC")
    private Date sjc;

    /**
     * 车辆识别码VIN：（底架号）
     */
    @Alias("DJH")
    private String djh;

    public SdCdcxsjClijcxxbModel() {
    }
}
