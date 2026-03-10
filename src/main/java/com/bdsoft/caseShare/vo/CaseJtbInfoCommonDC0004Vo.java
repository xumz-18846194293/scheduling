package com.bdsoft.caseShare.vo;

import lombok.Data;

import java.util.Date;

/**
 * CaseJtbInfoCommonDC0004Vo
 *
 * @author shiwei
 * @version 1.0
 * @description 案件查询基本信息
 * @date 2023/2/21 19:53
 */
@Data
public class CaseJtbInfoCommonDC0004Vo {
    // 案件ID
    private String caseNum;
    // 案件编号
    private String bdbh;
    // 执法人员1姓名
    private String enforcePeople1Name;
    // 执法人员2姓名
    private String enforcePeople2Name;
    // 执法人员1执法证号
    private String enforcePeople1Code;
    // 执法人员2执法证号
    private String enforcePeople2Code;
    // 行业类别编码
    private String industryTypeCode;
    // 行业板块编码
    private String industryCode;
    // 执法机构代码
    private String orgId;
    // 执法机构名称
    private String orgName;
    // 案件结果代码
    private String caseResultCode;
    // 案件结果
    private String caseResult;
    // 结案日期
    private Date caseCloseTime;
    // 是否存在暂缓或分期缴纳罚款  0
    private String ifHoldover;
    // 罚款缴纳方式 (01)指定银行缴纳、(02)电子执法系统缴纳、(03)现场缴纳
    private String paymentType;
    // 扣押方式编码 compulsoryType
    private String withholdTypeCode;
    // 扣押方式
    private String withholdType;
    // 所属区域
    private String ssqy;
    // 罚款缴纳日期
    private Date paymentDate;

    // 违法行为编码
    private String illegalActivitiesCode;

    /**
     * 执法业务领域（必备）
     */
    private String lawArea;
}
