package com.bdsoft.regionalPeakIndex.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 区域高峰指数
 * </p>
 *
 * @author ouo
 * @since 2022-03-26
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("REGIONALl_PEAK_INDEX")
public class RegionalPeakIndex implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId("ID")
    private String id;

    /**
     * 区域名称
     */
    @TableField("ZONE_NAME")
    private String zoneName;

    /**
     * 交通拥堵指数
     */
    @TableField("CONGESTION_INDEX")
    private String congestionIndex;

    /**
     * 拥堵等级
     */
    @TableField("CONGESTION_LEVEL")
    private String congestionLevel;

    /**
     * 统计时间
     */
    @TableField("CALCULATE_TIME")
    private Date calculateTime;

    /**
     * 平均速度
     */
    @TableField("AVERAGE_SPEED")
    private String averageSpeed;

    /**
     * 创建时间
     */
    @TableField("CREATE_DATE")
    private Date createDate;

    /**
     * 更新时间
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;

    /**
     * 传送标识,Y为需要传送给网站的，N为已经传给网站的，S为从重复或错误文件中导入的，不传给网站
     */
    @TableField("TRANS_FLAG")
    private String transFlag;

    /**
     * 序列号
     */
    @TableField("SERIAL_NO")
    private String serialNo;


}
