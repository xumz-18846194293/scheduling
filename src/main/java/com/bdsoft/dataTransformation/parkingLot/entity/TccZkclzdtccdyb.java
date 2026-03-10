package com.bdsoft.dataTransformation.parkingLot.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 暂扣车辆支队停车场对应表
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TCC_ZKCLZDTCCDYB")
public class TccZkclzdtccdyb implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * ID
     */
    @TableId("ID")
    private String id;

    /**
     * 系统名称
     */
    @TableField("SYS_NAME")
    private String sysName;

    /**
     * 系统code
     */
    @TableField("SYS_CODE")
    private String sysCode;

    /**
     * 支队编号
     */
    @TableField("ZDBH")
    private String zdbh;

    /**
     * 支队名称
     */
    @TableField("ZDMC")
    private String zdmc;

    /**
     * 停车场编号
     */
    @TableField("TCCBH")
    private String tccbh;

    /**
     * 停车场名称
     */
    @TableField("TCHMC")
    private String tchmc;

    /**
     * 数据对接时间
     */
    @TableField("CREATE_TIME")
    private Date createTime;


}
