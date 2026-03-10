package com.bdsoft.caseShare.vo;

import lombok.Data;

/**
 * SgsErrorFeedbackVo
 *
 * @author shiwei
 * @version 1.0
 * @description 经信局反馈失败记录
 * @date 2023/2/21 19:53
 */
@Data
public class SgsErrorFeedbackVo {
    // 处罚决定文书号
    private String cfWsh;
    // 经信局反馈失败信息
    private String errorMeg;
}
 