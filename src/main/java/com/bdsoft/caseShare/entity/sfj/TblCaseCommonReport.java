package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

import lombok.Data;

/**
 * @TableName TBL_CASE_COMMON_REPORT
 */
@TableName(value = "TBL_CASE_COMMON_REPORT")
@Data
public class TblCaseCommonReport implements Serializable {
    public TblCaseCommonReport(String caseId, Integer infoSource, String caseDockingId) {
        this.id = UUID.randomUUID().toString().replaceAll("-", "");
        this.caseId = caseId;
        this.updateDate = new Date();
        this.updateFlag = "1";
        this.sourceCode = "DMQZJ";
        this.infoSource = infoSource;
        this.isDelete = 0;
        this.caseDockingId = caseDockingId;
    }

    /**
     * 主键
     */
    private String id;

    /**
     * 案件ID
     */
    @TableId
    private String caseId;

    //业务字段start

    /**
     * 举报来源
     */
    private String reportSource;

    /**
     * 举报人
     */
    private String reportPerson;

    /**
     * 举报人联系方式
     */
    private String reportPhone;

    /**
     * 举报事项
     */
    private String reportItem;

    /**
     * 工单号	必填
     */
    private String reportWorkOrder;

    /**
     * 举报日期	必填,格式 yyyy-MM-dd hh:mm，不 能超过当前日期不可为空并且不能 超过当前时间
     */
    private Date reportDate;

    // 业务字段end

    /**
     *
     */
    private Date updateDate;

    /**
     * 老字段：数据来源，2网约车处罚系统 1.老处罚系统 3.协同办案系统
     */
    private Integer infoSource;

    /**
     * 新字段：数据来源:OLD80 老80迁移过来的 DMQZJ 新达梦前置机
     */
    private String sourceCode;

    /**
     *
     */
    private String updateFlag;

    /**
     *
     */
    private Integer isDelete;

//    @TableField("CASE_DOCKING_ID")
    private String caseDockingId;

}