package com.bdsoft.caseShare.model.jtb;

import cn.hutool.core.annotation.Alias;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 普通程序案件信息-处罚决定信息
 */
@ToString
@Getter
@Setter
public class CommonCaseCfjdxx3 {
    /**
     * 案件代码（必备）
     */
    @Alias("CASE_ID")
    @JSONField(name = "CaseId", ordinal = 1)
    private String caseId;

    /**
     * 案件编号（必备）
     */
    @Alias("CASE_NO")
    @JSONField(name = "CaseNo", ordinal = 2)
    private String caseNo;

    /**
     * 案件当前环节（必备）
     */
    @Alias("CURRENT_CASES_LINK")
    @JSONField(name = "CurrentCasesLink", ordinal = 3)
    private String currentCasesLink;

    /**
     * 执法业务领域（必备）
     */
    @Alias("LAW_AREA")
    @JSONField(name = "LawArea", ordinal = 4)
    private String lawArea;

    /**
     * 处罚决定（必备）
     */
    @Alias("DECISION_OF_PUNISHMENT")
    @JSONField(name = "DecisionOfPunishment", ordinal = 5)
    private String decisionOfPunishment;

    /**
     * 不予行政处罚的情形（必备）
     */
    @Alias("NO_PUNISHMENT")
    @JSONField(name = "NoPunishment", ordinal = 6)
    private String noPunishment;

    /**
     * 行政处罚决定日期（必备）
     */
    @Alias("PUNISH_DATE")
    @JSONField(name = "PunishDate", format = "yyyy-MM-dd", ordinal = 7)
    private LocalDateTime punishDate;

    /**
     * 处罚依据（必备）
     */
    @Alias("BASIS_OF_PUNISHMENT")
    @JSONField(name = "BasisOfPunishment", ordinal = 8)
    private String basisOfPunishment;

    /**
     * 行政处罚种类
     */
    @Alias("PUNISHMENT_TYPE")
    @JSONField(name = "PunishmentType", ordinal = 9)
    private String punishmentType;

    /**
     * 处罚金额
     */
    @Alias("AMOUNT_OF_PUNISHMENT")
    @JSONField(name = "AmountOfPunishment", ordinal = 10)
    private String amountOfPunishment;

    /**
     * 是否重大案件（必备）
     */
    @Alias("IF_MAJOR_CASE")
    @JSONField(name = "IfMajorCase", ordinal = 11)
    private String ifMajorCase;

    /**
     * 是否经法制审核（必备）
     */
    @Alias("IF_LEGAL_REVIEW")
    @JSONField(name = "IfLegalReview", ordinal = 12)
    private String ifLegalReview;

    /**
     * 法制审核日期
     */
    @Alias("LEGAL_REVIEW_DATE")
    @JSONField(name = "LegalReviewDate", format = "yyyy-MM-dd", ordinal = 13)
    private LocalDateTime legalReviewDate;

    /**
     * 法制审核意见
     */
    @Alias("LEGAL_REVIEW_OPINIONS")
    @JSONField(name = "LegalReviewOpinions", ordinal = 14)
    private String legalReviewOpinions;

    /**
     * 法制审核人
     */
    @Alias("LEGAL_REVIEWER")
    @JSONField(name = "LegalReviewer", ordinal = 15)
    private String legalReviewer;

    /**
     * 是否进行了集体讨论（必备）
     */
    @Alias("IF_DISCUSS")
    @JSONField(name = "IfDiscuss", ordinal = 16)
    private String ifDiscuss;

    /**
     * 集体讨论日期
     */
    @Alias("DISCUSSION_DATE")
    @JSONField(name = "DiscussionDate", format = "yyyy-MM-dd", ordinal = 17)
    private LocalDateTime discussionDate;

    /**
     * 当事人是否申请陈述与申辩（必备）
     */
    @Alias("IS_SELF_DEFENCE")
    @JSONField(name = "IsSelfDefence", ordinal = 18)
    private String isSelfDefence;

    /**
     * 是否组织听证（必备）
     */
    @Alias("IS_HOLD_HEARING")
    @JSONField(name = "IfHoldHearing", ordinal = 19)
    private String isHoldHearing;

    /**
     * 听证时间
     */
    @Alias("WITNESSES_TIME")
    @JSONField(name = "WitnessesTime", format = "yyyy-MM-dd", ordinal = 20)
    private LocalDateTime witnessesTime;

    /**
     * 听证结论
     */
    @Alias("CONCLUSION_OF_HEARING")
    @JSONField(name = "ConclusionOfHearing", ordinal = 21)
    private String conclusionOfHearing;

    /**
     * 执法人员信息数据包（必备）
     */
    @Alias("STAFF_INFO")
    @JSONField(name = "StaffInfo", ordinal = 22)
    private List<StaffInfo> staffInfo;

    /**
     * 执法机构名称（必备）
     */
    @Alias("ORG_NAME")
    @JSONField(name = "OrgName", ordinal = 23)
    private String orgName;

    /**
     * 执法机构代码（必备）
     */
    @Alias("ORG_ID")
    @JSONField(name = "OrgId", ordinal = 24)
    private String orgId;

    /**
     * 区县区划（必备）
     */
    @Alias("REGION_CODE")
    @JSONField(name = "RegionCode", ordinal = 25)
    private String regionCode;
}
