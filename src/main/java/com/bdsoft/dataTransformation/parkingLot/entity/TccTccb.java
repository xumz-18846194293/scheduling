package com.bdsoft.dataTransformation.parkingLot.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.util.Date;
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
@TableName("TCC_TCCB")
public class TccTccb implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("TCCBH")
    private String tccbh;

    @TableField("TCCMC")
    private String tccmc;

    @TableField("TCCDZ")
    private String tccdz;

    @TableField("TCCLXFS")
    private String tcclxfs;

    @TableField("TCCLXR")
    private String tcclxr;

    @TableField("LXRHM")
    private String lxrhm;

    @TableField("TCCFR")
    private String tccfr;

    @TableField("FRHM")
    private String frhm;

    @TableField("ZMJ")
    private Double zmj;

    @TableField("CWS")
    private Integer cws;

    @TableField("BZ")
    private String bz;

    @TableField("CZSJ")
    private String czsj;

    @TableField("CZR")
    private String czr;

    @TableField("SCZT")
    private Integer sczt;

    @TableField("CREATE_TIME")
    private Date createTime;


}
