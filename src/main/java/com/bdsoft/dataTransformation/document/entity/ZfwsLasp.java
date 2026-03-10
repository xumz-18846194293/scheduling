package com.bdsoft.dataTransformation.document.entity;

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
 * @since 2022-12-03
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFWS_LASP")
public class ZfwsLasp implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("CASE_ID")
    private String caseId;

    @TableField("WSTXJLBID")
    private String wstxjlbid;

    @TableField("CFDX")
    private String cfdx;

    @TableField("CBR1")
    private String cbr1;

    @TableField("CBRYJ")
    private String cbryj;

    @TableField("CBRSPSJ")
    private String cbrspsj;

    @TableField("ZDFZR")
    private String zdfzr;

    @TableField("ZDFZRYJ")
    private String zdfzryj;

    @TableField("ZDFZRSPSJ")
    private String zdfzrspsj;

    @TableField("BZ")
    private String bz;

    @TableField("CJSJ")
    private String cjsj;

    @TableField("XGSJ")
    private String xgsj;

    @TableField("CJRY")
    private String cjry;

    @TableField("XGRJ")
    private String xgrj;

    @TableField("CREATE_TIME")
    private Date createTime;

    @TableField("JCBH")
    private String jcbh;

    @TableField("ZFDDBH")
    private String zfddbh;

    @TableField("DSR")
    private String dsr;

    @TableField("DW")
    private String dw;

    @TableField("JYXKZMCJBH")
    private String jyxkzmcjbh;

    @TableField("ZJZHHYYZH")
    private String zjzhhyyzh;

    @TableField("CLYSZZL")
    private Integer clyszzl;

    @TableField("CLYSZBH")
    private String clyszbh;

    @TableField("CH")
    private String ch;

    @TableField("CX")
    private String cx;

    @TableField("YS")
    private String ys;

    @TableField("FDDBR")
    private String fddbr;

    @TableField("ZW")
    private String zw;

    @TableField("DH")
    private String dh;

    @TableField("DZ")
    private String dz;

    @TableField("AJLY")
    private String ajly;

    @TableField("WFSS")
    private String wfss;

    @TableField("CBR2")
    private String cbr2;

    @TableField("OPERATE_ID")
    private Integer operateId;

    @TableField("OPERATE_DATE")
    private String operateDate;

    @TableField("FLAG")
    private Integer flag;

    @TableField("SYNC")
    private Integer sync;

    @TableField("EJM_NO")
    private Integer ejmNo;

    @TableField("BDBH")
    private String bdbh;

    @TableField("DB")
    private String db;

    @TableField("PUNISH_MONEY")
    private Integer punishMoney;

    @TableField("PUNISH_STATUS")
    private String punishStatus;

    @TableField("DDFZRYJ")
    private String ddfzryj;

    @TableField("DDFZRQZRQ")
    private String ddfzrqzrq;

    @TableField("DDFZR")
    private String ddfzr;


}
