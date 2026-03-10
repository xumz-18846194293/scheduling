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
@TableName("ZFWS_JABG")
public class ZfwsJabg implements Serializable {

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

    @TableField("CFJD")
    private String cfjd;

    @TableField("ZXQK")
    private String zxqk;

    @TableField("CBR1")
    private String cbr1;

    @TableField("CBR2")
    private String cbr2;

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

    @TableField("AJDCGC")
    private String ajdcgc;

    @TableField("DSR")
    private String dsr;

    @TableField("XZCFJDSWH")
    private String xzcfjdswh;

    @TableField("SDRQ")
    private String sdrq;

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

    @TableField("AY")
    private String ay;

    @TableField("AJDCRY1")
    private String ajdcry1;

    @TableField("AJDCRY2")
    private String ajdcry2;

    @TableField("AQ")
    private String aq;

    @TableField("TBR")
    private String tbr;

    @TableField("TBRQ")
    private String tbrq;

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


}
