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
@TableName("TCC_AJB")
public class TccAjb implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("AJBH")
    private String ajbh;

    @TableField("LRSJ")
    private Date lrsj;

    @TableField("JJDH")
    private String jjdh;

    @TableField("KCDD1")
    private String kcdd1;

    @TableField("KCDD2")
    private String kcdd2;

    @TableField("KYRY")
    private String kyry;

    @TableField("KYRYBH")
    private String kyrybh;

    @TableField("KCDH")
    private String kcdh;

    @TableField("ZFRY")
    private String zfry;

    @TableField("ZFRYBH")
    private String zfrybh;

    @TableField("ZFSJ")
    private Date zfsj;

    @TableField("CFTCC")
    private String cftcc;

    @TableField("LASJ")
    private Date lasj;

    @TableField("LRR")
    private String lrr;

    @TableField("WZRXM")
    private String wzrxm;

    @TableField("ZJLX")
    private String zjlx;

    @TableField("ZJHM")
    private String zjhm;

    @TableField("LXFS")
    private String lxfs;

    @TableField("WZLX")
    private String wzlx;

    @TableField("WZSY")
    private String wzsy;

    @TableField("CLLX")
    private String cllx;

    @TableField("AJZT")
    private String ajzt;

    @TableField("SCZT")
    private Integer sczt;

    @TableField("CREATE_TIME")
    private Date createTime;


}
