package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

import lombok.Data;

/**
 * @TableName TBL_CASE_COMMON_PARALLEL
 * 案件来源为其他机关移送（平行移送）即 caseSource 为 5
 */
@TableName(value = "TBL_CASE_COMMON_PARALLEL")
@Data
public class TblCaseCommonParallel implements Serializable {
    public TblCaseCommonParallel(String caseId, Integer infoSource,String caseDockingId) {
        this.id = UUID.randomUUID().toString().replaceAll("-", "");
        this.caseId = caseId;
        this.updateDate = new Date();
        this.updateFlag = "1";
        this.sourceCode = "DMQZJ";
        this.infoSource = infoSource;
        this.isDelete = 0;
        this.caseDockingId = caseDockingId;
    }

    public TblCaseCommonParallel(){

    }

    /**
     * 主键
     */
    @TableField("ID")
    private String id;

    /**
     * 案件ID
     */
    @TableId("CASE_ID")
    private String caseId;

    // 业务字段start

    /**
     * 移送事项
     */
    @TableField("ORGANMOVE_ITEM")
    private String organmoveItem;

    /**
     * 移送部门 ID	必填
     */
    @TableField("ORGANMOVE_ID")
    private String organmoveId;

    /**
     * 移送日期	必填,格式 yyyy-MM-dd，不能超过 当前日期不可为空并且不能超过当 前时间
     */
    @TableField("ORGANMOVE_DATE")
    private Date organmoveDate;

    // 业务字段end

    /**
     *
     */
    @TableField("UPDATE_DATE")
    private Date updateDate;

    /**
     *
     */
    @TableField("UPDATE_FLAG")
    private String updateFlag;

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
    @TableField("IS_DELETE")
    private Integer isDelete;

    @TableField("CASE_DOCKING_ID")
    private String caseDockingId;
}