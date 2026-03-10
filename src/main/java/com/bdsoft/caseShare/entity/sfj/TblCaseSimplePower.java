package com.bdsoft.caseShare.entity.sfj;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.util.Date;
import lombok.Data;

/**
 * 
 * @author shiwei
 * @TableName TBL_CASE_SIMPLE_POWER
 */
@TableName(value ="TBL_CASE_SIMPLE_POWER")
@Data
public class TblCaseSimplePower implements Serializable {
    /**
     * 主键
     */
    private String id;
    // 业务字段start

    /**
     * 案件ID
     */
    @TableId
    private String caseId;

    /**
     * 职权ID	必填
     */
    private String powerId;

    /**
     * 职权编号	必填，且根据职权ID查到的职权编号需跟此职权编号保持一致
     */
    private String powerCode;

    /**
     * 职权名称	必填，且根据职权ID查到的职权名称需跟此职权名称保持一致
     */
    private String powerName;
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