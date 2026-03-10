package com.bdsoft.caseShare.entity.sgs;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author shiwei
 * @description 立案信息-双公示相关补充表（历史表）
 * @TableName PUNISH_SGS_CASE_FEEDBACK_HIS
 */
@TableName(value = "PUNISH_SGS_CASE_FEEDBACK_HIS")
@Data
public class PunishSgsCaseFeedbackHis implements Serializable {
    /**
     * 主键
     */
    @TableId
    private String id;
    /**
     * 案件ID
     */
    private String caseId;

    /**
     * 案件是否需要上传给双公示 1-需要 2-不需要 由前置机的ZFXW_LAXX的SGSAJSC更新而来（1是0否）
     */
    private Integer needPush;

    /**
     * 案件是否已经上传到前置机 1-已上传, 2-没上传，案件推送给前置机之后更新，成功的是1 失败的是2
     */
    private Integer qzjStatus;

    /**
     * 委里反馈数据状态 1-取走, 2-还未取走，定时从前置机的双公示表的is_flag(1取走0未取走)更新
     */
    private Integer wlStatus;

    /**
     * 经信局反馈数据状态 1-经信局反馈成功, 2-经信局反馈失败，定时从前置机的双公示表反馈表更新 ，反馈表有记录代表数经信局反馈失败，没数据代表成功
     */
    private Integer sgsStatus;

    /**
     * 创建时间
     */
    private Date createDate;

    /**
     * 更新时间
     */
    private Date updateDate;

    /**
     * needpush说明1或者2的原因
     */
    private String needPushDesc;

    /**
     * 前置机未上传说明
     */
    private String qzjDesc;

    /**
     * 经信局反馈失败说明
     */
    private String sgsDesc;

    /**
     * GXSJSJ.ZFXW_LAXX的gxsj
     */
    private Date frontGxsj;

    /**
     * 行政处罚决定书文号
     */
    private String cfWsh;
    /**
     * 处罚决定日期
     */
    private Date cfJdrq;
}
