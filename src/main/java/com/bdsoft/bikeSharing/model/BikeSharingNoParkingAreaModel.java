package com.bdsoft.bikeSharing.model;

import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 共享单车禁停区信息Model类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-03
 */
@Data
public class BikeSharingNoParkingAreaModel {


    /**
     * 编码
     */
    @Alias("JGNA_CODE")
    private String jgnaCode;

    /**
     * 地址
     */
    @Alias("JGNA_ADDRESS")
    private String jgnaAddress;

    /**
     * 有效标记
     */
    @Alias("JGNA_AVAILABLE")
    private String jgnaAvailable;

    /**
     * 坐标集
     */
    @Alias("JGNA_POINTS_84")
    private String jgnaPoints84;

    /**
     * 数据修改时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;


}
