package com.bdsoft.dataTransformation.document.entity;

import java.math.BigDecimal;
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
 * @since 2022-12-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFWS_QLGZS")
public class ZfwsQlgzs implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("ACCEPT_ORG_ADDR")
    private String acceptOrgAddr;

    @TableField("DOC_USE_ID")
    private String docUseId;

    @TableField("QLGZSFSSJ")
    private Date qlgzsfssj;

    @TableField("DWDZ")
    private String dwdz;

    @TableField("ZFRY2")
    private String zfry2;

    @TableField("DOC_NO")
    private String docNo;

    @TableField("ZFRY1")
    private String zfry1;

    @TableField("XGRJ")
    private String xgrj;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("CFJESX")
    private BigDecimal cfjesx;

    @TableField("WSTXJLBID")
    private String wstxjlbid;

    @TableField("CASE_ID")
    private String caseId;

    @TableField("ZFBH2")
    private String zfbh2;

    @TableField("DOC_CONTENT")
    private String docContent;

    @TableField("ACCEPT_ORG_NAME")
    private String acceptOrgName;

    @TableField("ID")
    private String id;

    @TableField("CREATE_TIME")
    private Date createTime;

    @TableField("DSRDZ")
    private String dsrdz;

    @TableField("CJSJ")
    private String cjsj;

    @TableField("DSR")
    private String dsr;

    @TableField("ZFBH1")
    private String zfbh1;

    @TableField("XGSJ")
    private String xgsj;

    @TableField("CJRY")
    private String cjry;

    @TableField("LKSJ")
    private String lksj;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("ACCEPT_ORG_PHONE")
    private String acceptOrgPhone;

    @TableField("DOC_CODE")
    private String docCode;


}
