package com.bdsoft.caseShare.vo;

import lombok.Data;

import java.util.Date;

/**
 * CaseInfoVo
 *
 * @author shiwei
 * @version 1.0
 * @description 案件查询基本信息
 * @date 2023/2/21 19:53
 */
@Data
public class CaseJtbInfoCommonDC0003Vo {
    // 案件ID
    private String caseNum;
    // 案件编号
    private String bdbh;
    // 处罚方式编码
    private String punishWayCode;
    // 处罚依据
    private String cfYj;
    // 处罚金额
    private Double punisMoney;
    // 处罚决定时间
    private Date punishDecisionTime;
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
    // 是否经法制审核
    private String ifLegalReview;
    // 法制审核日期
    private Date legalReviewDate;
    // 法制审核意见
    private String legalReviewOpinions;
    // 法制审核人
    private String legalReviewer;
    // 是否组织听证
    private String isHoldHearing;
    // 听证时间
    private Date witnessesTime;
    // 听证结论
    private String conclusionOfHearing;
    // 是否进行了集体讨论
    private String ifDiscuss;
    // 集体讨论日期
    private Date discussionDate;
    // 是否重大案件
    private String ifMajorCase;
    // 当事人是否申请陈述与申辩
    private String isSelfDefence;
    // 案件立案审批表-用于处理 不予立案、 从轻从重撤销立案 不予处罚。补充结论
    private String noPunishment;
    // 所属区域
    private String ssqy;
    // 案件处理审批表-cqhczyj(用于不予处罚情形的分类) 初次违法且危害后果轻微并及时改正、有证据足以证明没有主观过错、违法行为轻微并及时改正，没有造成危害后果
    private String cqhczyj;
    // 案件处理审批表-cbryj(用于cqhczyj没值时不予处罚情形的分类) 初次违法且危害后果轻微并及时改正、有证据足以证明没有主观过错、违法行为轻微并及时改正，没有造成危害后果
    private String cbryj;

    // 违法行为编码
    private String illegalActivitiesCode;


    // 执法领域 根据行业判断
    private String lawArea;
}
