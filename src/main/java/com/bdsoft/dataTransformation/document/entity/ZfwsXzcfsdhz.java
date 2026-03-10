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
 * @since 2022-12-04
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFWS_XZCFSDHZ")
public class ZfwsXzcfsdhz implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("ID")
    private String id;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("WSTXJLBID")
    private String wstxjlbid;

    @TableField("SDWSMCWH1")
    private String sdwsmcwh1;

    @TableField("WH1")
    private String wh1;

    @TableField("SDWSMCWH2")
    private String sdwsmcwh2;

    @TableField("WH2")
    private String wh2;

    @TableField("SDJG")
    private String sdjg;

    @TableField("SDSJ")
    private Date sdsj;

    @TableField("SDDD")
    private String sddd;

    @TableField("SDFS")
    private String sdfs;

    @TableField("SSDR")
    private String ssdr;

    @TableField("SJR")
    private String sjr;

    @TableField("SJSJ")
    private Date sjsj;

    @TableField("JYSJ")
    private Date jysj;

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

    @TableField("AY")
    private String ay;

    @TableField("ORDER_NO")
    private Integer orderNo;

    @TableField("JCBH")
    private String jcbh;

    @TableField("EJM_NO")
    private Integer ejmNo;

    @TableField("CODE")
    private String code;

    @TableField("DH")
    private String dh;

    @TableField("YB")
    private String yb;

    @TableField("SDRYQZ")
    private String sdryqz;

    @TableField("SDQSSJ")
    private String sdqssj;

    @TableField("QSWJSL")
    private Integer qswjsl;

    @TableField("SDDSSJ")
    private String sddssj;

    @TableField("DSWJJS")
    private Integer dswjjs;

    @TableField("YSDRGX")
    private String ysdrgx;

    @TableField("DSRQZ")
    private String dsrqz;

    @TableField("HZHM")
    private String hzhm;

    @TableField("LZSDSJ")
    private String lzsdsj;

    @TableField("LZWJSL")
    private Integer lzwjsl;

    @TableField("JZRQZ")
    private String jzrqz;

    @TableField("FLAG")
    private Integer flag;

    @TableField("SYNC")
    private Integer sync;

    @TableField("OPERATE_ID")
    private Integer operateId;

    @TableField("OPERATE_DATE")
    private String operateDate;

    @TableField("DB")
    private String db;

    @TableField("BDBH")
    private String bdbh;

    @TableField("CASE_ID")
    private String caseId;

    @TableField("DOC_CODE")
    private String docCode;

    @TableField("BEGIN_TIME")
    private String beginTime;

    @TableField("SEND_DOC_USE_ID")
    private String sendDocUseId;

    @TableField("SEND_TYPE")
    private String sendType;

    @TableField("SEND_MED")
    private String sendMed;

    @TableField("SEND_UNIT")
    private String sendUnit;

    @TableField("FIRST_SEND_PERSON")
    private String firstSendPerson;

    @TableField("SECOND_SEND_PERSON")
    private String secondSendPerson;

    @TableField("OBSERVER")
    private String observer;

    @TableField("OBSERVER_UNIT")
    private String observerUnit;

    @TableField("OBSERVER_POST")
    private String observerPost;

    @TableField("OBSERVER_PHONE")
    private String observerPhone;

    @TableField("FILE_IDS")
    private String fileIds;

    @TableField("SEND_CONTENT")
    private String sendContent;

    @TableField("HAS_REFUSE_SIGN")
    private Integer hasRefuseSign;

    @TableField("SIGN_BY_SIGN_TIME")
    private Date signBySignTime;

    @TableField("FIRST_LAW_SIGN")
    private String firstLawSign;

    @TableField("SECOND_LAW_SIGN")
    private String secondLawSign;

    @TableField("LAW_SIGN_TIME")
    private Date lawSignTime;

    @TableField("OBSERVER_SIGN_TIME")
    private Date observerSignTime;


}
