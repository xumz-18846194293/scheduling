package com.bdsoft.dataTransformation.jtzfzd2zfsjgs.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 描述.TODO
 *
 * @author wzk
 * @version 1.0.0
 * @ClassName Jtzfzd2zfsjgs.java
 * @createTime 2023年11月30日 16:40:00
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("JTZFZD2ZFSJGS")
public class Jtzfzd2zfsjgs {
    @TableId("JCBH")
    private String jcbh;
    @TableField("JCSJ")
    private String jcsj;
    @TableField("RBRQ")
    private String rbrq;
    @TableField("ZFDDMC")
    private String zfddmc;
    @TableField("DSR")
    private String dsr;
    @TableField("WZXW")
    private String wzxw;
    @TableField("SFZH")
    private String sfzh;
    @TableField("DWMC")
    private String dwmc;
    @TableField("DWDZ")
    private String dwdz;
    @TableField("FRDB")
    private String frdb;
    @TableField("CFDX")
    private String cfdx;
    @TableField("ZFRY1")
    private String zfry1;
    @TableField("ZFRY2")
    private String zfry2;
    @TableField("SYFLFG")
    private String syflfg;
    @TableField("WFT")
    private String wft;
    @TableField("WFK")
    private String wfk;
    @TableField("WFX")
    private String wfx;
    @TableField("CFT")
    private String cft;
    @TableField("CFK")
    private String cfk;
    @TableField("CFX")
    private String cfx;
    @TableField("QTSYFLFG")
    private String qtsyflfg;
    @TableField("QTWFT")
    private String qtwft;
    @TableField("QTWFK")
    private String qtwfk;
    @TableField("QTWFX")
    private String qtwfx;
    @TableField("QTCFT")
    private String qtcft;
    @TableField("QTCFK")
    private String qtcfk;
    @TableField("QTCFX")
    private String qtcfx;
    @TableField("CLJG")
    private String cljg;
    @TableField("SFXXDJ")
    private String sfxxdj;
    @TableField("SFSSQZCS")
    private String sfssqzcs;
    @TableField("CFJE")
    private String cfje;
    @TableField("CFCX")
    private String cfcx;
    @TableField("BDBH")
    private String bdbh;
    @TableField("CFJDSJ")
    private String cfjdsj;
    @TableField("JCR1BH")
    private String jcr1bh;
    @TableField("JCR2BH")
    private String jcr2bh;
    @TableField("CFZT")
    private String cfzt;
    @TableField("JDSSDSJ")
    private String jdssdsj;
    @TableField("JDSZXRQ")
    private String jdszxrq;
    @TableField("LARQ")
    private String larq;
    @TableField("JARQ")
    private String jarq;
    @TableField("CLPH")
    private String clph;
    @TableField("CX")
    private String cx;
    @TableField("JYM")
    private String jym;
    @TableField("WFXWFL")
    private String wfxwfl;
    @TableField("CFGSQX")
    private String cfgsqx;
    @TableField("KYSQSDGSQ")
    private String kysqsdgsq;
    @TableField("ZQBM")
    private String zqbm;
    @TableField("XWBM")
    private String xwbm;

}
