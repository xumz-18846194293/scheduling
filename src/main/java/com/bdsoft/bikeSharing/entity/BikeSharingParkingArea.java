package com.bdsoft.bikeSharing.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 共享自行车停放区信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("BIKE_SHARING_PARKING_AREA")
public class BikeSharingParkingArea implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("JGPA_ID")
    private String jgpaId;

    /**
     * 编码
     */
    @TableField("JGPA_CODE")
    private String jgpaCode;

    /**
     * 地址
     */
    @TableField("JGPA_ADDRESS")
    private String jgpaAddress;

    /**
     * 面积
     */
    @TableField("JGPA_AREA")
    private String jgpaArea;

    /**
     * 可容纳车辆
     */
    @TableField("JGPA_ADMISSIBLE_NUM")
    private String jgpaAdmissibleNum;

    /**
     * 有效标记
     */
    @TableField("JGNP_AVAILABLE")
    private String jgnpAvailable;

    /**
     * 坐标集
     */
    @TableField("JGPA_POINTS_84")
    private String jgpaPoints84;

    /**
     * 数据修改时间
     */
    @TableField("UPDATE_DATE")
    private String updateDate;


}
