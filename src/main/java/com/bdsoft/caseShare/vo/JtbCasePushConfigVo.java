package com.bdsoft.caseShare.vo;

import lombok.Data;

import java.util.Date;

/**
 * JtbCasePushConfigVo
 *
 * @author shiwei
 * @version 1.0
 * @description
 * @date 2023/2/21 19:53
 */
@Data
public class JtbCasePushConfigVo {
    private String id;
    // 已经推送至前置机的push_status
    private String qzjSuccess;
    // 推送至前置机失败的push_status
    private String qzjError;
    // 交通部反馈成功的push_status
    private String jtbSuccess;
    // 交通部反馈失败的push_status
    private String jtbError;
    // 每次查询条数
    private Integer limitNum;
}
 