package com.bdsoft.caseShare.vo;

import lombok.Data;

import java.util.Date;

/**
 * PunishNotToSgsCase
 *
 * @author shiwei
 * @version 1.0
 * @description 双公示案件手动拦截表
 * @date 2023/2/21 19:53
 */
@Data
public class PunishNotToSgsCase {
    /**
     * 案件ID
     */
    private String caseId;

    /**
     * 是否允许推送    1允许，0不允许
     */
    private Integer allowPush;
    /**
     * 不推送原因
     */
    private String reason;
    /**
     * 不推送日期
     */
    private Date notPushDate;
    /**
     * 重新i推送原因
     */
    private String reReason;
    /**
     * 重新放开推送日期
     */
    private String rePushDate;
}
 