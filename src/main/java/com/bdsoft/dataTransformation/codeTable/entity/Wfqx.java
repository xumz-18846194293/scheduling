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
@TableName("WFQX")
public class Wfqx implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("ZDLBXM")
    private String zdlbxm;

    @TableField("XMMC")
    private String xmmc;

    @TableField("XMBM")
    private String xmbm;

    @TableField("BZ")
    private String bz;

    @TableField("FKZDE")
    private String fkzde;

    @TableField("FKZXE")
    private String fkzxe;

    @TableField("CZRBM")
    private String czrbm;

    @TableField("CZSJ")
    private String czsj;

    @TableField("TBZT")
    private String tbzt;

    @TableField("TBBZ")
    private String tbbz;

    @TableField("ZDLBBH")
    private String zdlbbh;

    @TableField("ZDZT")
    private String zdzt;

    @TableField("SYFLFG")
    private String syflfg;

    @TableField("CFT")
    private String cft;

    @TableField("CFK")
    private String cfk;

    @TableField("CFX")
    private String cfx;

    @TableField("WFT")
    private String wft;

    @TableField("WFK")
    private String wfk;

    @TableField("WFX")
    private String wfx;

    @TableField("WZXZ")
    private String wzxz;

    @TableField("KFZS")
    private String kfzs;

    @TableField("DESC_ID")
    private String descId;

    @TableField("QTSYFLFG")
    private String qtsyflfg;

    @TableField("QTCFT")
    private String qtcft;

    @TableField("QTCFK")
    private String qtcfk;

    @TableField("QTCFX")
    private String qtcfx;

    @TableField("QTWFT")
    private String qtwft;

    @TableField("QTWFK")
    private String qtwfk;

    @TableField("QTWFX")
    private String qtwfx;

    @TableField("BH")
    private String bh;

    @TableField("PBH")
    private String pbh;

    @TableField("SFJG")
    private String sfjg;

    @TableField("XYLX")
    private String xylx;

    @TableField("XMJC")
    private String xmjc;

    @TableField("CFBZ")
    private String cfbz;

    @TableField("NEW_BM")
    private String newBm;

    @TableField("MINFINE")
    private String minfine;

    @TableField("MAXFINE")
    private String maxfine;

    @TableField("WFYJ_CODE")
    private String wfyjCode;

    @TableField("CFYJ_CODE")
    private String cfyjCode;

    @TableField("CLJZBM")
    private String cljzbm;

    @TableField("WFXWFL")
    private String wfxwfl;

    @TableField("CFGSQX")
    private String cfgsqx;

    @TableField("SDGSQX")
    private String sdgsqx;

    @TableField("HYBM")
    private String hybm;


}
