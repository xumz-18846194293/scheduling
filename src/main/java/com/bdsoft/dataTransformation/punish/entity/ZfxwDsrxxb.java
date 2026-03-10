package com.bdsoft.dataTransformation.punish.entity;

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
 * @since 2022-12-24
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFXW_DSRXXB")
public class ZfxwDsrxxb implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("CX")
    private String CX;

    @TableField("DSRID")
    private String DSRID;

    @TableField("CLSYRXZBM")
    private String CLSYRXZBM;

    @TableField("WTRYX")
    private String WTRYX;

    @TableField("DSRYB")
    private String DSRYB;

    @TableField("DSRLX")
    private String DSRLX;

    @TableField("ZCDZXZQH")
    private String ZCDZXZQH;

    @TableField("CLYSZJH")
    private String CLYSZJH;

    @TableField("DSRLXBM")
    private String DSRLXBM;

    @TableId("AJID")
    private String AJID;

    @TableField("YS")
    private String YS;

    @TableField("ID")
    private String ID;

    @TableField("CREATE_TIME")
    private Date CREATE_TIME;

    @TableField("CLXZBM")
    private String CLXZBM;

    @TableField("DSRMC")
    private String DSRMC;

    @TableField("ZSXZQH")
    private String ZSXZQH;

    @TableField("CSFS")
    private String CSFS;

    @TableField("CLYSZ")
    private String CLYSZ;

    @TableField("JYXKZ")
    private String JYXKZ;

    @TableField("DSRZJHM")
    private String DSRZJHM;

    @TableField("XGSJ")
    private String XGSJ;

    @TableField("CLXZ")
    private String CLXZ;

    @TableField("TCC")
    private String TCC;

    @TableField("CSZS")
    private String CSZS;

    @TableField("SYS_CODE")
    private String SYS_CODE;

    @TableField("DWBH")
    private String DWBH;

    @TableField("ZS")
    private String ZS;

    @TableField("SJHM")
    private String SJHM;

    @TableField("CLPH")
    private String CLPH;

    @TableField("CJH")
    private String CJH;

    @TableField("TCCBM")
    private String TCCBM;

    @TableField("DSRLXDH")
    private String DSRLXDH;

    @TableField("CLSYRXZ")
    private String CLSYRXZ;

    @TableField("DWDZ")
    private String DWDZ;

    @TableField("DWMC")
    private String DWMC;

    @TableField("TYSHXYDM")
    private String TYSHXYDM;

    @TableField("XSGLS")
    private String XSGLS;

    @TableField("XGRJ")
    private String XGRJ;

    @TableField("SYS_NAME")
    private String SYS_NAME;

    @TableField("WTRLXFS")
    private String WTRLXFS;

    @TableField("CZMC")
    private String CZMC;

    @TableField("PPXH")
    private String PPXH;

    @TableField("ZCDZ")
    private String ZCDZ;

    @TableField("CZLX")
    private String CZLX;

    @TableField("CJSJ")
    private String CJSJ;

    @TableField("CZBH")
    private String CZBH;

    @TableField("WTRZZ")
    private String WTRZZ;

    @TableField("DSRSFZJLX")
    private String DSRSFZJLX;

    @TableField("WTRSFZH")
    private String WTRSFZH;

    @TableField("FDDBR")
    private String FDDBR;

    @TableField("CJRY")
    private String CJRY;

    @TableField("ZJZH")
    private String ZJZH;

    @TableField("WTDLRXM")
    private String WTDLRXM;

    @TableField("CXBM")
    private String CXBM;

    /**
     * 车辆名称 （新增）
     */
    @TableField("CXMC")
    private String CXMC;

    @TableField("JYFSBM")
    private String JYFSBM;

}
