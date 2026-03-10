package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

/**
 * @TableName TBL_CASE_COMMON_POWER
 */
@TableName(value = "TBL_CASE_COMMON_POWER")
@Data
public class TblCaseCommonPower implements Serializable {
    public TblCaseCommonPower(String caseId, Integer infoSource, String caseDockingId) {
        this.id = UUID.randomUUID().toString().replaceAll("-", "");
        this.caseId = caseId;
        this.updateDate = new Date();
        this.updateFlag = "1";
        this.sourceCode = "DMQZJ";
        this.isDelete = 0;
        this.infoSource = infoSource;
        this.caseDockingId = caseDockingId;
    }
    public TblCaseCommonPower() {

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
     * 职权ID	必填
     */
    @TableField("POWER_ID")
    private String powerId;

    /**
     * 职权编号	必填，且根据职权 ID 查到的职权编号需跟此 职权编号保持一致
     */
    @TableField("POWER_CODE")
    private String powerCode;

    /**
     * 职权名称	必填，且根据职权 ID 查到的职权名称需跟此 职权名称保持一致
     */
    @TableField("POWER_NAME")
    private String powerName;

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

    @TableField("case_Docking_Id")
    private String caseDockingId;

}