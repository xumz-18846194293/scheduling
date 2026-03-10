package com.bdsoft.caseShare.model.jtb;

import cn.hutool.core.annotation.Alias;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 通程序案件信息-执行信息
 */
@ToString
@Getter
@Setter
public class CommonCaseZxxx4 {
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
     * 是否存在暂缓或分期缴纳罚款（必备）
     */
    @Alias("IF_HOLDOVER")
    @JSONField(name = "IfHoldover", ordinal = 5)
    private String ifHoldover;

    /**
     * 罚款缴纳方式（必备）
     */
    @Alias("PAYMENT_TYPE")
    @JSONField(name = "PaymentType", ordinal = 6)
    private String paymentType;

    /**
     * 罚款缴纳日期 （必备） yyyy-MM-dd
     */
    @Alias("PAYMENT_DATE")
    @JSONField(name = "PaymentDate", format = "yyyy-MM-dd", ordinal = 7)
    private LocalDateTime paymentDate;

    /**
     * 案件是否采取强制执行（必备）
     */
    @JSONField(name = "IfCompulsor", ordinal = 8)
    @Alias("IF_COMPULSOR")
    private String ifCompulsor;

    /**
     * 案件强制执行类型
     */
    @Alias("COMPULSORY_TYPE")
    @JSONField(name = "CompulsoryType", ordinal = 9)
    private String compulsoryType;

    /**
     * 执法人员信息包（必备）
     */
    @Alias("STAFF_INFO")
    @JSONField(name = "StaffInfo", ordinal = 10)
    private List<StaffInfo> staffInfo;

    /**
     * 执法机构名称（必备）
     */
    @Alias("ORG_NAME")
    @JSONField(name = "OrgName", ordinal = 11)
    private String orgName;

    /**
     * 执法机构代码（必备）
     */
    @Alias("ORG_ID")
    @JSONField(name = "OrgId", ordinal = 12)
    private String orgId;

    /**
     * 结案日期（必备）
     */
    @Alias("CASE_END_DATE")
    @JSONField(name = "CaseEndDate", format = "yyyy-MM-dd", ordinal = 13)
    private LocalDateTime caseEndDate;

    /**
     * 结案原因（必备）
     */
    @Alias("CASE_END_REASON")
    @JSONField(name = "CaseEndReason", ordinal = 14)
    private String caseEndReason;

    /**
     * 区县区划（必备）
     */
    @Alias("REGION_CODE")
    @JSONField(name = "RegionCode", ordinal = 15)
    private String regionCode;
}
