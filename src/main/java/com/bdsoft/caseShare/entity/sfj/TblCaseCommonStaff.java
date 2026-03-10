package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @TableName TBL_CASE_COMMON_STAFF
 */
@TableName(value = "TBL_CASE_COMMON_STAFF")
@Data
public class TblCaseCommonStaff implements Serializable {
    public TblCaseCommonStaff(String caseId, Integer infoSource,String caseDockingId) {
        this.id = UUID.randomUUID().toString().replaceAll("-", "");
        this.caseId = caseId;
        this.updateDate = new Date();
        this.updateFlag = "1";
        this.sourceCode = "DMQZJ";
        this.isDelete = 0;
        this.infoSource = infoSource;
        this.caseDockingId = caseDockingId;
    }
    public TblCaseCommonStaff() {

    }

    /**
     * 主键
     */
    @TableId
    private String id;

    /**
     * 案件ID
     */
    @TableField("CASE_ID")
    private String caseId;

    //  新增处罚案件接口start

    /**
     * 执法人员 ID	必填
     */
    @TableField("IDENTITY_ID")
    private String identityId;

    /**
     * 执法人员姓名
     */
    @TableField("OFFICE_NAME")
    private String officeName;

    /**
     * 执法编号	必填
     */
    @TableField("CARD_CODE")
    private String cardCode;

    /**
     * 执法人员所在机构 ID	必填
     */
    @TableField("SUBJECT_ID")
    private String subjectId;

    //  新增处罚案件接口end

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
     *
     */
    @TableField("UPDATE_FLAG")
    private String updateFlag;

    /**
     * 新字段：数据来源:OLD80 老80迁移过来的 DMQZJ 新达梦前置机
     */
    @TableField("SOURCE_CODE")
    private String sourceCode;

    @TableField("MODIFIED_TIME")
    private Date modifiedTime;

    @TableField("MODIFIED_FLAG")
    private String modifiedFlag;

    @TableField("IS_DELETE")
    private Integer isDelete;

    @TableField("CASE_DOCKING_ID")
    private String caseDockingId;
}