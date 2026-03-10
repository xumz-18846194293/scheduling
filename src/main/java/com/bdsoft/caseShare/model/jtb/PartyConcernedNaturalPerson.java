package com.bdsoft.caseShare.model.jtb;

import cn.hutool.core.annotation.Alias;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 案件当事人信息数据包（自然人）
 */
@Getter
@Setter
@ToString
public class PartyConcernedNaturalPerson {
    /**
     *类型
     */
    @Alias("PARTY_TYPE")
    @JSONField(name = "PartyType", ordinal = 1)
    private String partyType;

    /**
     *姓名
     */
    @Alias("PARTY_NAME")
    @JSONField(name = "PartyName", ordinal = 2)
    private String partyName;

    /**
     *身份证号
     */
    @Alias("PARTY_ID_CARD")
    @JSONField(name = "PartyIDcard", ordinal = 3)
    private String partyIdCard;

    /**
     *性别
     */
    @Alias("PARTY_GENDER")
    @JSONField(name = "PartyGender", ordinal = 4)
    private String partyGender;

    /**
     *年龄
     */
    @Alias("PARTY_AGE")
    @JSONField(name = "PartyAge", ordinal = 5)
    private String partyAge;

    /**
     *地址
     */
    @Alias("PARTY_ADDRESS")
    @JSONField(name = "PartyAddress", ordinal = 6)
    private String partyAddress;

    /**
     *联系电话
     */
    @Alias("PARTY_TEL")
    @JSONField(name = "PartyTeL", ordinal = 7)
    private String partyTel;

}
