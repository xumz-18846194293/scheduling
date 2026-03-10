package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;

import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

import lombok.Data;

/**
 * @TableName TBL_CASE_COMMON_SUPERIOR
 * 案件来源为其他机关移送（上级交办）即 caseSource 为 8
 */
@TableName(value = "TBL_CASE_COMMON_SUPERIOR")
@Data
public class TblCaseCommonSuperior implements Serializable {
    public TblCaseCommonSuperior(String caseId, Integer infoSource,String caseDockingId) {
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
     * 接收部门 ID	必填
     */
    private String receiveDeptId;

    /**
     * 接收部门 ID	必填
     */
    private String sendDeptId;

    /**
     * 接收部门 ID	必填
     */
    private String registerDeptId;

    /**
     * 移送日期
     */
    private Date transferDate;

    /**
     * 移送说明
     */
    private String transferDescription;

    //业务字段end

    /**
     *
     */
    private Date updateDate;

    /**
     *
     */
    private String updateFlag;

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
    private Integer isDelete;

//    @TableField("CASE_DOCKING_ID")
    private String caseDockingId;
}