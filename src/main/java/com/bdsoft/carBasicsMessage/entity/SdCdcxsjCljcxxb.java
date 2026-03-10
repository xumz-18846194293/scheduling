package com.bdsoft.carBasicsMessage.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableField;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 公交车辆基础信息
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-03-08
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("SD_CDCXSJ_CLJCXXB")
public class SdCdcxsjCljcxxb implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 数据仓库车辆ID
     */
    @TableId("CKCLID")
    private String ckclid;

    /**
     * 基础数据库车型表仓库车型ID
     */
    @TableField("CKCXID")
    private String ckcxid;

    /**
     * 车辆自编号
     */
    @TableField("CLZBH")
    private String clzbh;

    /**
     * 牌照号
     */
    @TableField("PZH")
    private String pzh;

    /**
     * 使用机构ID：（使用所属）
     */
    @TableField("CKSYJGID")
    private String cksyjgid;

    /**
     * 创建时间
     */
    @TableField("CREATETIME")
    private Date createtime;

    /**
     * 时间戳
     */
    @TableField("SJC")
    private Date sjc;

    /**
     * 车辆识别码VIN：（底架号）
     */
    @TableField("DJH")
    private String djh;


}
