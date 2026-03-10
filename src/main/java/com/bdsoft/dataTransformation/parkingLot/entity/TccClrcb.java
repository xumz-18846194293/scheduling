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
 * 
 * </p>
 *
 * @author 刘雨晨
 * @since 2022-11-30
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("TCC_CLRCB")
public class TccClrcb implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("TCCBH")
    private String tccbh;

    @TableField("JJDH")
    private String jjdh;

    @TableField("CPHM")
    private String cphm;

    @TableField("RCSJ")
    private String rcsj;

    @TableField("BZ")
    private String bz;

    @TableField("YSH")
    private String ysh;

    @TableField("CWH")
    private String cwh;

    @TableField("CJH")
    private String cjh;

    @TableField("FDJH")
    private String fdjh;

    @TableField("CZR")
    private String czr;

    @TableField("CZSJ")
    private String czsj;

    @TableField("ZT")
    private String zt;

    @TableField("SCZT")
    private Integer sczt;

    @TableField("CREATE_TIME")
    private Date createTime;


}
