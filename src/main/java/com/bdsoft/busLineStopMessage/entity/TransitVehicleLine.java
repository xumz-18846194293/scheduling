package com.bdsoft.busLineStopMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 公交车辆线路关联数据表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-06-14
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TRANSIT_VEHICLE_LINE")
public class TransitVehicleLine implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    /**
     * 仓库线路ID
     */
    @TableField("CKXLID")
    private String ckxlid;

    /**
     * 仓库车辆ID
     */
    @TableField("CKCLID")
    private String ckclid;

    @TableField("UPDATE_DATE")
    private Date updateDate;


}
