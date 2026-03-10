package com.bdsoft.caseShare.model.jtb;

import cn.hutool.core.annotation.Alias;
import com.alibaba.fastjson.annotation.JSONField;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 执法人员信息
 */
@Getter
@Setter
@ToString
public class StaffInfo {
    /**
     *执法人员姓名
     */
    @Alias("STAFF_NAME")
    @JSONField(name = "StaffName", ordinal = 1)
    private String staffName;

    /**
     *执法证号
     */
    @Alias("CERTIFICATE_NO")
    @JSONField(name = "CertificateNo", ordinal = 2)
    private String certificateNo;
}
