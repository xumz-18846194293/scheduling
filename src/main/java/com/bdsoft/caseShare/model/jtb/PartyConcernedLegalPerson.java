package com.bdsoft.caseShare.model.jtb;

import cn.hutool.core.annotation.Alias;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 案件当事人信息数据包（企业法人）
 */
@Getter
@Setter
@ToString
public class PartyConcernedLegalPerson {
    /**
     *类型
     */
    @Alias("PARTY_TYPE")
    @JSONField(name = "PartyType", ordinal = 1)
    private String partyType;

    /**
     *单位名称
     */
    @Alias("PARTY_UNIT")
    @JSONField(name = "PartyUnit", ordinal = 2)
    private String partyUnit;

    /**
     *统一社会信用代码
     */
    @Alias("PARTY_ID")
    @JSONField(name = "PartyID", ordinal = 3)
    private String partyId;

    /**
     *单位法人
     */
    @Alias("LEGAL_REPRESENTATIVE")
    @JSONField(name = "LegalRepresentative", ordinal = 4)
    private String legalRepresentative;

    /**
     *法人身份证号
     */
    @Alias("PARTY_ID_CARD")
    @JSONField(name = "PartyIDcard", ordinal = 5)
    private String partyIdCard;

    /**
     *单位地址
     */
    @Alias("PARTY_ADDRESS")
    @JSONField(name = "PartyAddress", ordinal = 6)
    private String partyAddress;

    /**
     *单位联系电话
     */
    @Alias("PARTY_TEL")
    @JSONField(name = "PartyTeL", ordinal = 7)
    private String partyTel;

}
