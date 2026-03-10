package com.bdsoft.caseShare.entity.wl;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author shiwei
 * @description 案件的委里推送情况
 * @TableName PUNISH_WL_CASE_FEEDBACK
 */
@TableName(value = "PUNISH_WL_CASE_FEEDBACK")
@Data
public class PunishWlCaseFeedback implements Serializable {
    /**
     * 案件ID，主键
     */
    @TableId
    private String caseId;

    /**
     * 处罚决定时间
     */
    private Date punishDecisionTime;

    /**
     * 案件是否已经上传到前置机 1-已上传 2-上传失败，案件推送给前置机之后更新
     */
    private Integer qzjStatus;

    /**
     * 案件上传前置机失败原因
     */
    private String qzjDesc;

    /**
     * 案件的系统来源编码
     */
    private String sysCode;

    /**
     * 案件的系统来源名称
     */
    private String sysName;

    /**
     * 创建时间
     */
    private Date createDate;

    /**
     * 更新时间
     */
    private Date updateDate;
}