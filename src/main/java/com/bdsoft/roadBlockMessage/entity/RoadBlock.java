package com.bdsoft.roadBlockMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 公路阻断信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-07-15
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ROAD_BLOCK")
public class RoadBlock implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 发现时间
     */
    @TableField("BEGIN_TIME")
    private Date beginTime;

    /**
     * 预计解除时间
     */
    @TableField("OVER_TIME")
    private Date overTime;

    /**
     * 经度
     */
    @TableField("LON")
    private String lon;

    /**
     * 纬度
     */
    @TableField("LAT")
    private String lat;

    /**
     * 更新时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;

    /**
     * 阻断情况
     */
    @TableField("STATUS")
    private String status;


}
