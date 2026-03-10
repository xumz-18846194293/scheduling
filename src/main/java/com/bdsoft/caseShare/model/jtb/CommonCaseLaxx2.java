package com.bdsoft.caseShare.model.jtb;

import cn.hutool.core.annotation.Alias;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 普通程序案件信息-立案信息
 */
@ToString
@Getter
@Setter
public class CommonCaseLaxx2 {
    /**
     * 案件代码（必备）
     */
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
     * 案件来源（必备）
     */
    @Alias("CASE_SOURCE")
    @JSONField(name = "CaseSource", ordinal = 4)
    private String caseSource;

    /**
     * 案由（必备）
     */
    @Alias("CASE_MAIN_POINT")
    @JSONField(name = "CaseMainPoint", ordinal = 5)
    private String caseMainPoint;

    /**
     * 执法业务领域（必备）
     */
    @Alias("LAW_AREA")
    @JSONField(name = "LawArea", ordinal = 6)
    private String lawArea;

    /**
     * 违法行为代码（必备）
     */
    @Alias("VIOLATION_CODE")
    @JSONField(name = "ViolationCode", ordinal = 7)
    private String violationCode;

    /**
     * 违法行为（必备）
     */
    @Alias("VIOLATION")
    @JSONField(name = "Violation", ordinal = 8)
    private String violation;

    /**
     * 受案日期（必备）
     */
    @JSONField(name = "DateOfAcceptingCases", format = "yyyy-MM-dd", ordinal = 9)
    @Alias("DATE_OF_ACCEPTING_CASES")
    private LocalDateTime dateOfAcceptingCases;

    /**
     * 案件当事人信息数据包
     */
    @Alias("PARTY_CONCERNED")
    @JSONField(name = "PartyConcerned", ordinal = 10)
    private Object partyConcerned;

    /**
     * 涉案交通工具信息数据包
     */
    @Alias("VEHICLE_CONCERNED")
    @JSONField(name = "VehicleConcerned", ordinal = 11)
    private Object vehicleConcerned;

    /**
     * 违法时间（必备）
     */
    @Alias("TIME_OF_BREAKING_LAW")
    @JSONField(name = "TimeOfBreakingLaw", format = "yyyy-MM-dd HH:mm:ss", ordinal = 12)
    private LocalDateTime timeOfBreakingLaw;

    /**
     * 违法地点（必备）
     */
    @Alias("PLACE_OF_BREAKING_LAW")
    @JSONField(name = "PlaceOfBreakingLaw", ordinal = 13)
    private String placeOfBreakingLaw;

    /**
     * 违法地点经纬度（必备）
     */
    @Alias("ADDR_COORDINATES")
    @JSONField(name = "AddrCoordinates", ordinal = 14)
    private String addrCoordinates;

    /**
     * 案件违法事实信息（必备）
     */
    @Alias("CASE_INFO")
    @JSONField(name = "CaseInfo", ordinal = 15)
    private String caseInfo;

    /**
     * 立案依据（必备）
     */
    @Alias("CASE_FILING_BASIS")
    @JSONField(name = "CaseFilingBasis", ordinal = 16)
    private String caseFilingBasis;

    /**
     * 执法人员信息包（必备）
     */
    @JSONField(name = "StaffInfo", ordinal = 17)
    @Alias("STAFF_INFO")
    private List<StaffInfo> staffInfo;

    /**
     * 立案日期（必备）
     */
    @Alias("CASE_FILING_DATE")
    @JSONField(name = "CaseFillingDate", format = "yyyy-MM-dd", ordinal = 18)
    private LocalDateTime caseFilingDate;

    /**
     * 立案机构（必备）
     */
    @JSONField(name = "CaseFilingOrganization", ordinal = 19)
    @Alias("CASE_FILING_ORGANIZATION")
    private String caseFilingOrganization;

    /**
     * 立案机构代码（必备）
     */
    @JSONField(name = "CaseFilingOrganizationId", ordinal = 20)
    @Alias("CASE_FILING_ORGANIZATION_ID")
    private String caseFilingOrganizationId;

    /**
     * 是否采取行政强制措施（必备） 1-是；0-否
     */
    @JSONField(name = "IfEnforcementMeasure", ordinal = 21)
    @Alias("IF_ENFORCEMENT_MEASURE")
    private Integer ifEnforcementMeasure;

    /**
     * 行政强制措施内容
     */
    @JSONField(name = "EnforcementMeasure", ordinal = 22)
    @Alias("ENFORCEMENT_MEASURE")
    private String enforcementMeasure;

    /**
     * 典型案件违法事实数据包
     */
    @Alias("TYPICAL_CASE_INFO")
    @JSONField(name = "TypicalCaseInfo", ordinal = 23)
    private TypicalCaseInfo typicalCaseInfo;

    /**
     * 区县区划（必备）
     */
    @Alias("REGION_CODE")
    @JSONField(name = "RegionCode", ordinal = 24)
    private String regionCode;
}
