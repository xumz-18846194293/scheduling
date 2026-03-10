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
 * @since 2022-12-02
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("ZFWS_XWBL")
public class ZfwsXwbl implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableField("DH")
    private String dh;

    @TableField("LAW_END_TIME")
    private Date lawEndTime;

    @TableField("SECOND_LAW_SIGN")
    private String secondLawSign;

    @TableField("YB")
    private String yb;

    @TableField("OBSERVER_SIGN_TIME")
    private Date observerSignTime;

    @TableField("EVID_RECORD_ID")
    private String evidRecordId;

    @TableField("LAW_ADDR")
    private String lawAddr;

    @TableField("FINISH_TIME")
    private Date finishTime;

    @TableField("XWDD")
    private String xwdd;

    @TableField("FIRST_LAW_SIGN")
    private String firstLawSign;

    @TableField("CREATE_TIME")
    private Date createTime;

    @TableField("ID")
    private String id;

    @TableField("BLZT")
    private String blzt;

    @TableField("OBSERVER_SIGN")
    private String observerSign;

    @TableField("NOTE_CONDITION")
    private String noteCondition;

    @TableField("NOTE_DYNAMIC_CONTENT")
    private String noteDynamicContent;

    @TableField("LAW_SIGN_TIME")
    private Date lawSignTime;

    private String templateContent;

    @TableField("OBSERVER_PHONE")
    private String observerPhone;

    @TableField("BXWR")
    private String bxwr;

    @TableField("XGSJ")
    private String xgsj;

    @TableField("XWR")
    private String xwr;

    @TableField("SYS_CODE")
    private String sysCode;

    @TableField("OBSERVER")
    private String observer;

    @TableField("RECORDER")
    private String recorder;

    @TableField("PARTY_INFO")
    private String partyInfo;

    @TableField("ATTACH_URL")
    private String attachUrl;

    @TableField("ZW")
    private String zw;

    @TableField("NL")
    private Integer nl;

    @TableField("XWSJ")
    private Date xwsj;

    @TableField("DOC_CODE")
    private String docCode;

    @TableField("ZZ")
    private String zz;

    @TableField("SUPERVISE_SIGN_TIME")
    private Date superviseSignTime;

    @TableField("FIRST_LAW")
    private String firstLaw;

    @TableField("DOC_NO")
    private String docNo;

    @TableField("XGRJ")
    private String xgrj;

    @TableField("SECOND_SUPERVISE")
    private String secondSupervise;

    @TableField("SYS_NAME")
    private String sysName;

    @TableField("JLR")
    private String jlr;

    @TableField("CASE_ID")
    private String caseId;

    @TableField("WSTXJLBID")
    private String wstxjlbid;

    @TableField("OBSERVER_UNIT")
    private String observerUnit;

    @TableField("DOC_CONTENT")
    private String docContent;

    @TableField("PARTY_SIGN")
    private String partySign;

    @TableField("FIRST_SUPERVISE")
    private String firstSupervise;

    @TableField("PARTY_CONFIRM_SIGN")
    private String partyConfirmSign;

    @TableField("CJSJ")
    private String cjsj;

    @TableField("GZDW")
    private String gzdw;

    @TableField("SECOND_SUPERVISE_SIGN")
    private String secondSuperviseSign;

    @TableField("XB")
    private String xb;

    @TableField("OBSERVER_POST")
    private String observerPost;

    @TableField("CJRY")
    private String cjry;

    @TableField("LAW_BEGIN_TIME")
    private Date lawBeginTime;

    private String templateName;

    @TableField("PARTY_SIGN_TIME")
    private Date partySignTime;

    @TableField("SECOND_LAW")
    private String secondLaw;

    @TableField("FIRST_SUPERVISE_SIGN")
    private String firstSuperviseSign;

    @TableField("HAS_REFUSE_SIGN")
    private Integer hasRefuseSign;


}
