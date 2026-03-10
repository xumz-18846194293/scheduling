package com.bdsoft.bikeSharing.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 共享自行车车辆基本信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-08-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("BIKE_SHARING_VEHICLE")
public class BikeSharingVehicle implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("UUID")
    private String uuid;

    /**
     * 企业标识
     */
    @TableField("JGBI_JGCO_ID")
    private String jgbiJgcoId;

    /**
     * 车辆编码
     */
    @TableField("JGBI_CODE")
    private String jgbiCode;

    /**
     * 车辆状态
     */
    @TableField("JGBI_STATUS")
    private String jgbiStatus;

    /**
     * 数据修改时间
     */
    @TableField("UPDATE_DATE")
    private String updateDate;


}
