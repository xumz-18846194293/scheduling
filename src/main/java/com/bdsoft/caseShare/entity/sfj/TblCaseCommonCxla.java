package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * @author bdsoft
 * @version 1.0
 * @description: 一般案件撤销立案信息表
 * @date 2024/12/18 20:30
 */
@Data
@TableName(value = "TBL_CASE_COMMON_CXLA")
public class TblCaseCommonCxla {
    @TableId("id")
    private String id;//主键

    @TableField("case_docking_id")
    private String caseDockingId;//案件id

    @TableField("case_name")
    private String caseName;//案件编号

    @TableField("register_code")
    private String registerCode;//立案号

    @TableField("approve_person")
    private String approvePerson;//批准人

    @TableField("approve_date")
    private String approveDate;//批准日期

    @TableField("revoke_register_date")
    private String revokeRegisterDate;//撤销立案日期

    @TableField("revokeregister_reason")
    private String revokeregisterReason;//撤销立案理由

    @TableField("closed_date")
    private String closedDate;//结案日期

    @TableField("COLUMN_2")
    private String column2;


}
