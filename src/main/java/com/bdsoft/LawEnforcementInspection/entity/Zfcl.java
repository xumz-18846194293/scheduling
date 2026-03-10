package com.bdsoft.LawEnforcementInspection.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 二包接入执法车辆点位数据
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-03-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFCL")
public class Zfcl implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("UUID")
    private String uuid;

    /**
     * 车牌号
     */
    @TableField("VehicleName")
    private String vname;

    /**
     * 经度
     */
    @TableField("LON")
    private String lon;

    /**
     * 维度
     */
    @TableField("LAT")
    private String lat;

    /**
     * utc时间
     */
    @TableField("LastUtc")
    private String lastutc;


}
