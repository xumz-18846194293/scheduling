package com.bdsoft.vulgarAndSlow.mode;

import cn.hutool.core.annotation.Alias;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 
 * </p>
 *
 * @author 刘雨晨
 * @since 2023-02-21
 */
@Data
public class Bcab16TaxiKyclkModel implements Serializable {

    @Alias("ID")
    private Integer id;

    @Alias("CPH")
    private String cph;

    @Alias("RY_MC")
    private String ryMc;

    @Alias("RY_SFZH")
    private String rySfzh;

    @Alias("RY_ZJZH")
    private String ryZjzh;

    @Alias("YH_MC")
    private String yhMc;

    @Alias("YXBZ")
    private String yxbz;

    @Alias("RKSJ")
    private Date rksj;

    @Alias("RKSM")
    private String rksm;

    @Alias("CKSJ")
    private Date cksj;

    @Alias("CKSM")
    private String cksm;

    @Alias("KYK_LX")
    private String kykLx;

    @Alias("KYX_BMS")
    private String kyxBms;

    @Alias("KYX_MCS")
    private String kyxMcs;

    @Alias("ADK_WFXW")
    private String adkWfxw;

    @Alias("CL_ID")
    private String clId;

    @Alias("YH_ID")
    private String yhId;

    @Alias("RY_ID")
    private String ryId;

    @Alias("CREATE_DATE")
    private Date createDate;

    @Alias("UPDATE_DATE")
    private Date updateDate;

    @Alias("CZY")
    private String czy;

    @Alias("TYPE")
    private String type;

    @Alias("CKBS")
    private Integer ckbs;


}
