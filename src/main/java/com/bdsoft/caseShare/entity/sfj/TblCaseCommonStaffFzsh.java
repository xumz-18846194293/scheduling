package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 * @author shiwei
 * @TableName TBL_CASE_COMMON_STAFF_FZSH
 * 法制审核信息表
 */
@TableName(value = "TBL_CASE_COMMON_STAFF_FZSH")
@Data
public class TblCaseCommonStaffFzsh implements Serializable {
    public TblCaseCommonStaffFzsh(String caseId, Integer infoSource, String caseDockingId) {
        this.id = UUID.randomUUID().toString().replaceAll("-", "");
        this.caseId = caseDockingId;
        this.updateDate = new Date();
        this.updateFlag = "1";
        this.sourceCode = "DMQZJ";
        this.infoSource = infoSource;
        this.isDelete = 0;
    }
    public TblCaseCommonStaffFzsh() {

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

    // 业务字段start
    @TableField("identity_id")
    private String identityId;  //审核(审批)人员 ID

    @TableField("office_name")
    private String officeName;//审核(审批)姓名

    @TableField("type")
    private String type;//人员类型 1审核人员2审批人员

    @TableField("subject_id")
    private String subjectId;//执法人员所在机构 ID

    @TableField("illegal_descript")
    private String illegalDescript; //违法描述

    @TableField("collective_discussion_result")
    private String collectiveDiscussionResult;//集体讨论结果

    @TableField("legal_examina_result")
    private String legalExaminaResult;//法制审核结果

    @TableField("collective_discussion_date")
    private String collectiveDiscussionDate; //集体讨论日期

    @TableField("legal_examina_date")
    private String legalExaminaDate;//法制审核日期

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

}