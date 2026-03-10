package com.bdsoft.bikeSharing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 共享单车禁停区信息
 * </p>
 *
 * @author 徐明志
 * @since 2022-08-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("BIKE_SHARING_NO_PARKING_AREA")
public class BikeSharingNoParkingArea implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 编码
     */
    @TableId("JGNA_CODE")
    private String jgnaCode;

    /**
     * 地址
     */
    @TableField("JGNA_ADDRESS")
    private String jgnaAddress;

    /**
     * 有效标记
     */
    @TableField("JGNA_AVAILABLE")
    private String jgnaAvailable;

    /**
     * 坐标集
     */
    @TableField("JGNA_POINTS_84")
    private String jgnaPoints84;

    /**
     * 数据修改时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;


}
