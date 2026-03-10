package com.bdsoft.caseShare.model.jtb;

import cn.hutool.core.annotation.Alias;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 简易程序案件信息
 */
@Setter
@Getter
@ToString
public class SimpleCase {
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
     * 违法行为代码（必备，部级系统统一维护的代码）
     */
    @Alias("VIOLATION_CODE")
    @JSONField(name = "ViolationCode", ordinal = 3)
    private String violationCode;

    /**
     * 违法行为（必备）
     */
    @Alias("VIOLATION")
    @JSONField(name = "Violation", ordinal = 4)
    private String violation;

    /**
     * 案件当事人信息数据包
     */
    @Alias("PARTY_CONCERNED")
    @JSONField(name = "PartyConcerned", ordinal = 5)
    private List<Object> partyConcerned;

    /**
     * 涉案交通工具信息数据包
     */
    @Alias("VEHICLE_CONCERNED")
    @JSONField(name = "VehicleConcerned", ordinal = 6)
    private List<Object> vehicleConcerned;

    /**
     * 违法时间（必备）
     */
    @Alias("TIME_OF_BREAKING_LAW")
    @JSONField(name = "TimeOfBreakingLaw", format = "yyyy-MM-dd HH:ss:mm", ordinal = 7)
    private LocalDateTime timeOfBreakingLaw;

    /**
     * 违法地点（必备）
     */
    @Alias("PLACE_OF_BREAKING_LAW")
    @JSONField(name = "PlaceOfBreakingLaw", ordinal = 8)
    private String placeOfBreakingLaw;

    /**
     * 违法地点经纬度（必备）
     */
    @Alias("ADDR_COORDINATES")
    @JSONField(name = "AddrCoordinates", ordinal = 9)
    private String addrCoordinates;

    /**
     * 案件违法事实（必备）
     */
    @Alias("CASE_INFO")
    @JSONField(name = "CaseInfo", ordinal = 10)
    private String caseInfo;

    /**
     * 行政处罚的种类（必备）
     */
    @Alias("PUNISH_TYPE")
    @JSONField(name = "PunishType", ordinal = 11)
    private String punishType;

    /**
     * 处罚依据（必备）
     */
    @Alias("PUNISH_BASIS")
    @JSONField(name = "PunishBasis", ordinal = 12)
    private String punishBasis;

    /**
     * 处罚金额
     */
    @Alias("AMOUNT_OF_PUNISHMENT")
    @JSONField(name = "AmountOfPunishment", ordinal = 13)
    private String amountOfPunishment;

    /**
     * 当场处罚地点（必备）
     */
    @Alias("PUNISH_ADDR")
    @JSONField(name = "PunishAddr", ordinal = 14)
    private String punishAddr;

    /**
     * 当场处罚时间（必备）
     */
    @JSONField(name = "PunishTime", format = "yyyy-MM-dd HH:ss:mm", ordinal = 15)
    @Alias("PUNISH_TIME")
    private LocalDateTime punishTime;

    /**
     * 执法人员信息数据包
     */
    @Alias("STAFF_INFO")
    @JSONField(name = "StaffInfo", ordinal = 16)
    private List<StaffInfo> staffInfo;

    /**
     * 执法机构名称（必备）
     */
    @JSONField(name = "OrgName", ordinal = 17)
    @Alias("ORG_NAME")
    private String orgName;

    /**
     * 执法机构代码（必备）
     */
    @JSONField(name = "OrgId", ordinal = 18)
    @Alias("ORG_ID")
    private String orgId;

    /**
     * 典型案件违法事实数据包
     */
    @Alias("TYPICAL_CASE_INFO")
    @JSONField(name = "TypicalCaseInfo", ordinal = 19)
    private TypicalCaseInfo typicalCaseInfo;

    /**
     * 执法业务领域（必备）
     */
    @Alias("LAW_AREA")
    @JSONField(name = "LawArea", ordinal = 20)
    private String lawArea;

    /**
     * 区县区划（必备）
     */
    @Alias("REGION_CODE")
    @JSONField(name = "RegionCode", ordinal = 20)
    private String regionCode;
}
