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
@TableName("TCC_YYRYSHB")
public class TccYyryshb implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("XM")
    private String xm;

    @TableField("SFZH")
    private String sfzh;

    @TableField("GZZH")
    private String gzzh;

    @TableField("CZR")
    private String czr;

    @TableField("CZSJ")
    private String czsj;

    @TableField("SHR")
    private String shren;

    @TableField("SHSJ")
    private String shsj;

    @TableField("BZ")
    private String bz;

    @TableField("TCCBH")
    private String tccbh;

    @TableField("ZT")
    private String zt;

    @TableField("SCZT")
    private Integer sczt;

    @TableField("CREATE_TIME")
    private Date createTime;


}
