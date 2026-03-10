package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @TableName TBL_CASE_SIMPLE_STAFF
 */
@TableName(value ="TBL_CASE_SIMPLE_STAFF")
@Data
public class TblCaseSimpleStaff implements Serializable {
    /**
     * 主键
     */
    @TableId
    private String id;

    // 业务字段start
    /**
     * 案件ID
     */
    private String caseId;

    /**
     * 执法人员ID	必填
     */
    private String identityId;

    /**
     * 执法人员姓名
     */
    private String officeName;

    /**
     * 执法编号	必填
     */
    private String cardCode;

    /**
     * 执法人员所在机构ID	必填
     */
    private Integer subjectId;

    // 业务字段end

    // 非业务字段start

    /**
     * 插入新记录时的系统时间
     */
    private Date updateDate;
    private Integer infoSource;
    private String updateFlag;
    private String sourceCode;
    private Integer isDelete;
    // 非业务字段end
}