package com.bdsoft.bikeSharing.model;

import cn.hutool.core.annotation.Alias;
import lombok.Data;


/**
 * <p>
 * 共享自行车停放区信息Model类
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-04
 */
@Data
public class BikeSharingParkingAreaModel {

    private static final long serialVersionUID = 1L;

    @Alias("JGPA_ID")
    private String jgpaId;

    /**
     * 编码
     */
    @Alias("JGPA_CODE")
    private String jgpaCode;

    /**
     * 地址
     */
    @Alias("JGPA_ADDRESS")
    private String jgpaAddress;

    /**
     * 面积
     */
    @Alias("JGPA_AREA")
    private String jgpaArea;

    /**
     * 可容纳车辆
     */
    @Alias("JGPA_ADMISSIBLE_NUM")
    private String jgpaAdmissibleNum;

    /**
     * 有效标记
     */
    @Alias("JGNP_AVAILABLE")
    private String jgnpAvailable;

    /**
     * 坐标集
     */
    @Alias("JGPA_POINTS_84")
    private String jgpaPoints84;

    /**
     * 数据修改时间
     */
    @Alias("UPDATE_DATE")
    private String updateDate;


}
