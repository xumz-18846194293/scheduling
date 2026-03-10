package com.bdsoft.caseShare.model.jtb;

import cn.hutool.core.annotation.Alias;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;

/**
 * 普通程序案件信息-终结信息
 */
@Getter
@Setter
@ToString
public class CommonCaseZjxx5 {
    /**
     * 省级系统案件代码
     */
    @Alias("CASE_ID")
    @JSONField(name = "CaseId", ordinal = 1)
    private String caseId;

    /**
     * 案件编号
     */
    @Alias("CASE_NO")
    @JSONField(name = "CaseNo", ordinal = 2)
    private String caseNo;

    /**
     * 案件当前环节
     */
    @Alias("CURRENT_CASES_LINK")
    @JSONField(name = "CurrentCasesLink", ordinal = 3)
    private String currentCasesLink;

    /**
     * 结案日期
     */
    @Alias("CASE_END_DATE")
    @JSONField(name = "CaseEndDate", format = "yyyy-MM-dd", ordinal = 4)
    private LocalDateTime caseEndDate;

    /**
     * 结案原因
     */
    @Alias("CASE_END_REASON")
    @JSONField(name = "CaseEndReason", ordinal = 5)
    private String caseEndReason;
}
