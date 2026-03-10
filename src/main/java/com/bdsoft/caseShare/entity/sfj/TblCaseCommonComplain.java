package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

import lombok.Data;

/**
 * @TableName TBL_CASE_COMMON_COMPLAIN
 * 案件来源为投诉即 caseSource 为 2
 */
@TableName(value = "TBL_CASE_COMMON_COMPLAIN")
@Data
public class TblCaseCommonComplain implements Serializable {
    public TblCaseCommonComplain(String caseId, Integer infoSource, String caseDockingId) {
        this.id = UUID.randomUUID().toString().replaceAll("-", "");
        this.caseId = caseId;
        this.updateDate = new Date();
        this.updateFlag = "1";
        this.sourceCode = "DMQZJ";
        this.infoSource = infoSource;
        this.isDelete = 0;
        this.caseDockingId = caseDockingId;
    }

    public TblCaseCommonComplain() {

    }
    /**
     * 主键
     */
    @TableId("ID")
    private String id;

    /**
     * 案件ID
     */
    @TableField("CASE_ID")
    private String caseId;

    //业务字段start

    /**
     * 投诉来源
     */
    @TableField("COMPLAIN_SOURCE")
    private String complainSource;

    /**
     * 投诉人
     */
    @TableField("COMPLAIN_PERSON")
    private String complainPerson;

    /**
     * 投诉电话
     */
    @TableField("COMPLAIN_PHONE")
    private String complainPhone;

    /**
     * 投诉事项
     */
    @TableField("COMPLAIN_ITEM")
    private String complainItem;

    /**
     * 工单号	必填
     */
    @TableField("COMPLAIN_WORK_ORDER")
    private String complainWorkOrder;

    /**
     * 投诉日期	必填,格式 yyyy-MM-dd hh:mm，不 能超过当前日期不可为空并且不能 超过当前时间
     */
    @TableField("COMPLAIN_DATE")
    private Date complainDate;

    //业务字段end

    /**
     *
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;

    /**
     * 老字段：数据来源，2网约车处罚系统 1.老处罚系统 3.协同办案系统
     */
    @TableField("INFO_SOURCE")
    private Integer infoSource;

    /**
     * 新字段：数据来源:OLD80 老80迁移过来的 DMQZJ 新达梦前置机
     */
    @TableField("SOURCE_CODE")
    private String sourceCode;

    /**
     *
     */
    @TableField("UPDATE_FLAG")
    private String updateFlag;

    /**
     *
     */
    @TableField("IS_DELETE")
    private Integer isDelete;

    @TableField("CASE_DOCKING_ID")
    private String caseDockingId;
}