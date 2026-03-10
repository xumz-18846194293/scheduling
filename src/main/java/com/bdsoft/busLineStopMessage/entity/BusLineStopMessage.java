package com.bdsoft.busLineStopMessage.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 公交线路站点信息
 * </p>
 *
 * @author ouo
 * @since 2022-03-23
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("BUS_LINE_STOP_MESSAGE")
public class BusLineStopMessage implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 仓库线路ID
     */
    @TableField("CKXLID")
    private String ckxlid;

    /**
     * 线路名称
     */
    @TableField("XLMC")
    private String xlmc;

    /**
     * 上下行标识：0 上行、1下行、2内环、3外环、4环形
     */
    @TableField("SXXBS")
    private String sxxbs;

    /**
     * 仓库线路站点ID
     */
    @TableId("CKXLZDID")
    private String ckxlzdid;

    /**
     * 站名
     */
    @TableField("ZM")
    private String zm;

    /**
     * 线路站点序号
     */
    @TableField("XLZDXH")
    private String xlzdxh;

    /**
     * 站点经度
     */
    @TableField("ZDJD")
    private String zdjd;

    /**
     * 站点纬度
     */
    @TableField("ZDWD")
    private String zdwd;

    /**
     * 更新时间
     */
    @TableField("UPDATE_DATE")
    private String updateDate;

}

