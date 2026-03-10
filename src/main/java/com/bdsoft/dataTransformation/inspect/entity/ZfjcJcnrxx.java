package com.bdsoft.dataTransformation.inspect.entity;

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
 * @since 2022-11-23
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFJC_JCNRXX")
public class ZfjcJcnrxx implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("MKBS")
    private String mkbs;

    @TableField("XBS")
    private String xbs;

    @TableField("NRBS")
    private String nrbs;

    @TableField("NRJCFF")
    private String nrjcff;

    @TableField("CYJYMS")
    private String cyjyms;

    @TableField("NRJCJG")
    private String nrjcjg;

    @TableField("JCJGFJ")
    private String jcjgfj;

    @TableField("BFHBZDMS")
    private String bfhbzdms;

    @TableField("ZLZGLX")
    private Integer zlzglx;

    @TableField("SFXZZD")
    private Integer sfxzzd;

    @TableField("SFZXZCFCX")
    private Integer sfzxzcfcx;

    @TableField("SFCQXZQZCS")
    private Integer sfcqxzqzcs;

    @TableField("SFQTCLCS")
    private Integer sfqtclcs;

    @TableField("ZLZGJG")
    private Integer zlzgjg;

    @TableField("ZGKSRQ")
    private String zgksrq;

    @TableField("ZGJSRQ")
    private String zgjsrq;

    @TableField("ZGFCRQ")
    private String zgfcrq;

    @TableField("ZGFCJG")
    private String zgfcjg;

    @TableField("BHGMS")
    private String bhgms;

    @TableField("BHGDCLCS")
    private String bhgdclcs;

    @TableField("XCZGQK")
    private String xczgqk;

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

    @TableField("CASE_ID")
    private String caseId;

    @TableField("LISTID")
    private String listid;


}
