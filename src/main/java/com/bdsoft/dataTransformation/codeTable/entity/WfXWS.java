package com.bdsoft.dataTransformation.codeTable.entity;

import com.baomidou.mybatisplus.annotation.TableName;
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
 * @since 2022-12-01
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("WFXW")
public class WfXWS implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("ZDLBBH")
    private String zdlbbh;

    @TableField("FID")
    private String fid;

    @TableField("LBBM")
    private String lbbm;

    @TableField("LBMC")
    private String lbmc;

    @TableField("LBMS")
    private String lbms;

    @TableField("ZT")
    private String zt;

    @TableField("CZRYBH")
    private String czrybh;

    @TableField("CZSJ")
    private String czsj;

    @TableField("ZTBZ")
    private String ztbz;

    @TableField("TBBZ")
    private String tbbz;

    @TableField("ZDZT")
    private String zdzt;

    @TableField("MBGS")
    private String mbgs;

    @TableField("BLMB")
    private String blmb;

    @TableField("DESC_ID")
    private String descId;

    @TableField("BH")
    private String bh;

    @TableField("PBH")
    private String pbh;

    @TableField("LBJC")
    private String lbjc;

    @TableField("LBXZ")
    private String lbxz;

    @TableField("BZ")
    private String bz;

    @TableField("NEW_BM")
    private String newBm;

    @TableField("WFXW_CODE")
    private String wfxwCode;


}
